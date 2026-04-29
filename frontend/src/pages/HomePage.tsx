import { ArrowRight, Sparkles } from "lucide-react";
import { Link } from "react-router-dom";
import { BookCard } from "@/components/books/BookCard";
import { SectionTitle } from "@/components/common/SectionTitle";
import type { BookSummary } from "@/types/book";

const featuredBooks: BookSummary[] = [
  {
    id: 1,
    title: "The Architecture of Calm Systems",
    isbn: "978000000001",
    description: "A thoughtful guide to designing software that stays clear under pressure and scales with grace.",
    price: 34.99,
    stock: 12,
    authorName: "Ava Sinclair",
    categoryName: "Engineering",
  },
  {
    id: 2,
    title: "Narratives for Builders",
    isbn: "978000000002",
    description: "A collection of essays on product thinking, taste, and shipping digital experiences that feel alive.",
    price: 28.5,
    stock: 8,
    authorName: "Julian Hart",
    categoryName: "Product",
  },
  {
    id: 3,
    title: "Designing Remarkable Stores",
    isbn: "978000000003",
    description: "Retail strategy meets interface craft in this practical handbook for modern commerce teams.",
    price: 41,
    stock: 5,
    authorName: "Mina Duarte",
    categoryName: "Business",
  },
];

const categories = [
  "Software Architecture",
  "Design Thinking",
  "Product Strategy",
  "Business Storytelling",
];

export const HomePage = () => {
  return (
    <div className="space-y-20 pb-10">
      <section className="grid gap-8 overflow-hidden rounded-[2rem] border border-base-300 bg-base-100 p-8 shadow-sm lg:grid-cols-[1.2fr_0.8fr] lg:p-12">
        <div className="space-y-6">
          <div className="badge badge-secondary badge-outline gap-2 rounded-full px-4 py-4">
            <Sparkles className="h-4 w-4" />
            Carefully curated for curious readers
          </div>
          <div className="space-y-4">
            <h1 className="font-display text-5xl leading-[0.95] md:text-7xl">
              Books that sharpen how teams think, build, and grow.
            </h1>
            <p className="max-w-2xl text-lg leading-8 text-base-content/70">
              Discover standout titles across engineering, design, and business with a storefront built for fast browsing and frictionless checkout.
            </p>
          </div>
          <div className="flex flex-col gap-3 sm:flex-row">
            <Link to="/books" className="btn btn-primary rounded-full px-6">
              Explore catalog
              <ArrowRight className="h-4 w-4" />
            </Link>
            <Link to="/register" className="btn btn-outline rounded-full px-6">
              Create account
            </Link>
          </div>
          <div className="grid gap-4 pt-4 sm:grid-cols-3">
            {[
              { value: "5k+", label: "Readers served" },
              { value: "320+", label: "Curated titles" },
              { value: "24h", label: "Fast dispatch" },
            ].map((stat) => (
              <div key={stat.label} className="rounded-2xl bg-base-200 p-4">
                <p className="font-display text-3xl">{stat.value}</p>
                <p className="mt-1 text-sm text-base-content/60">{stat.label}</p>
              </div>
            ))}
          </div>
        </div>
        <div className="grid gap-4">
          <div className="rounded-[2rem] bg-[linear-gradient(135deg,_#0f172a,_#1d4ed8)] p-6 text-white shadow-2xl">
            <p className="text-sm uppercase tracking-[0.25em] text-white/70">Editor’s note</p>
            <h2 className="mt-3 font-display text-3xl">Build a bookshelf with more signal and less noise.</h2>
            <p className="mt-4 text-sm leading-7 text-white/80">
              Handpicked collections, detailed previews, and clean account flows make this storefront feel dependable on every screen.
            </p>
          </div>
          <div className="grid gap-3 sm:grid-cols-2">
            {categories.map((category) => (
              <div key={category} className="rounded-[1.5rem] border border-base-300 bg-base-200 p-5">
                <p className="text-sm font-semibold uppercase tracking-[0.22em] text-base-content/50">Category</p>
                <p className="mt-3 font-display text-2xl">{category}</p>
              </div>
            ))}
          </div>
        </div>
      </section>

      <section className="space-y-8">
        <SectionTitle
          eyebrow="Featured Shelf"
          title="A storefront that feels editorial, not generic."
          description="The landing experience highlights a bold visual rhythm, clear calls to action, and book cards designed to stay readable on mobile and desktop."
        />
        <div className="grid gap-6 md:grid-cols-2 xl:grid-cols-3">
          {featuredBooks.map((book) => (
            <BookCard key={book.id} book={book} />
          ))}
        </div>
      </section>
    </div>
  );
};

