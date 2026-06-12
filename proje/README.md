# Yazılım Test Mühendisliği - API Otomatik Regresyon Testi Projesi

## Proje Genel Bakış

Bu proje, **Rest Assured** kütüphanesi kullanılarak **Java/Maven/JUnit 5** altyapısında geliştirilmiş bir **API otomatik regresyon test projesidir**.

Test edilen API: [https://reqres.in](https://reqres.in) — Ücretsiz, test amaçlı tasarlanmış gerçek HTTP yanıtları döndüren mock REST API.

---

## Proje Yapısı

```
api-regression-tests/
├── pom.xml                             # Maven bağımlılıkları
└── src/
    └── test/
        └── java/
            └── com/testmuh/
                ├── config/
                │   ├── ApiConfig.java          # Sabitler (URL, timeout, endpoint)
                │   └── BaseTest.java           # Ortak test konfigürasyonu
                ├── model/
                │   ├── User.java               # Kullanıcı modeli
                │   ├── CreateUserRequest.java  # POST kullanıcı modeli
                │   └── AuthRequest.java        # Register/Login modeli
                └── tests/
                    ├── GetUserTests.java        # GET istekleri (6 test)
                    ├── PostCreateUserTests.java # POST kullanıcı oluşturma (5 test)
                    ├── PostAuthTests.java       # POST kimlik doğrulama (5 test)
                    └── FullRegressionTests.java # Kapsamlı senaryo testleri (4 test)
```

---

## Kullanılan Teknolojiler

| Teknoloji | Versiyon | Amaç |
|-----------|----------|------|
| Java | 11+ | Programlama dili |
| Maven | 3.x | Bağımlılık yönetimi & build |
| JUnit 5 | 5.10.2 | Test framework |
| Rest Assured | 5.4.0 | API test kütüphanesi |
| Hamcrest | 2.2 | Assertion kütüphanesi |
| Jackson | 2.16.1 | JSON serileştirme |

---

## Test Senaryoları

### 📋 GET İstekleri (`GetUserTests.java`) — 6 Test

| Test ID | Açıklama | Kontroller |
|---------|----------|------------|
| TEST-01 | GET /users?page=1 → Kullanıcı listesi | Status 200, page=1, per_page=6, data boş değil |
| TEST-02 | GET /users?page=2 → İkinci sayfa | Status 200, data listesi var |
| TEST-03 | GET /users/2 → ID ile tekil kullanıcı | Status 200, email/first_name/last_name doğru |
| TEST-04 | GET /users/9999 → Var olmayan kullanıcı | Status 404, body {} |
| TEST-05 | GET /users → Yanıt süre kontrolü | Süre < 3000ms, Status 200 |
| TEST-06 | GET /unknown → Kaynak listesi | Status 200, color başlar #, pantone_value var |

### 📋 POST - Kullanıcı Oluşturma (`PostCreateUserTests.java`) — 5 Test

| Test ID | Açıklama | Kontroller |
|---------|----------|------------|
| TEST-07 | POST /users - Model nesnesi ile | Status 201, name/job/id/createdAt doğru |
| TEST-08 | POST /users - HashMap ile | Status 201, name/job doğru |
| TEST-09 | POST /users - Raw JSON String ile | Status 201, name/job doğru |
| TEST-10 | POST /users - Tam response doğrulama | Status 201, tüm alanlar JUnit assertion ile |
| TEST-11 | POST /users - Yanıt süre kontrolü | Süre < 3000ms, Status 201 |

### 📋 POST - Kimlik Doğrulama (`PostAuthTests.java`) — 5 Test

| Test ID | Açıklama | Kontroller |
|---------|----------|------------|
| TEST-12 | POST /register - Başarılı kayıt | Status 200, id > 0, token boş değil |
| TEST-13 | POST /register - Şifresiz (hata) | Status 400, error="Missing password" |
| TEST-14 | POST /login - Başarılı giriş | Status 200, token boş değil, süre < 3000ms |
| TEST-15 | POST /login - Şifresiz (hata) | Status 400, error="Missing password" |
| TEST-16 | POST /register - Süre kontrolü | Süre < 3000ms, Status 200 |

### 📋 Kapsamlı Regresyon (`FullRegressionTests.java`) — 4 Test

| Test ID | Açıklama | Kontroller |
|---------|----------|------------|
| FULL-01 | GET /users tam doğrulama | Status, Headers, Body, Süre |
| FULL-02 | POST kullanıcı oluştur → GET doğrula | İki adımlı senaryo testi |
| FULL-03 | POST login → Token → GET users | Auth flow E2E test |
| FULL-04 | Hata senaryoları (404 + 400) | Hata kodu ve mesaj doğrulama |

---

## Testlerin Çalıştırılması

### Tüm Testleri Çalıştır
```bash
mvn test
```

### Belirli Test Sınıfını Çalıştır
```bash
mvn test -Dtest=GetUserTests
mvn test -Dtest=PostCreateUserTests
mvn test -Dtest=PostAuthTests
mvn test -Dtest=FullRegressionTests
```

### Test Raporunu Görüntüle
```
target/surefire-reports/
```

---

## Kontrol Edilen Koşullar

Her test aşağıdaki **üç** ana kontrol kriterini doğrular:

1. ✅ **Status Code Kontrolü** — Beklenen HTTP durum kodu (200, 201, 400, 404 vb.)
2. ✅ **Response Body Değer Kontrolleri** — Dönen JSON içindeki alan değerleri
3. ✅ **Yanıt Süre Kontrolü** — Yanıt süresi 3000ms (3 saniye) altında olmalı

---

## Rest Assured Kaynakları

- 🌐 [https://rest-assured.io/](https://rest-assured.io/)
- 📦 [https://github.com/rest-assured/rest-assured](https://github.com/rest-assured/rest-assured)
