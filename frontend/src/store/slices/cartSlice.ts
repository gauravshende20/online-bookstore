import { createAsyncThunk, createSlice } from "@reduxjs/toolkit";
import { cartApi } from "@/api/cartApi";
import type { CartItemRequest, CartResponse } from "@/types/cart";

type CartState = {
  cart: CartResponse | null;
  loading: boolean;
  error: string | null;
};

const initialState: CartState = {
  cart: null,
  loading: false,
  error: null,
};

export const fetchCart = createAsyncThunk("cart/fetchCart", async () => cartApi.getCart());
export const addToCart = createAsyncThunk("cart/addToCart", async (payload: CartItemRequest) => cartApi.addItem(payload));
export const updateCartItem = createAsyncThunk(
  "cart/updateCartItem",
  async ({ bookId, payload }: { bookId: number; payload: CartItemRequest }) => cartApi.updateItem(bookId, payload),
);
export const removeCartItem = createAsyncThunk("cart/removeCartItem", async (bookId: number) => cartApi.removeItem(bookId));
export const clearCart = createAsyncThunk("cart/clearCart", async () => cartApi.clearCart());

const cartSlice = createSlice({
  name: "cart",
  initialState,
  reducers: {},
  extraReducers: (builder) => {
    const pending = (state: CartState) => {
      state.loading = true;
      state.error = null;
    };
    const rejected = (state: CartState, action: { error: { message?: string } }) => {
      state.loading = false;
      state.error = action.error.message ?? "Cart request failed";
    };

    builder
      .addCase(fetchCart.pending, pending)
      .addCase(fetchCart.fulfilled, (state, action) => {
        state.loading = false;
        state.cart = action.payload;
      })
      .addCase(fetchCart.rejected, rejected)
      .addCase(addToCart.pending, pending)
      .addCase(addToCart.fulfilled, (state, action) => {
        state.loading = false;
        state.cart = action.payload;
      })
      .addCase(addToCart.rejected, rejected)
      .addCase(updateCartItem.pending, pending)
      .addCase(updateCartItem.fulfilled, (state, action) => {
        state.loading = false;
        state.cart = action.payload;
      })
      .addCase(updateCartItem.rejected, rejected)
      .addCase(removeCartItem.pending, pending)
      .addCase(removeCartItem.fulfilled, (state, action) => {
        state.loading = false;
        state.cart = action.payload;
      })
      .addCase(removeCartItem.rejected, rejected)
      .addCase(clearCart.pending, pending)
      .addCase(clearCart.fulfilled, (state, action) => {
        state.loading = false;
        state.cart = action.payload;
      })
      .addCase(clearCart.rejected, rejected);
  },
});

export default cartSlice.reducer;

