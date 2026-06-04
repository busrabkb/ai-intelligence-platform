export default function StatCard({ title, value, subtitle }) {
  return (
    <div className="rounded-2xl border border-slate-800/80 bg-slate-900/80 p-4 shadow-xl shadow-slate-950/20 backdrop-blur">
      <p className="text-xs uppercase tracking-wider text-slate-400">{title}</p>
      <p className="mt-2 text-2xl font-semibold text-white">{value}</p>
      <p className="mt-1 text-xs text-slate-400">{subtitle}</p>
    </div>
  );
}
