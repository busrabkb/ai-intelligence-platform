CREATE TABLE IF NOT EXISTS news (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(500) NOT NULL,
    summary VARCHAR(4000),
    url VARCHAR(1000) NOT NULL,
    source_platform VARCHAR(50) NOT NULL,
    published_at TIMESTAMP WITH TIME ZONE NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT uk_news_url UNIQUE (url)
);

CREATE INDEX IF NOT EXISTS idx_news_published_at ON news(published_at DESC);
