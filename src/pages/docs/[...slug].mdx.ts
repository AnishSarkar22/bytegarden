import type { APIRoute, GetStaticPaths } from 'astro';
import { source } from '@/lib/source';

export const prerender = true;

// Each note as Markdown at /docs/<slug>.mdx, with its example files inlined. Used by the
// "Copy Markdown" and "Open" buttons at the top of each page.
export const getStaticPaths = (() => {
  return source
    .getPages()
    .filter((page) => page.slugs.length > 0)
    .map((page) => ({
      params: { slug: decodeURI(page.slugs.join('/')) },
      props: { page },
    }));
}) satisfies GetStaticPaths;

export const GET: APIRoute = async ({ props }) => {
  const { page } = props as { page: ReturnType<typeof source.getPages>[number] };
  const body = await page.data.getText('processed');
  const header = [`# ${page.data.title}`, page.data.description].filter(Boolean).join('\n\n');

  return new Response(`${header}\n\n${body}`, {
    headers: { 'Content-Type': 'text/markdown; charset=utf-8' },
  });
};
