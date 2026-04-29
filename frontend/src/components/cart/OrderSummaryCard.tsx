import { Link } from "react-router-dom";
import type { CartResponse } from "@/types/cart";
import { formatCurrency } from "@/utils/format";

export const OrderSummaryCard = ({ cart }: { cart: CartResponse | null }) => {
  const total = cart?.totalAmount ?? 0;
  const shipping = total > 75 ? 0 : 8.99;
  const grandTotal = total + shipping;

  return (
    <aside className="rounded-[2rem] border border-base-300 bg-base-100 p-6 shadow-sm">
      <h3 className="font-display text-2xl">Order summary</h3>
      <div className="mt-6 space-y-4 text-sm">
        <div className="flex items-center justify-between">
          <span className="text-base-content/70">Subtotal</span>
          <span className="font-semibold">{formatCurrency(total)}</span>
        </div>
        <div className="flex items-center justify-between">
          <span className="text-base-content/70">Shipping</span>
          <span className="font-semibold">{formatCurrency(shipping)}</span>
        </div>
        <div className="divider my-1" />
        <div className="flex items-center justify-between text-lg">
          <span className="font-semibold">Total</span>
          <span className="font-black text-primary">{formatCurrency(grandTotal)}</span>
        </div>
      </div>
      <Link to="/checkout" className="btn btn-primary mt-6 w-full rounded-full">
        Continue to checkout
      </Link>
      <p className="mt-3 text-xs leading-5 text-base-content/60">Free shipping unlocks automatically when your cart reaches $75.</p>
    </aside>
  );
};

