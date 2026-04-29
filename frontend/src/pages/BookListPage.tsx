import { useEffect, useState } from "react";
import { Search } from "lucide-react";
import { BookCard } from "@/components/books/BookCard";
import { LoadingState } from "@/components/common/LoadingState";
import { SectionTitle } from "@/components/common/SectionTitle";
import { useAppDispatch } from "@/hooks/useAppDispatch";
import { useAppSelector } from "@/hooks/useAppSelector";
import { fetchBooks } from "@/store/slices/booksSlice";

export const BookListPage = () => {
  const dispatch = useAppDispatch();
  const { items, page, loading } = useAppSelector((state) => state.books);
  const [query, setQuery] = useState({
    keyword: "",
    page: 0,
    size: 9,
    sortBy: "title",
    sortDir: "asc",
  });

  useEffect(() => {
    void dispatch(fetchBooks(query));
  }, [dispatch, query]);

  return (
    <div className="space-y-10">
      <SectionTitle
        eyebrow="Catalog"
        title="Browse the collection with search, sorting, and pagination."
        description="This page is wired to the backend book API and expects the shared paginated response shape already added to the Spring project."
      />

      <div className="grid gap-6 rounded-[2rem] border border-base-300 bg-base-100 p-6 shadow-sm lg:grid-cols-[1fr_auto_auto]">
        <label className="input input-bordered flex h-14 items-center gap-3 rounded-full">
          <Search className="h-4 w-4 text-base-content/50" />
          <input
            type="text"
            className="grow"
            placeholder="Search by title, ISBN, or description"
            value={query.keyword}
            onChange={(event) => setQuery((current) => ({ ...current, keyword: event.target.value, page: 0 }))}
          />
        </label>

        <select
          className="select select-bordered h-14 rounded-full"
          value={query.sortBy}
          onChange={(event) => setQuery((current) => ({ ...current, sortBy: event.target.value }))}
        >
          <option value="title">Title</option>
          <option value="price">Price</option>
          <option value="stock">Stock</option>
          <option value="isbn">ISBN</option>
        </select>

        <select
          className="select select-bordered h-14 rounded-full"
          value={query.sortDir}
          onChange={(event) => setQuery((current) => ({ ...current, sortDir: event.target.value }))}
        >
          <option value="asc">Ascending</option>
          <option value="desc">Descending</option>
        </select>
      </div>

      {loading ? (
        <LoadingState label="Fetching the latest titles..." />
      ) : (
        <div className="grid gap-6 md:grid-cols-2 xl:grid-cols-3">
          {items.map((book) => (
            <BookCard key={book.id} book={book} />
          ))}
        </div>
      )}

      <div className="flex flex-col items-center justify-between gap-4 rounded-[2rem] border border-base-300 bg-base-100 p-5 shadow-sm sm:flex-row">
        <p className="text-sm text-base-content/70">
          Page {(page?.page ?? 0) + 1} of {page?.totalPages ?? 1} • {page?.totalElements ?? 0} books found
        </p>
        <div className="join">
          <button
            className="btn join-item rounded-l-full"
            disabled={(page?.page ?? 0) <= 0}
            onClick={() => setQuery((current) => ({ ...current, page: Math.max(current.page - 1, 0) }))}
          >
            Previous
          </button>
          <button
            className="btn join-item rounded-r-full"
            disabled={page ? page.page + 1 >= page.totalPages : true}
            onClick={() => setQuery((current) => ({ ...current, page: current.page + 1 }))}
          >
            Next
          </button>
        </div>
      </div>
    </div>
  );
};

