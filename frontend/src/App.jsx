import { useEffect, useMemo, useState } from "react";
import NewsCard from "./components/NewsCard";
import StatCard from "./components/StatCard";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? "http://localhost:8080";
const API_KEY = import.meta.env.VITE_API_KEY ?? "change-me-in-prod";

const defaultHeaders = {
  "Content-Type": "application/json",
  "X-API-KEY": API_KEY,
};

export default function App() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [fetching, setFetching] = useState(false);
  const [error, setError] = useState("");
  const [query, setQuery] = useState("");

  const loadTodayNews = async () => {
    setLoading(true);
    setError("");
    try {
      const response = await fetch(`${API_BASE_URL}/api/v1/news/today`, {
        headers: defaultHeaders,
      });
      if (!response.ok) {
        throw new Error("Failed to load latest AI news.");
      }
      const data = await response.json();
      setItems(Array.isArray(data) ? data : []);
    } catch (err) {
      setError(err.message ?? "Unknown error");
    } finally {
      setLoading(false);
    }
  };

  const triggerFetch = async () => {
    setFetching(true);
    try {
      const response = await fetch(`${API_BASE_URL}/api/v1/news/fetch`, {
        method: "POST",
        headers: defaultHeaders,
      });
      if (!response.ok) {
        throw new Error("RSS aggregation trigger failed");
      }
      await loadTodayNews();
    } catch (err) {
      setError(err.message ?? "Unknown error");
    } finally {
      setFetching(false);
    }
  };

  useEffect(() => {
    loadTodayNews();
  }, []);

  const filteredItems = useMemo(() => {
    const normalized = query.trim().toLowerCase();
    if (!normalized) {
      return items;
    }
    return items.filter((item) =>
      `${item.title} ${item.summary} ${item.sourcePlatform}`.toLowerCase().includes(normalized)
    );
  }, [items, query]);

  const stats = useMemo(() => {
    const sourceSet = new Set(items.map((i) => i.sourcePlatform));
    return {
      total: items.length,
      sources: sourceSet.size,
      filtered: filteredItems.length,
    };
  }, [items, filteredItems.length]);

  return (
    <main className="min-h-screen bg-slate-950 text-slate-100">
      <div className="flex min-h-screen">
        <aside className="hidden w-72 flex-col border-r border-slate-800/80 bg-slate-900/70 p-6 lg:flex">
          <div className="mb-8">
            <p className="text-xs uppercase tracking-[0.3em] text-cyan-400">AI Platform</p>
            <h2 className="mt-2 text-2xl font-bold text-white">News Radar</h2>
            <p className="mt-2 text-sm text-slate-400">TailAdmin-inspired free dashboard layout</p>
          </div>
          <nav className="space-y-2 text-sm">
            <div className="rounded-lg border border-cyan-500/40 bg-cyan-500/10 px-3 py-2 text-cyan-300">
              AI News Feed
            </div>
            <div className="rounded-lg px-3 py-2 text-slate-400">Career GPS (next)</div>
            <div className="rounded-lg px-3 py-2 text-slate-400">Startup Radar (next)</div>
            <div className="rounded-lg px-3 py-2 text-slate-400">Content Generators (next)</div>
          </nav>
        </aside>

        <section className="mx-auto w-full max-w-7xl px-6 py-8">
          <header className="mb-6 flex flex-col gap-4 lg:flex-row lg:items-center lg:justify-between">
            <div>
              <p className="text-xs uppercase tracking-[0.2em] text-cyan-400">AI Intelligence Platform</p>
              <h1 className="mt-1 text-3xl font-bold text-white">AI News Radar Dashboard</h1>
              <p className="mt-2 text-sm text-slate-400">Daily AI updates from curated free RSS sources.</p>
            </div>
            <div className="flex flex-col gap-2 sm:flex-row">
              <input
                value={query}
                onChange={(e) => setQuery(e.target.value)}
                placeholder="Search title, summary, source..."
                className="w-full rounded-lg border border-slate-700 bg-slate-900 px-4 py-2 text-sm text-slate-100 outline-none ring-cyan-500 placeholder:text-slate-500 focus:ring-2 sm:w-72"
              />
              <button
                onClick={triggerFetch}
                disabled={fetching}
                className="rounded-lg bg-cyan-500 px-4 py-2 text-sm font-semibold text-slate-950 transition hover:bg-cyan-400 disabled:cursor-not-allowed disabled:opacity-70"
              >
                {fetching ? "Refreshing..." : "Fetch Latest"}
              </button>
            </div>
          </header>

          <section className="mb-6 grid gap-4 sm:grid-cols-2 xl:grid-cols-3">
            <StatCard title="Today's Total News" value={stats.total} subtitle="All fetched items for today" />
            <StatCard title="Active Sources" value={stats.sources} subtitle="Distinct source platforms" />
            <StatCard title="Filtered Result" value={stats.filtered} subtitle="Current query result count" />
          </section>

          {error && (
            <div className="mb-6 rounded-lg border border-rose-700 bg-rose-950/40 p-4 text-sm text-rose-200">
              {error}
            </div>
          )}

          {loading ? (
            <div className="text-sm text-slate-400">Loading today&apos;s AI news...</div>
          ) : filteredItems.length === 0 ? (
            <div className="rounded-lg border border-slate-800 bg-slate-900 p-6 text-sm text-slate-400">
              No AI news found for today.
            </div>
          ) : (
            <div className="grid gap-5 md:grid-cols-2 2xl:grid-cols-3">
              {filteredItems.map((item) => (
                <NewsCard key={item.id ?? item.url} item={item} />
              ))}
            </div>
          )}
        </section>
      </div>
    </main>
  );
}
