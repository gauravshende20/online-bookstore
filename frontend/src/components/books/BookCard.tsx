import { Link } from "react-router-dom";
import type { BookSummary } from "@/types/book";
import { formatCurrency } from "@/utils/format";

export const BookCard = ({ book }: { book: BookSummary }) => {
  return (
    <article className="group flex h-full flex-col rounded-[2rem] border border-base-300 bg-base-100 p-5 shadow-sm transition duration-300 hover:-translate-y-1 hover:shadow-xl">
      <div className="mb-5 flex aspect-[4/5] items-end rounded-[1.5rem] bg-[radial-gradient(circle_at_top,_rgba(212,161,97,0.22),_transparent_45%),linear-gradient(135deg,_#1f2937,_#111827)] p-5">
        <div className="rounded-2xl bg-base-100/10 px-3 py-2 text-xs font-bold uppercase tracking-[0.28em] text-white/80 backdrop-blur">
          {book.categoryName}
        </div>
      </div>
      <div className="flex flex-1 flex-col gap-3">
        <div>
          <p className="text-xs font-semibold uppercase tracking-[0.22em] text-base-content/50">{book.authorName}</p>
          <h3 className="mt-2 font-display text-2xl leading-tight">{book.title}</h3>
        </div>
        <p className="line-clamp-3 text-sm leading-6 text-base-content/70">{book.description}</p>
        <div className="mt-auto flex items-center justify-between pt-4">
          <div>
            <p className="text-xs uppercase tracking-[0.22em] text-base-content/50">From</p>
            <p className="text-xl font-black text-primary">{formatCurrency(book.price)}</p>
          </div>
          <Link to={`/books/${book.id}`} className="btn btn-outline rounded-full">
            View details
          </Link>
        </div>
      </div>
    </article>
  );
};

