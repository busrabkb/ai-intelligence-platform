# Kurulum Rehberi

## Gereksinimler

Asagidaki surumler onerilir:
- Java 21
- Maven 3.9+
- Node.js 20+
- Docker + Docker Compose (opsiyonel ama onerilir)
- PostgreSQL 16 (Docker disi local kullanim icin)

## Projeyi Klonlama

```bash
git clone <repo-url>
cd ai-intelligence-platform
```

## Ortam Dosyalari

Backend ornek degiskenleri:
```bash
cp backend/.env.example backend/.env
```

Frontend ornek degiskenleri:
```bash
cp frontend/.env.example frontend/.env
```

Not: Windows PowerShell kullaniyorsaniz `Copy-Item` komutunu kullanabilirsiniz.

## Bagimliliklarin Yuklenmesi (Docker disi)

Frontend:
```bash
cd frontend
npm install
cd ..
```

Backend Maven bagimliliklari ilk build/run sirasinda otomatik indirilir.

## Ilk Dogrulama

Backend health endpoint:
- `http://localhost:8080/actuator/health`

Frontend:
- `http://localhost:5173`
