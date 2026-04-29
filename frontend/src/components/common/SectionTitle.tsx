type SectionTitleProps = {
  eyebrow: string;
  title: string;
  description: string;
};

export const SectionTitle = ({ eyebrow, title, description }: SectionTitleProps) => (
  <div className="max-w-2xl space-y-3">
    <p className="text-sm font-black uppercase tracking-[0.28em] text-primary">{eyebrow}</p>
    <h2 className="font-display text-3xl leading-tight text-base-content md:text-5xl">{title}</h2>
    <p className="text-base leading-7 text-base-content/70">{description}</p>
  </div>
);

