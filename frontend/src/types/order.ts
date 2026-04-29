export type CheckoutRequest = {
  shippingAddress: string;
  billingAddress?: string;
};

export type OrderItem = {
  id: number;
  bookId: number;
  title: string;
  quantity: number;
  unitPrice: number;
  subtotal: number;
};

export type OrderResponse = {
  id: number;
  orderNumber: string;
  userEmail: string;
  status: string;
  totalAmount: number;
  shippingAddress: string;
  billingAddress?: string;
  items: OrderItem[];
  createdAt: string;
};

