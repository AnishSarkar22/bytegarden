// @ts-check
import { defineConfig } from 'astro/config';
import fumadocs from '@fumadocs/astro';
import tailwindcss from '@tailwindcss/vite';

// https://astro.build/config
export default defineConfig({
  // No landing page: visitors go straight to the Java course
  redirects: { '/': '/docs/java', '/docs': '/docs/java' },
  integrations: [
    fumadocs({
      components: './src/components/mdx.tsx',
      // Lets each page be served as Markdown (src/pages/docs/[...slug].mdx.ts) for the page actions
      includeProcessedMarkdown: true,
    }),
  ],
  vite: { plugins: [tailwindcss()] },
});
