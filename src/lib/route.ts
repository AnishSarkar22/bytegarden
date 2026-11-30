import type * as PageTree from 'fumadocs-core/page-tree';

/** One note on a course's route map */
export interface Station {
  title: string;
  url: string;
}

/** A group of the course (one coloured line on the map) */
export interface RouteSection {
  title: string;
  stations: Station[];
}

export interface CourseRoute {
  url: string;
  sections: RouteSection[];
}

const text = (name: PageTree.Node['name']) => (typeof name === 'string' ? name : String(name ?? ''));

/** A topic is a page, or a folder whose index is the note (when it has extra pages like questions) */
function station(node: PageTree.Node): Station | undefined {
  if (node.type === 'page') return { title: text(node.name), url: node.url };
  if (node.type === 'folder' && node.index) return { title: text(node.index.name), url: node.index.url };
}

/**
 * The route of a course, in sidebar order: its groups become sections, and a group's own
 * index page (like the Methods note) is its first station. A page directly under the course
 * (like Practice problems) is a section of its own. The course overview is not a station.
 */
export function getCourseRoute(root: PageTree.Root, courseUrl: string): CourseRoute | undefined {
  // The overview is either the course folder's index or a page listed in it (`"index"` in meta.json)
  const course = root.children.find(
    (node): node is PageTree.Folder =>
      node.type === 'folder' &&
      (node.index?.url === courseUrl || node.children.some((c) => c.type === 'page' && c.url === courseUrl)),
  );
  if (!course) return;

  const sections: RouteSection[] = [];
  for (const node of course.children) {
    if (node.type === 'separator') continue;
    if (node.type === 'page') {
      if (node.url !== courseUrl) sections.push({ title: text(node.name), stations: [station(node)!] });
      continue;
    }
    const stations = [node.index, ...node.children]
      .map((child) => child && station(child))
      .filter((s): s is Station => s !== undefined);
    if (stations.length) sections.push({ title: text(node.name), stations });
  }
  return { url: courseUrl, sections };
}
