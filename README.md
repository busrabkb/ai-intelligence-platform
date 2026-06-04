# AI Intelligence Platform (MVP - AI News Radar)

Production-ready monorepo scaffold for an AI Intelligence Platform with:
- `backend`: Spring Boot 3.x + Java 21 (Hexagonal Architecture)
- `frontend`: React + Vite + Tailwind CSS

This MVP focuses on **AI News Radar**:
- Aggregates AI news from RSS feeds
- Stores and deduplicates in PostgreSQL
- Exposes REST APIs for dashboard consumption
- Displays daily updates in a clean tech dashboard

## Project Structure

```text
.
├── backend
├── frontend
├── docker-compose.yml
└── .github/workflows/ci.yml
```

## Local Run (Without Docker)

### Prerequisites
- Java 21
- Maven 3.9+
- Node.js 20+
- PostgreSQL 16 (or adjust local profile)

### Backend
```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## Docker Run

```bash
docker compose up --build
```

Services:
- Frontend: `http://localhost:5173`
- Backend: `http://localhost:8080`
- Postgres: `localhost:5432`

## API Endpoints

- `GET /api/v1/news` - paginated AI news list
- `GET /api/v1/news/today` - today-only AI news
- `POST /api/v1/news/fetch` - trigger manual RSS fetch
- `GET /actuator/health` - health check

## Security

- API requests under `/api/**` require `X-API-KEY`
- Correlation id is returned in `X-Correlation-Id`
- Basic per-client rate limiting is enabled
- Spring Security headers are enabled for safer defaults

## Profiles

- `local`: PostgreSQL on localhost, `ddl-auto=update`, cron every 10 minutes
- `test`: in-memory H2, `ddl-auto=create-drop`, scheduler disabled
- `prod`: env-driven datasource, `ddl-auto=validate`, cron every 3 hours

## CI

GitHub Actions pipeline in `.github/workflows/ci.yml`:
- Backend build + tests
- Frontend build + lint

## Dokumantasyon (TR)

- Proje amaci: `docs/PROJE-AMACI.md`
- Kurulum: `docs/KURULUM.md`
- Lokalde calistirma: `docs/LOKAL-CALISTIRMA.md`
- Canliya alma (deployment): `docs/CANLIYA-ALMA.md`
- API curl istekleri: `docs/API-CURL-ISTEKLERI.md`
- Gelecek projeler icin master prompt: `docs/MASTER-PROMPT-MIKROSERVIS-GUVENLIK.md`
- Kullanilan tasarim desenleri: `docs/TASARIM-DESENLERI.md`
