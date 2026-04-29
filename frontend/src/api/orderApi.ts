import { apiClient } from "@/api/axios";
import type { ApiResponse } from "@/types/api";
import type { CheckoutRequest, OrderResponse } from "@/types/order";

export const orderApi = {
  async checkout(payload: CheckoutRequest) {
    const { data } = await apiClient.post<ApiResponse<OrderResponse>>("/orders/checkout", payload);
    return data.data;
  },
};

