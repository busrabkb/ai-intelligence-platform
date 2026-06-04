# Lokalde Calistirma

Bu dokuman iki farkli senaryoyu anlatir:
- Docker ile tum sistemi birlikte calistirma
- Docker olmadan backend/frontend ayri calistirma

## 1) Docker ile Calistirma (Onerilen)

Proje kok dizininde:

```bash
docker compose up --build
```

Calisan servisler:
- Frontend: `http://localhost:5173`
- Backend: `http://localhost:8080`
- PostgreSQL: `localhost:5432`

Arka planda calistirmak icin:
```bash
docker compose up -d --build
```

Durdurmak icin:
```bash
docker compose down
```

Volume dahil sifirlamak isterseniz:
```bash
docker compose down -v
```

## 2) Docker Olmadan Calistirma

### Adim 1 - PostgreSQL

Local PostgreSQL uzerinde su DB ve kullaniciyi olusturun:
- Database: `ai_radar`
- Username: `ai_radar_user`
- Password: `ai_radar_password`

### Adim 2 - Backend (local profili)

```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

`local` profil ozellikleri:
- DB: `jdbc:postgresql://localhost:5432/ai_radar`
- `ddl-auto: update`
- RSS cron: her 10 dakika

### Adim 3 - Frontend

```bash
cd frontend
npm install
npm run dev
```

Varsayilan API adresi:
- `VITE_API_BASE_URL=http://localhost:8080`

## Manual RSS Tetikleme

Dashboard'dan `Fetch Latest` butonuyla veya API ile:

```bash
curl -X POST http://localhost:8080/api/v1/news/fetch
```

## Sik Karsilasilan Durumlar

- Backend DB baglanamiyorsa:
  - PostgreSQL portu/dbilgilerini kontrol edin
  - `backend/src/main/resources/application-local.yml` ayarlarini dogrulayin
- Frontend veri cekemiyorsa:
  - Backend'in ayakta oldugunu ve `8080` portunu kontrol edin
  - `frontend/.env` icindeki `VITE_API_BASE_URL` degerini kontrol edin
