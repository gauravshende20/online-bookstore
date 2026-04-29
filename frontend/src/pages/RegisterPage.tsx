import { useState, type FormEvent } from "react";
import { Link, Navigate, useNavigate } from "react-router-dom";
import { useAppDispatch } from "@/hooks/useAppDispatch";
import { useAuth } from "@/hooks/useAuth";
import { register } from "@/store/slices/authSlice";

export const RegisterPage = () => {
  const dispatch = useAppDispatch();
  const navigate = useNavigate();
  const { isAuthenticated, loading, error } = useAuth();
  const [form, setForm] = useState({ fullName: "", email: "", password: "" });

  if (isAuthenticated) {
    return <Navigate to="/" replace />;
  }

  const handleSubmit = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    const result = await dispatch(register(form));
    if (register.fulfilled.match(result)) {
      navigate("/books");
    }
  };

  return (
    <div className="mx-auto grid max-w-5xl gap-10 lg:grid-cols-[0.85fr_1.15fr]">
      <aside className="rounded-[2rem] border border-base-300 bg-base-100 p-8 shadow-sm">
        <p className="text-sm uppercase tracking-[0.25em] text-primary">Why join</p>
        <h1 className="mt-4 font-display text-5xl leading-tight">Save favorites, track orders, and keep your reading list moving.</h1>
        <p className="mt-5 text-base leading-8 text-base-content/70">
          This setup gives you a responsive account flow connected to the Spring backend’s JWT auth endpoints.
        </p>
      </aside>

      <section className="rounded-[2rem] bg-[linear-gradient(160deg,_rgba(255,255,255,0.92),_rgba(240,249,255,0.92))] p-8 shadow-lg ring-1 ring-base-300">
        <h2 className="font-display text-4xl">Create account</h2>
        <p className="mt-3 text-base-content/70">Get started with a clean, minimal onboarding flow.</p>

        <form className="mt-8 grid gap-5" onSubmit={handleSubmit}>
          <label className="form-control w-full">
            <span className="label pb-2">
              <span className="label-text font-semibold">Full name</span>
            </span>
            <input
              type="text"
              className="input input-bordered h-12 w-full rounded-2xl"
              placeholder="Gaurav Sharma"
              value={form.fullName}
              onChange={(event) => setForm((current) => ({ ...current, fullName: event.target.value }))}
              required
            />
          </label>

          <label className="form-control w-full">
            <span className="label pb-2">
              <span className="label-text font-semibold">Email address</span>
            </span>
            <input
              type="email"
              className="input input-bordered h-12 w-full rounded-2xl"
              placeholder="gaurav@example.com"
              value={form.email}
              onChange={(event) => setForm((current) => ({ ...current, email: event.target.value }))}
              required
            />
          </label>

          <label className="form-control w-full">
            <span className="label pb-2">
              <span className="label-text font-semibold">Password</span>
            </span>
            <input
              type="password"
              className="input input-bordered h-12 w-full rounded-2xl"
              placeholder="At least 8 characters"
              minLength={8}
              value={form.password}
              onChange={(event) => setForm((current) => ({ ...current, password: event.target.value }))}
              required
            />
          </label>

          {error ? <div className="alert alert-error rounded-2xl text-sm">{error}</div> : null}

          <button type="submit" className="btn btn-primary h-12 rounded-full" disabled={loading}>
            {loading ? "Creating account..." : "Register"}
          </button>
        </form>

        <p className="mt-6 text-sm text-base-content/70">
          Already have an account?{" "}
          <Link to="/login" className="font-semibold text-primary underline-offset-4 hover:underline">
            Sign in
          </Link>
        </p>
      </section>
    </div>
  );
};
