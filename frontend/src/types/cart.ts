export type CartItemRequest = {
  bookId: number;
  quantity: number;
};

export type CartItem = {
  id: number;
  bookId: number;
  title: string;
  quantity: number;
  unitPrice: number;
  subtotal: number;
};

export type CartResponse = {
  id: number;
  userEmail: string;
  checkedOut: boolean;
  items: CartItem[];
  totalAmount: number;
  totalItems: number;
};

