# API Curl Istekleri (Local)

Bu dosya Postman yerine localde hizli test icin kullanilacak `curl` komutlarini icerir.

## On Kosul

- Backend calisiyor olmali: `http://localhost:8080`
- API key ayari backend ile eslesmeli

Ornek local API key:
```bash
export API_KEY=change-me-in-prod
```

PowerShell:
```powershell
$env:API_KEY="change-me-in-prod"
```

## 1) Health Check

```bash
curl -X GET "http://localhost:8080/actuator/health"
```

## 2) Tum Haberler (Paginated)

```bash
curl -X GET "http://localhost:8080/api/v1/news?page=0&size=20" \
  -H "X-API-KEY: $API_KEY"
```

PowerShell:
```powershell
curl.exe -X GET "http://localhost:8080/api/v1/news?page=0&size=20" -H "X-API-KEY: $env:API_KEY"
```

## 3) Bugunun Haberleri

```bash
curl -X GET "http://localhost:8080/api/v1/news/today" \
  -H "X-API-KEY: $API_KEY"
```

PowerShell:
```powershell
curl.exe -X GET "http://localhost:8080/api/v1/news/today" -H "X-API-KEY: $env:API_KEY"
```

## 4) RSS Fetch'i Manuel Tetikleme

```bash
curl -X POST "http://localhost:8080/api/v1/news/fetch" \
  -H "X-API-KEY: $API_KEY" \
  -H "Content-Type: application/json"
```

PowerShell:
```powershell
curl.exe -X POST "http://localhost:8080/api/v1/news/fetch" -H "X-API-KEY: $env:API_KEY" -H "Content-Type: application/json"
```

## 5) Yetkisiz Istek Testi (401 Beklenir)

```bash
curl -X GET "http://localhost:8080/api/v1/news/today"
```

## 6) Rate Limit Testi (429 Beklenir)

Asagidaki loop cok hizli istek gonderir:

```bash
for i in {1..150}; do
  curl -s -o /dev/null -w "%{http_code}\n" \
    -H "X-API-KEY: $API_KEY" \
    "http://localhost:8080/api/v1/news/today";
done
```
