import { useEffect } from "react";
import { useParams } from "react-router-dom";
import { LoadingState } from "@/components/common/LoadingState";
import { useAppDispatch } from "@/hooks/useAppDispatch";
import { useAppSelector } from "@/hooks/useAppSelector";
import { addToCart } from "@/store/slices/cartSlice";
import { fetchBookById } from "@/store/slices/booksSlice";
import { formatCurrency } from "@/utils/format";

export const BookDetailPage = () => {
  const { bookId = "" } = useParams();
  const dispatch = useAppDispatch();
  const { selectedBook, loading } = useAppSelector((state) => state.books);

  useEffect(() => {
    void dispatch(fetchBookById(bookId));
  }, [bookId, dispatch]);

  if (loading || !selectedBook) {
    return <LoadingState label="Loading book details..." />;
  }

  return (
    <div className="grid gap-8 lg:grid-cols-[0.8fr_1.2fr]">
      <div className="rounded-[2rem] bg-[linear-gradient(145deg,_#111827,_#1d4ed8)] p-8 shadow-2xl">
        <div className="flex h-full min-h-[420px] items-end rounded-[1.5rem] border border-white/10 bg-white/5 p-6">
          <div>
            <p className="text-sm uppercase tracking-[0.25em] text-white/70">{selectedBook.categoryName}</p>
            <h1 className="mt-3 font-display text-5xl text-white">{selectedBook.title}</h1>
            <p className="mt-4 text-white/75">{selectedBook.authorName}</p>
          </div>
        </div>
      </div>

      <div className="space-y-6 rounded-[2rem] border border-base-300 bg-base-100 p-8 shadow-sm">
        <div>
          <p className="text-sm uppercase tracking-[0.25em] text-primary">Book details</p>
          <h2 className="mt-3 font-display text-5xl leading-tight">{selectedBook.title}</h2>
          <p className="mt-4 text-lg text-base-content/70">{selectedBook.description}</p>
        </div>

        <div className="grid gap-4 sm:grid-cols-3">
          <div className="rounded-2xl bg-base-200 p-4">
            <p className="text-xs uppercase tracking-[0.22em] text-base-content/50">Author</p>
            <p className="mt-2 font-semibold">{selectedBook.authorName}</p>
          </div>
          <div className="rounded-2xl bg-base-200 p-4">
            <p className="text-xs uppercase tracking-[0.22em] text-base-content/50">ISBN</p>
            <p className="mt-2 font-semibold">{selectedBook.isbn}</p>
          </div>
          <div className="rounded-2xl bg-base-200 p-4">
            <p className="text-xs uppercase tracking-[0.22em] text-base-content/50">In stock</p>
            <p className="mt-2 font-semibold">{selectedBook.stock}</p>
          </div>
        </div>

        <div className="flex flex-col gap-4 rounded-[1.5rem] border border-base-300 p-5 sm:flex-row sm:items-center sm:justify-between">
          <div>
            <p className="text-xs uppercase tracking-[0.22em] text-base-content/50">Price</p>
            <p className="mt-1 text-4xl font-black text-primary">{formatCurrency(selectedBook.price)}</p>
          </div>
          <button
            className="btn btn-primary rounded-full px-8"
            onClick={() => void dispatch(addToCart({ bookId: selectedBook.id, quantity: 1 }))}
          >
            Add to cart
          </button>
        </div>
      </div>
    </div>
  );
};

