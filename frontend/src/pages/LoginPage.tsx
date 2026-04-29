import { useState, type FormEvent } from "react";
import { Link, Navigate, useLocation, useNavigate } from "react-router-dom";
import { useAppDispatch } from "@/hooks/useAppDispatch";
import { useAuth } from "@/hooks/useAuth";
import { login } from "@/store/slices/authSlice";

export const LoginPage = () => {
  const dispatch = useAppDispatch();
  const navigate = useNavigate();
  const location = useLocation();
  const { isAuthenticated, loading, error } = useAuth();
  const [form, setForm] = useState({ email: "", password: "" });

  if (isAuthenticated) {
    return <Navigate to="/" replace />;
  }

  const handleSubmit = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    const result = await dispatch(login(form));
    if (login.fulfilled.match(result)) {
      navigate(location.state?.from ?? "/books");
    }
  };

  return (
    <div className="mx-auto grid max-w-5xl gap-10 lg:grid-cols-[0.9fr_1.1fr]">
      <aside className="rounded-[2rem] bg-[linear-gradient(135deg,_#111827,_#0f766e)] p-8 text-white shadow-2xl">
        <p className="text-sm uppercase tracking-[0.25em] text-white/70">Welcome back</p>
        <h1 className="mt-4 font-display text-5xl leading-tight">Pick up your next great read in seconds.</h1>
        <p className="mt-5 text-base leading-8 text-white/80">
          Sign in to manage your cart, wishlist, and checkout flow with persistent JWT-based authentication.
        </p>
      </aside>

      <section className="rounded-[2rem] border border-base-300 bg-base-100 p-8 shadow-sm">
        <h2 className="font-display text-4xl">Login</h2>
        <p className="mt-3 text-base-content/70">Use your email and password to access your account.</p>

        <form className="mt-8 space-y-5" onSubmit={handleSubmit}>
          <label className="form-control w-full">
            <span className="label pb-2">
              <span className="label-text font-semibold">Email address</span>
            </span>
            <input
              type="email"
              className="input input-bordered h-12 w-full rounded-2xl"
              placeholder="you@example.com"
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
              placeholder="........"
              value={form.password}
              onChange={(event) => setForm((current) => ({ ...current, password: event.target.value }))}
              required
            />
          </label>

          {error ? <div className="alert alert-error rounded-2xl text-sm">{error}</div> : null}

          <button type="submit" className="btn btn-primary h-12 w-full rounded-full" disabled={loading}>
            {loading ? "Signing in..." : "Login"}
          </button>
        </form>

        <p className="mt-6 text-sm text-base-content/70">
          New here?{" "}
          <Link to="/register" className="font-semibold text-primary underline-offset-4 hover:underline">
            Create an account
          </Link>
        </p>
      </section>
    </div>
  );
};
