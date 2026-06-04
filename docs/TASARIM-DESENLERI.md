# Kullanilan Tasarim Desenleri

Projede desenleri "sadece gerekli yerde" kullandik:

## 1) Factory Pattern

- Dosya: `backend/src/main/java/com/aiintelligence/radar/domain/service/NewsFactory.java`
- Neden: RSS item'larini domain `News` nesnesine merkezi ve tutarli sekilde cevirme.
- Fayda: Nesne olusturma mantigi tek yerde toplandi.

## 2) Strategy Pattern

- Arayuz: `backend/src/main/java/com/aiintelligence/radar/domain/rss/RssSourceResolverStrategy.java`
- Implementasyon: `backend/src/main/java/com/aiintelligence/radar/domain/rss/EnumBasedRssSourceResolverStrategy.java`
- Kullanim: `backend/src/main/java/com/aiintelligence/radar/adapter/out/rss/RssFeedAdapter.java`
- Neden: Feed source string degerinden `SourcePlatform` cozumleme stratejisini degistirilebilir yapmak.
- Fayda: Ileride AI/ML tabanli source mapleme gibi farkli stratejiler kolayca eklenebilir.

## 3) Policy Pattern (Business Rule)

- Arayuz: `backend/src/main/java/com/aiintelligence/radar/domain/policy/NewsSavePolicy.java`
- Implementasyon: `backend/src/main/java/com/aiintelligence/radar/domain/policy/UniqueUrlNewsSavePolicy.java`
- Kullanim: `backend/src/main/java/com/aiintelligence/radar/application/usecase/NewsUseCaseService.java`
- Neden: "Bu haber kaydedilmeli mi?" kararini use-case icinden cikarmak.
- Fayda: Kaydetme kurallari (duplicate kontrol, kalite skoru, source guvenilirligi vb.) buyudukce izole sekilde genisletilir.

## Not

Bu asamada Singleton/Observer/Decorator gibi desenleri bilerek eklemedik; mevcut ihtiyaca gore gereksiz karmasikligi onlemek icin yalnizca deger katan desenleri kullandik.
