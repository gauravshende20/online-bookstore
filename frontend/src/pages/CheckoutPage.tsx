import { useState, type FormEvent } from "react";
import { useNavigate } from "react-router-dom";
import { orderApi } from "@/api/orderApi";

export const CheckoutPage = () => {
  const navigate = useNavigate();
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [form, setForm] = useState({
    shippingAddress: "",
    billingAddress: "",
  });

  const handleSubmit = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    setLoading(true);
    setError(null);

    try {
      await orderApi.checkout(form);
      navigate("/books");
    } catch (checkoutError) {
      setError(checkoutError instanceof Error ? checkoutError.message : "Checkout failed");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="mx-auto max-w-4xl rounded-[2rem] border border-base-300 bg-base-100 p-8 shadow-sm">
      <div className="max-w-2xl">
        <p className="text-sm uppercase tracking-[0.25em] text-primary">Checkout</p>
        <h1 className="mt-3 font-display text-5xl leading-tight">Finalize the order with a clean, focused form.</h1>
        <p className="mt-4 text-base-content/70">This page posts directly to the backend order checkout endpoint using the shared JWT-aware Axios client.</p>
      </div>

      <form className="mt-10 grid gap-6" onSubmit={handleSubmit}>
        <label className="form-control">
          <span className="label-text mb-2 font-semibold">Shipping address</span>
          <textarea
            className="textarea textarea-bordered min-h-32 rounded-[1.5rem]"
            placeholder="Street, city, state, postal code"
            value={form.shippingAddress}
            onChange={(event) => setForm((current) => ({ ...current, shippingAddress: event.target.value }))}
            required
          />
        </label>

        <label className="form-control">
          <span className="label-text mb-2 font-semibold">Billing address</span>
          <textarea
            className="textarea textarea-bordered min-h-32 rounded-[1.5rem]"
            placeholder="Optional if same as shipping"
            value={form.billingAddress}
            onChange={(event) => setForm((current) => ({ ...current, billingAddress: event.target.value }))}
          />
        </label>

        {error ? <div className="alert alert-error rounded-2xl">{error}</div> : null}

        <div className="flex flex-col gap-3 sm:flex-row">
          <button type="submit" className="btn btn-primary rounded-full px-8" disabled={loading}>
            {loading ? "Placing order..." : "Place order"}
          </button>
          <button type="button" className="btn btn-outline rounded-full px-8" onClick={() => navigate("/cart")}>
            Back to cart
          </button>
        </div>
      </form>
    </div>
  );
};
