import { BookOpenText, ShoppingCart, UserRound } from "lucide-react";
import { Link, NavLink, useNavigate } from "react-router-dom";
import { useAuth } from "@/hooks/useAuth";
import { useAppDispatch } from "@/hooks/useAppDispatch";
import { logout } from "@/store/slices/authSlice";

const navItems = [
  { to: "/", label: "Home" },
  { to: "/books", label: "Books" },
  { to: "/cart", label: "Cart" },
];

export const Navbar = () => {
  const dispatch = useAppDispatch();
  const navigate = useNavigate();
  const { isAuthenticated, user } = useAuth();

  const handleLogout = () => {
    dispatch(logout());
    navigate("/");
  };

  return (
    <header className="sticky top-0 z-40 border-b border-base-300/70 bg-base-100/85 backdrop-blur-xl">
      <div className="mx-auto navbar max-w-7xl px-4 sm:px-6 lg:px-8">
        <div className="navbar-start">
          <Link to="/" className="group inline-flex items-center gap-3">
            <span className="grid h-11 w-11 place-items-center rounded-2xl bg-primary text-primary-content shadow-lg shadow-primary/20 transition-transform group-hover:-rotate-6">
              <BookOpenText className="h-5 w-5" />
            </span>
            <div>
              <p className="font-display text-xl leading-none">Online Bookstore</p>
              <p className="text-xs uppercase tracking-[0.25em] text-base-content/50">Read beautifully</p>
            </div>
          </Link>
        </div>

        <div className="navbar-center hidden gap-2 lg:flex">
          {navItems.map((item) => (
            <NavLink
              key={item.to}
              to={item.to}
              className={({ isActive }) =>
                `rounded-full px-4 py-2 text-sm font-semibold transition ${
                  isActive ? "bg-base-content text-base-100" : "text-base-content/70 hover:bg-base-200"
                }`
              }
            >
              {item.label}
            </NavLink>
          ))}
        </div>

        <div className="navbar-end gap-2">
          <Link to="/cart" className="btn btn-ghost btn-circle">
            <ShoppingCart className="h-5 w-5" />
          </Link>
          {isAuthenticated ? (
            <div className="dropdown dropdown-end">
              <button tabIndex={0} className="btn rounded-full border-base-300 bg-base-100">
                <UserRound className="h-4 w-4" />
                <span className="hidden sm:inline">{user?.email}</span>
              </button>
              <ul tabIndex={0} className="menu dropdown-content z-[1] mt-3 w-60 rounded-2xl border border-base-300 bg-base-100 p-2 shadow-xl">
                <li className="menu-title">
                  <span>{user?.role}</span>
                </li>
                <li>
                  <button onClick={handleLogout}>Logout</button>
                </li>
              </ul>
            </div>
          ) : (
            <>
              <Link to="/login" className="btn btn-ghost hidden sm:inline-flex">
                Login
              </Link>
              <Link to="/register" className="btn btn-primary rounded-full">
                Create account
              </Link>
            </>
          )}
        </div>
      </div>
    </header>
  );
};

