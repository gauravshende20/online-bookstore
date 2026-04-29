import { Link } from "react-router-dom";

export const NotFoundPage = () => (
  <div className="mx-auto max-w-3xl rounded-[2rem] border border-base-300 bg-base-100 p-10 text-center shadow-sm">
    <p className="text-sm uppercase tracking-[0.25em] text-primary">404</p>
    <h1 className="mt-3 font-display text-6xl">Page not found.</h1>
    <p className="mt-4 text-base-content/70">The page you requested does not exist, or the route has not been wired yet.</p>
    <Link to="/" className="btn btn-primary mt-8 rounded-full">
      Return home
    </Link>
  </div>
);

