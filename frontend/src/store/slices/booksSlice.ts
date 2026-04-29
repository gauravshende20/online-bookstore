import { createAsyncThunk, createSlice } from "@reduxjs/toolkit";
import { booksApi } from "@/api/booksApi";
import type { BookDetail, BookQueryParams, BookSummary, PageResponse } from "@/types/book";

type BooksState = {
  items: BookSummary[];
  selectedBook: BookDetail | null;
  page: PageResponse<BookSummary> | null;
  loading: boolean;
  error: string | null;
};

const initialState: BooksState = {
  items: [],
  selectedBook: null,
  page: null,
  loading: false,
  error: null,
};

export const fetchBooks = createAsyncThunk("books/fetchBooks", async (params: BookQueryParams | undefined) => booksApi.getBooks(params));
export const fetchBookById = createAsyncThunk("books/fetchBookById", async (bookId: string) => booksApi.getBookById(bookId));

const booksSlice = createSlice({
  name: "books",
  initialState,
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(fetchBooks.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(fetchBooks.fulfilled, (state, action) => {
        state.loading = false;
        state.page = action.payload;
        state.items = action.payload.content;
      })
      .addCase(fetchBooks.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message ?? "Unable to load books";
      })
      .addCase(fetchBookById.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(fetchBookById.fulfilled, (state, action) => {
        state.loading = false;
        state.selectedBook = action.payload;
      })
      .addCase(fetchBookById.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message ?? "Unable to load book";
      });
  },
});

export default booksSlice.reducer;

