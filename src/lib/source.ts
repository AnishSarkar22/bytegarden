import { createElement } from 'react';
import { getCollection } from 'astro:content';
import { loader, type LoaderPlugin } from 'fumadocs-core/source';
import type * as PageTree from 'fumadocs-core/page-tree';
import { toFumadocsSource } from '@fumadocs/astro/source';
import { HugeiconsIcon } from '@hugeicons/react';
import * as icons from '@hugeicons/core-free-icons';
import { docsRoute } from './shared';

/**
 * Each topic is a folder (its index.mdx plus its .java examples). A folder with no other
 * pages would show in the sidebar as an empty, expandable folder, so show it as a plain link.
 */
const topicFoldersAsPages: LoaderPlugin = {
  transformPageTree: {
    root(root) {
      const flatten = (nodes: PageTree.Node[]): PageTree.Node[] =>
        nodes.map((node) => {
          if (node.type !== 'folder') return node;
          if (node.children.length === 0 && node.index) return { ...node.index, icon: node.icon ?? node.index.icon };
          return { ...node, children: flatten(node.children) };
        });
      return { ...root, children: flatten(root.children) };
    },
  },
};

export const source = loader({
  source: toFumadocsSource(await getCollection('docs'), await getCollection('meta')),
  baseUrl: docsRoute,
  plugins: [topicFoldersAsPages],
  // Icon names in courses.mjs are Hugeicons export names, e.g. "VariableIcon" (https://hugeicons.com/icons)
  icon(name) {
    if (!name) return;
    if (!(name in icons)) throw new Error(`Unknown Hugeicons icon "${name}" (check courses.mjs)`);
    return createElement(HugeiconsIcon, { icon: icons[name as keyof typeof icons] });
  },
});
