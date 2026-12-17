# language: tr
@urun @sepet
Özellik: Ürün listeleme, sıralama ve sepet yönetimi
  Bir alışveriş yapan müşteri olarak
  ürünleri istediğim düzende görmek ve sepetimi yönetebilmek istiyorum
  ki satın alacağım ürünleri kolayca seçebileyim.

  Geçmiş:
    Diyelim ki "standard_user" kullanıcısıyla oturum açmış durumdayım

  @pozitif @smoke
  Senaryo: Ürün kataloğu eksiksiz listelenir
    O zaman envanterde 6 ürün listelenmeli
    Ve tüm ürünlerin fiyatı sıfırdan büyük olmalı

  @pozitif
  Senaryo taslağı: Ürünler seçilen ölçüte göre sıralanır
    Eğer ki ürünleri "<secenek>" seçeneğine göre sıralarsam
    O zaman ilk ürün "<ilk_urun>" olmalı
    Ve ürünler "<kural>" sırasında listelenmeli

    Örnekler:
      | secenek             | ilk_urun                          | kural              |
      | Name (A to Z)       | Sauce Labs Backpack               | ada göre artan     |
      | Name (Z to A)       | Test.allTheThings() T-Shirt (Red) | ada göre azalan    |
      | Price (low to high) | Sauce Labs Onesie                 | fiyata göre artan  |
      | Price (high to low) | Sauce Labs Fleece Jacket          | fiyata göre azalan |

  @pozitif
  Senaryo: Birden fazla ürün sepete eklenir
    Eğer ki sepete şu ürünleri eklersem:
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    O zaman sepet simgesi 3 ürün göstermeli
    Ve sepette şu ürünler bulunmalı:
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |

  @pozitif
  Senaryo: Ürün, ürünler sayfasından sepetten çıkarılır
    Eğer ki "Sauce Labs Onesie" ürününü sepete eklersem
    Ve "Sauce Labs Onesie" ürününün düğmesi "Remove" olmalı
    Eğer ki "Sauce Labs Onesie" ürününü ürünler sayfasında sepetten çıkarırsam
    O zaman sepet simgesi 0 ürün göstermeli
    Ve "Sauce Labs Onesie" ürününün düğmesi "Add to cart" olmalı

  @pozitif
  Senaryo: Sepet sayfasından son ürün çıkarılınca sepet boşalır
    Eğer ki "Sauce Labs Fleece Jacket" ürününü sepete eklersem
    Ve sepete gidersem
    Ve sepet sayfasında "Sauce Labs Fleece Jacket" ürününü çıkarırsam
    O zaman sepet boş olmalı
