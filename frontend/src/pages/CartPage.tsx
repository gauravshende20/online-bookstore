import { useEffect } from "react";
import { Link } from "react-router-dom";
import { LoadingState } from "@/components/common/LoadingState";
import { OrderSummaryCard } from "@/components/cart/OrderSummaryCard";
import { useAppDispatch } from "@/hooks/useAppDispatch";
import { useAppSelector } from "@/hooks/useAppSelector";
import { clearCart, fetchCart, removeCartItem, updateCartItem } from "@/store/slices/cartSlice";
import { formatCurrency } from "@/utils/format";

export const CartPage = () => {
  const dispatch = useAppDispatch();
  const { cart, loading } = useAppSelector((state) => state.cart);

  useEffect(() => {
    void dispatch(fetchCart());
  }, [dispatch]);

  if (loading && !cart) {
    return <LoadingState label="Loading your cart..." />;
  }

  return (
    <div className="grid gap-8 lg:grid-cols-[1.2fr_0.8fr]">
      <section className="space-y-6 rounded-[2rem] border border-base-300 bg-base-100 p-6 shadow-sm">
        <div className="flex flex-col gap-3 sm:flex-row sm:items-center sm:justify-between">
          <div>
            <p className="text-sm uppercase tracking-[0.25em] text-primary">Your cart</p>
            <h1 className="mt-2 font-display text-4xl">Ready when you are.</h1>
          </div>
          <button className="btn btn-ghost rounded-full" onClick={() => void dispatch(clearCart())}>
            Clear cart
          </button>
        </div>

        {!cart?.items.length ? (
          <div className="rounded-[1.5rem] border border-dashed border-base-300 p-10 text-center">
            <p className="font-display text-3xl">Your cart is empty.</p>
            <p className="mt-3 text-base-content/70">Browse the catalog and add a few standout books to get started.</p>
            <Link to="/books" className="btn btn-primary mt-6 rounded-full">
              Explore books
            </Link>
          </div>
        ) : (
          <div className="space-y-4">
            {cart.items.map((item) => (
              <div key={item.id} className="grid gap-4 rounded-[1.5rem] border border-base-300 p-5 md:grid-cols-[1fr_auto_auto_auto] md:items-center">
                <div>
                  <h2 className="font-display text-2xl">{item.title}</h2>
                  <p className="mt-1 text-sm text-base-content/60">Book ID: {item.bookId}</p>
                </div>
                <p className="text-lg font-semibold">{formatCurrency(item.unitPrice)}</p>
                <div className="join">
                  <button
                    className="btn join-item"
                    onClick={() =>
                      void dispatch(updateCartItem({ bookId: item.bookId, payload: { bookId: item.bookId, quantity: Math.max(item.quantity - 1, 1) } }))
                    }
                  >
                    -
                  </button>
                  <button className="btn join-item pointer-events-none">{item.quantity}</button>
                  <button
                    className="btn join-item"
                    onClick={() =>
                      void dispatch(updateCartItem({ bookId: item.bookId, payload: { bookId: item.bookId, quantity: item.quantity + 1 } }))
                    }
                  >
                    +
                  </button>
                </div>
                <div className="flex items-center justify-between gap-3 md:justify-end">
                  <span className="text-lg font-black text-primary">{formatCurrency(item.subtotal)}</span>
                  <button className="btn btn-ghost rounded-full" onClick={() => void dispatch(removeCartItem(item.bookId))}>
                    Remove
                  </button>
                </div>
              </div>
            ))}
          </div>
        )}
      </section>

      <OrderSummaryCard cart={cart} />
    </div>
  );
};

