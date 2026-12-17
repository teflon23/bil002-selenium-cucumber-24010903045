# language: tr
@giris
Özellik: Kullanıcı girişi ve oturum yönetimi
  Bir SauceDemo müşterisi olarak
  yalnızca geçerli bilgilerimle mağazaya girebilmek ve oturumumu kapatabilmek istiyorum
  ki hesabım yetkisiz erişime karşı korunsun.

  @pozitif @smoke
  Senaryo: Geçerli kullanıcı mağazaya giriş yapar
    Diyelim ki giriş sayfasındayım
    Eğer ki "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yaparsam
    O zaman "Products" başlıklı ürünler sayfasını görmeliyim

  @negatif
  Senaryo taslağı: Hatalı veya eksik giriş bilgileri reddedilir
    Diyelim ki giriş sayfasındayım
    Eğer ki "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparsam
    O zaman giriş hata mesajı "<mesaj>" olmalı
    Ve ürünler sayfasına erişememeliyim

    Örnekler:
      | durum                   | kullanici       | sifre        | mesaj                                                                     |
      | kilitli kullanıcı       | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | yanlış şifre            | standard_user   | yanlis_sifre | Epic sadface: Username and password do not match any user in this service |
      | kayıtsız kullanıcı      | olmayan_kisi    | secret_sauce | Epic sadface: Username and password do not match any user in this service |
      | boş kullanıcı adı       |                 | secret_sauce | Epic sadface: Username is required                                        |
      | boş şifre               | standard_user   |              | Epic sadface: Password is required                                        |

  @pozitif
  Senaryo: Kullanıcı oturumunu kapatır
    Diyelim ki "standard_user" kullanıcısıyla oturum açmış durumdayım
    Eğer ki oturumu kapatırsam
    O zaman giriş sayfasına yönlendirilmeliyim

  @negatif @guvenlik
  Senaryo: Oturum açmadan korumalı sayfaya erişim engellenir
    Eğer ki oturum açmadan ürünler sayfasına doğrudan gitmeye çalışırsam
    O zaman giriş hata mesajı "Epic sadface: You can only access '/inventory.html' when you are logged in." olmalı
    Ve ürünler sayfasına erişememeliyim
