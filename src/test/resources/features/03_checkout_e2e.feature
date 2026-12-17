# language: tr
@odeme
Özellik: Uçtan uca satın alma (checkout)
  Bir müşteri olarak
  sepetimdeki ürünleri doğru tutarlarla satın alabilmek istiyorum
  ki ödediğim tutarın ürün fiyatları ve vergiyle tutarlı olduğundan emin olayım.

  Geçmiş:
    Diyelim ki "standard_user" kullanıcısıyla oturum açmış durumdayım
    Ve sepetimde şu ürünler var:
      | Sauce Labs Backpack      |
      | Sauce Labs Fleece Jacket |

  @pozitif @smoke @e2e
  Senaryo: Müşteri siparişi başarıyla tamamlar ve tutarlar doğrulanır
    Eğer ki ödeme işlemine geçersem
    Ve teslimat bilgilerini "Ayşe", "Yılmaz", "54050" olarak girersem
    O zaman sipariş özetinde sepetteki ürünler bulunmalı
    Ve ara toplam ürün fiyatlarının toplamına eşit olmalı
    Ve vergi ara toplamın yüzde 8 oranında hesaplanmalı
    Ve genel toplam ara toplam ile verginin toplamına eşit olmalı
    Eğer ki siparişi tamamlarsam
    O zaman "Thank you for your order!" onay mesajını görmeliyim
    Ve ana sayfaya döndüğümde sepet boşalmış olmalı

  @negatif
  Senaryo taslağı: Eksik teslimat bilgisiyle ödemeye devam edilemez
    Eğer ki ödeme işlemine geçersem
    Ve teslimat bilgilerini "<ad>", "<soyad>", "<posta_kodu>" olarak girersem
    O zaman ödeme formu "<mesaj>" hata mesajını göstermeli
    Ve bilgi adımında kalmalıyım

    Örnekler:
      | eksik alan | ad   | soyad  | posta_kodu | mesaj                          |
      | ad         |      | Yılmaz | 54050      | Error: First Name is required  |
      | soyad      | Ayşe |        | 54050      | Error: Last Name is required   |
      | posta kodu | Ayşe | Yılmaz |            | Error: Postal Code is required |

  @pozitif
  Senaryo: Ödeme bilgi adımında iptal edilince sepet korunur
    Eğer ki ödeme işlemine geçersem
    Ve bilgi adımında iptal edersem
    O zaman sepet sayfasına geri dönmeliyim ve sepetteki ürünler korunmalı
