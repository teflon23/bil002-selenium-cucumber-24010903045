# BIL 002 — Kısım 2: Selenium + Cucumber Web UI Test Otomasyonu

[![UI Tests](https://github.com/teflon23/bil002-selenium-cucumber-24010903045/actions/workflows/ui-tests.yml/badge.svg)](https://github.com/teflon23/bil002-selenium-cucumber-24010903045/actions/workflows/ui-tests.yml)

Sakarya Uygulamalı Bilimler Üniversitesi, **BIL 002 Yazılım Doğrulama ve Sınama** dönem projesinin
Kısım 2'si: Gherkin senaryolarıyla sürülen, Page Object Model mimarisinde Selenium 4 UI test otomasyonu.

## Test edilen uygulama

**[SauceDemo](https://www.saucedemo.com)**: Sauce Labs'in otomasyon eğitimi için yayınladığı demo
e-ticaret sitesi.

Seçilme nedenleri:
- Giriş → ürün listesi → sepet → üç adımlı ödeme zinciriyle **gerçekçi, çok sayfalı bir E2E akış** sunuyor.
- Herkese açık ve kararlı; otomasyona izin veriyor ve **demo hesapları** sitenin kendi giriş sayfasında
  yayımlanıyor (gerçek kişisel veri kullanılmıyor).
- Kilitli kullanıcı, form doğrulama ve yetkisiz erişim gibi **negatif senaryolar** için hazır davranışlar içeriyor.

## Teknoloji yığını

| Bileşen | Sürüm |
|---------|-------|
| Java | 17 |
| Maven | 3.9+ |
| Selenium WebDriver (Selenium Manager ile sürücü yönetimi) | 4.55.0 |
| Cucumber-JVM (`cucumber-java`, `cucumber-junit-platform-engine`, `cucumber-picocontainer`) | 7.34.9 |
| JUnit 5 Platform Suite | 5.14.5 |
| Checkstyle (Kısım 1 ile aynı kurallar) | 10.17.0 |
| Tarayıcı | Google Chrome (headless destekli) |

## Proje yapısı

```
src/test/
├── java/tr/edu/sakarya/bil002/ui/
│   ├── config/TestConfig.java          ← -DbaseUrl, -Dheadless, -Dtimeout parametreleri
│   ├── driver/DriverFactory.java       ← ThreadLocal<WebDriver>, ChromeOptions (headless, CI bayrakları)
│   ├── pages/                          ← Page Object Model
│   │   ├── BasePage.java               ← WebDriverWait + ExpectedConditions sarmalayıcıları
│   │   ├── HeaderComponent.java        ← sepet rozeti, sepet bağlantısı, menü/çıkış
│   │   ├── LoginPage.java
│   │   ├── InventoryPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java           ← bilgi formu, sipariş özeti, onay
│   ├── stepdefs/                       ← Gherkin adım tanımları (çıplak locator YOK)
│   │   ├── TestContext.java            ← senaryo içi paylaşılan durum (PicoContainer DI)
│   │   ├── Hooks.java                  ← @Before tarayıcı aç, @After ekran görüntüsü + kapat
│   │   ├── GirisAdimlari.java
│   │   ├── UrunVeSepetAdimlari.java
│   │   └── OdemeAdimlari.java
│   └── runner/CucumberTestRunner.java  ← @Suite + @SelectClasspathResource("features")
└── resources/
    ├── junit-platform.properties       ← pretty + HTML + JSON + JUnit XML rapor eklentileri
    └── features/
        ├── 01_authentication.feature
        ├── 02_inventory_and_cart.feature
        └── 03_checkout_e2e.feature
```

## Çalıştırma

```bash
# Tüm senaryolar, görünür tarayıcıyla
mvn test

# Headless (CI ile aynı)
mvn test -Pheadless          # veya: mvn test -Dheadless=true

# Yalnızca belirli etiketler
mvn test -Pheadless -Dcucumber.filter.tags="@smoke"
mvn test -Pheadless -Dcucumber.filter.tags="@negatif and not @guvenlik"

# Statik analiz
mvn checkstyle:check
```

İsteğe bağlı parametreler: `-DbaseUrl=...`, `-Dtimeout=15` (saniye), `-Dbrowser.binary=/yol/chrome`.

**Raporlar:** `target/cucumber-reports/cucumber.html` (başarısız adımların ekran görüntüsü gömülü),
`cucumber.json`, `cucumber.xml`. Hata anındaki PNG'ler ayrıca `target/screenshots/` altına yazılır.

## Senaryo tablosu

| Feature | Senaryo | Tür | Koşu sayısı | Doğrulanan |
|---------|---------|-----|:-----------:|------------|
| 01_authentication | Geçerli kullanıcı mağazaya giriş yapar | Pozitif | 1 | Başlık "Products", URL `/inventory.html` |
| 01_authentication | Hatalı veya eksik giriş bilgileri reddedilir (**Outline**) | Negatif | 5 | Kilitli kullanıcı, yanlış şifre, kayıtsız kullanıcı, boş ad, boş şifre → hata metni |
| 01_authentication | Kullanıcı oturumunu kapatır | Pozitif | 1 | Giriş formu görünür, ürün sayfası değil |
| 01_authentication | Oturum açmadan korumalı sayfaya erişim engellenir | Negatif (güvenlik) | 1 | Yönlendirme ve hata mesajı |
| 02_inventory_and_cart | Ürün kataloğu eksiksiz listelenir | Pozitif | 1 | 6 ürün, tüm fiyatlar > 0 |
| 02_inventory_and_cart | Ürünler seçilen ölçüte göre sıralanır (**Outline**) | Pozitif | 4 | İlk ürün + **tüm listenin** sıralı olması (ad/fiyat, artan/azalan) |
| 02_inventory_and_cart | Birden fazla ürün sepete eklenir | Pozitif | 1 | Rozet = 3, sepet içeriği ve adetler |
| 02_inventory_and_cart | Ürün, ürünler sayfasından sepetten çıkarılır | Pozitif | 1 | Düğme durumu Add ↔ Remove, rozet kaybolur |
| 02_inventory_and_cart | Sepet sayfasından son ürün çıkarılınca sepet boşalır | Pozitif | 1 | Sepet listesi boş, rozet yok |
| 03_checkout_e2e | Müşteri siparişi tamamlar ve tutarlar doğrulanır | Pozitif (E2E) | 1 | Özet ürünleri, ara toplam = Σ envanter fiyatları, vergi = %8 (HALF_UP), toplam = ara toplam + vergi, onay mesajı, sepet sıfırlanır |
| 03_checkout_e2e | Eksik teslimat bilgisiyle ödemeye devam edilemez (**Outline**) | Negatif | 3 | Ad / soyad / posta kodu zorunluluğu, adımda kalma |
| 03_checkout_e2e | Ödeme bilgi adımında iptal edilince sepet korunur | Pozitif | 1 | Sepete dönüş, ürünler korunur |
| **Toplam** | **12 senaryo (3 Scenario Outline)** | 9 pozitif / 3 negatif | **21** | |

## Tasarım kararları

- **Page Object Model:** Locator'lar (`By`) yalnızca `pages/` altındaki sınıflarda `private static final`
  olarak tutulur. Adım tanımları yalnızca page metotlarını çağırır; `stepdefs/` içinde `By` veya
  `findElement` yoktur.
- **Kararlı locator'lar:** Uygulamanın test için verdiği `data-test` öznitelikleri kullanılır; CSS sınıf
  adlarına ve XPath konumlarına bağımlılık yoktur. Ürünler ada göre kart içinden bulunur, böylece ürün
  sırası değişse de test kırılmaz.
- **Bekleme stratejisi:** `BasePage` tüm etkileşimleri `WebDriverWait` + `ExpectedConditions` ile yapar
  (`visibilityOfElementLocated`, `elementToBeClickable`, `urlContains`, `invisibilityOfElementLocated`).
  Durum değişimleri (örneğin düğme metninin "Remove" olması ya da sepet rozetinin güncellenmesi) özel
  lambda koşullarıyla beklenir. **Projede `Thread.sleep` yoktur.**
- **İzolasyon:** Her senaryo yeni bir gizli (incognito) tarayıcı oturumunda başlar, `TestContext` her
  senaryoda yeniden oluşturulur. Senaryolar birbirinden bağımsızdır ve herhangi bir sırayla çalışabilir.
- **Çapraz sayfa tutarlılığı:** Ürün sepete eklenirken envanterdeki fiyat `TestContext` içine kaydedilir
  ve ödeme özetindeki ara toplam bu değerle karşılaştırılır.
- **Chrome parola uyarısı:** Chrome, demo şifresini "veri ihlalinde bulunan şifre" olarak işaretleyip
  tıklamaları engelleyen bir pencere açabiliyor. `DriverFactory` parola yöneticisini ve sızıntı
  algılamayı kapatarak bunu önler.

## CI/CD

`.github/workflows/ui-tests.yml`, `main` ve `develop` dallarına yapılan her push'ta şunları yapar:
1. Checkstyle kontrolü.
2. Headless Chrome ile tüm senaryoları çalıştırma.
3. Summary sayfasına sonuç tablosu yazma.
4. Cucumber raporunu artifact olarak yükleme; hata olursa ekran görüntülerini de yükleme.

## Kurallar ve etik

Yalnızca SauceDemo'nun herkese açık demo hesapları kullanılır. Senaryolar siteye yük bindirmez:
21 koşu, her biri tek bir kullanıcı oturumu.
