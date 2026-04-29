export const LoadingState = ({ label = "Loading..." }: { label?: string }) => (
  <div className="flex min-h-[240px] items-center justify-center">
    <div className="flex items-center gap-3 rounded-full border border-base-300 bg-base-100 px-5 py-3 shadow-sm">
      <span className="loading loading-spinner loading-md text-primary" />
      <span className="text-sm font-semibold text-base-content/70">{label}</span>
    </div>
  </div>
);

