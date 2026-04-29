import { apiClient } from "@/api/axios";
import type { ApiResponse } from "@/types/api";
import type { CartItemRequest, CartResponse } from "@/types/cart";

export const cartApi = {
  async getCart() {
    const { data } = await apiClient.get<ApiResponse<CartResponse>>("/cart");
    return data.data;
  },
  async addItem(payload: CartItemRequest) {
    const { data } = await apiClient.post<ApiResponse<CartResponse>>("/cart/items", payload);
    return data.data;
  },
  async updateItem(bookId: number, payload: CartItemRequest) {
    const { data } = await apiClient.put<ApiResponse<CartResponse>>(`/cart/items/${bookId}`, payload);
    return data.data;
  },
  async removeItem(bookId: number) {
    const { data } = await apiClient.delete<ApiResponse<CartResponse>>(`/cart/items/${bookId}`);
    return data.data;
  },
  async clearCart() {
    const { data } = await apiClient.delete<ApiResponse<CartResponse>>("/cart");
    return data.data;
  },
};

