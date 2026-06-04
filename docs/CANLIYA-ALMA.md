# Canli Ortam ve Deployment

Bu rehber, MVP sistemini production ortaminda Docker tabanli calistirmak icin temel adimlari icerir.

## 1) Production Prensibi

Backend `prod`/`docker` profilinde su prensiplerle calisir:
- Datasource bilgileri ortam degiskenlerinden gelir
- `ddl-auto: validate` kullanilir
- RSS cron gorevi her 3 saatte bir tetiklenir

Veritabani semasi Flyway migration ile yonetilir.

## 2) Gerekli Ortam Degiskenleri (Backend)

En az su degiskenler set edilmelidir:
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `SPRING_PROFILES_ACTIVE` (`docker` veya `prod`)

## 3) Docker Compose ile Canliya Alma

Sunucuda proje klasorunde:

```bash
docker compose pull
docker compose up -d --build
```

Durumu kontrol:
```bash
docker compose ps
docker compose logs -f backend
```

Health kontrol:
- `http://<sunucu-adresi>:8080/actuator/health`

## 4) Reverse Proxy ve Domain (Onerilen)

Production ortaminda:
- Frontend ve backend'i Nginx/Traefik arkasina alin
- HTTPS (Let's Encrypt) aktif edin
- CORS policy'sini wildcard yerine domain bazli sinirlayin

## 5) Guvenlik ve Operasyon Onerileri

- DB sifrelerini compose dosyasina sabit yazmak yerine secret manager kullanin
- Duzenli DB backup alin
- Container image'larini sabit tag ile versiyonlayin
- Kaynak limitleri ekleyin (CPU/RAM)
- Log ve metrikleri merkezi bir platforma toplayin

## 6) Deployment Stratejisi

MVP icin pratik strateji:
- `main` branch merge -> CI calisir
- Build basariliysa sunucuda `docker compose up -d --build`
- Healthcheck basariliysa rollout tamam

Geri alma icin:
- Onceki stabil image tag'ine donup yeniden ayağa kaldirin
