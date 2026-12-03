import type { BaseLayoutProps } from 'fumadocs-ui/layouts/shared';

// Right half of the mark; the left half is the same shape turned 180°.
const LOGO_PATH =
  'M8-302.46A345 150 0 0 1 297.1-76.25A345 150 0 0 0 8-149.96ZM8-2.54A345 150 0 0 0 297.1-76.25A345 150 0 0 1 8 149.96Z';

// Same shape as public/favicon.svg. Uses currentColor so it follows the site's light/dark theme.
function Logo() {
  return (
    <svg viewBox="-350 -350 700 700" width="22" height="22" fill="currentColor" aria-hidden="true">
      <path d={LOGO_PATH} />
      <path transform="rotate(180)" d={LOGO_PATH} />
    </svg>
  );
}

export function baseOptions(): BaseLayoutProps {
  return {
    nav: {
      title: (
        <>
          <Logo />
          <span className="wordmark">bytegarden</span>
        </>
      ),
    },
    githubUrl: 'https://github.com/AnishSarkar22/bytegarden',
  };
}
