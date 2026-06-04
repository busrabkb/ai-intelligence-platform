export default function NewsCard({ item }) {
  return (
    <article className="group rounded-2xl border border-slate-800/80 bg-slate-900/80 p-5 shadow-xl shadow-slate-950/20 transition hover:-translate-y-1 hover:border-cyan-500/60">
      <div className="mb-3 flex items-center justify-between gap-3 text-xs text-slate-400">
        <span className="rounded-full border border-cyan-400/30 bg-cyan-500/10 px-2 py-1 text-cyan-300">
          {item.sourcePlatform}
        </span>
        <time dateTime={item.publishedAt}>
          {new Date(item.publishedAt).toLocaleString()}
        </time>
      </div>
      <h3 className="mb-2 line-clamp-2 text-lg font-semibold text-slate-100">{item.title}</h3>
      <p className="mb-4 line-clamp-3 text-sm leading-relaxed text-slate-300">
        {item.summary || "No summary available."}
      </p>
      <a
        className="inline-flex rounded-lg bg-cyan-500 px-3 py-2 text-sm font-medium text-slate-950 transition group-hover:bg-cyan-400"
        href={item.url}
        target="_blank"
        rel="noreferrer"
      >
        Read Article
      </a>
    </article>
  );
}
