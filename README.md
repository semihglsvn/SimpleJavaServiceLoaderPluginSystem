Java Plugin Yöneticisi (Uzantı Mekanizmalı Metin İşlemcisi)

Bu proje, Nesne Yönelimli Programlama dersi kapsamında geliştirilmiş; dinamik sınıf yükleme ve modüler mimari prensiplerini esas alan bir Java uygulamasıdır.

Proje, Java'nın Service Provider Interface (SPI) mekanizmasını (java.util.ServiceLoader) kullanarak, ana uygulamayı değiştirmeden sisteme yeni özelliklerin (pluginlerin) eklenebilmesini sağlar.

Özellikler

Bu sistem, metin işleme üzerine kurulu modüler bir yapı sunar. Ana uygulama (App), hangi pluginlerin yüklü olduğunu başlangıçta bilmez; çalışma zamanında (runtime) keşfeder.

Mevcut Eklentiler (Plugins)

Proje içerisinde şu an aktif olan 5 adet eklenti bulunmaktadır:

Upper Case Converter: Girilen metni tamamen büyük harflere çevirir.

Caesar Cipher Encryption: Metni Sezar şifreleme algoritmasıyla (3 harf kaydırarak) şifreler.

SHA-256 Hash: Metnin geri dönüştürülemez kriptografik özetini (hash) çıkarır. (Güvenlik amaçlı)

Text Reverser: Girilen metni tersten yazar.

Extra Space Remover: Metin içindeki gereksiz boşlukları temizler ve düzeltir.

 Mimari ve Tasarım Desenleri

Proje Gevşek Bağlılık (Loose Coupling) prensibine göre tasarlanmıştır.

com.odev.api.ITextProcessor: Tüm eklentilerin uyması gereken ortak sözleşme (Interface).

com.odev.plugins: İş mantığını barındıran somut sınıflar. Ana uygulamadan bağımsızdırlar.

java.util.ServiceLoader: Eklentilerin dinamik olarak bulunmasını ve yüklenmesini sağlayan Java mekanizması.

META-INF/services: Java'nın eklentileri tanıması için gerekli konfigürasyon dosyası.


