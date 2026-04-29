import { apiClient } from "@/api/axios";
import type { ApiResponse } from "@/types/api";
import type { BookDetail, BookQueryParams, BookSummary, PageResponse } from "@/types/book";

export const booksApi = {
  async getBooks(params?: BookQueryParams) {
    const { data } = await apiClient.get<ApiResponse<PageResponse<BookSummary>>>("/books", { params });
    return data.data;
  },
  async getBookById(bookId: string) {
    const { data } = await apiClient.get<ApiResponse<BookDetail>>(`/books/${bookId}`);
    return data.data;
  },
};

