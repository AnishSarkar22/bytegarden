import defaultMdxComponents from 'fumadocs-ui/mdx';
import { DocsBody } from 'fumadocs-ui/layouts/spacious/page';
import type { MDXComponents } from 'mdx/types';
import { BitPlayground } from '@/components/widgets/bit-playground';
import { JavaPlayground } from '@/components/widgets/java-playground';

export function getMDXComponents(components?: MDXComponents) {
  return {
    ...defaultMdxComponents,
    BitPlayground,
    JavaPlayground,
    ...components,
  } satisfies MDXComponents;
}

// for the Fumadocs integration, `wrapper` gives the content its prose styles
export default getMDXComponents({ wrapper: DocsBody });
