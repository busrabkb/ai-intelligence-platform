# Proje Amaci

## Neden Bu Platform?

`AI Intelligence Platform`, yapay zeka ekosistemindeki gelismeleri takip etmeyi kolaylastiran, moduler ve buyumeye hazir bir altyapi sunar.

Bu MVP surumunde hedef:
- Gunluk AI haberlerini ucretsiz RSS kaynaklarindan otomatik toplamak
- Veriyi normalize edip tekrar eden kayitlari engellemek
- Dashboard uzerinden teknik ekiplerin hizlica takip etmesini saglamak

## Bu MVP'de Neler Var?

- `AI News Radar` modulu
- Spring Boot tabanli backend API
- React tabanli modern frontend dashboard
- PostgreSQL kalici veri katmani
- Docker ile tek komutla ayağa kaldirma
- Profil bazli ortam yapisi (`local`, `test`, `prod`, `docker`)

## Uzun Vadeli Hedef

Bu temel, ileride ayni monorepo icinde su modullerle genisletilecek sekilde tasarlanmistir:
- AI Career GPS
- Startup Radar
- AI Content Generators

Hexagonal mimari sayesinde is kurallari framework bagimliligindan ayrilarak korunur; bu da uzun vadede bakim maliyetini dusurur.
