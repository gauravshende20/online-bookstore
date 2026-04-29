export type BookSummary = {
  id: number;
  title: string;
  isbn: string;
  description: string;
  price: number;
  stock: number;
  authorName: string;
  categoryName: string;
};

export type BookDetail = BookSummary;

export type BookQueryParams = {
  keyword?: string;
  categoryId?: number;
  authorId?: number;
  minPrice?: number;
  maxPrice?: number;
  page?: number;
  size?: number;
  sortBy?: string;
  sortDir?: string;
};

export type PageResponse<T> = {
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
  content: T[];
};

