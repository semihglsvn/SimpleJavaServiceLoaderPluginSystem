Java Plugin Yöneticisi (Uzantı Mekanizmalı Metin İşlemcisi)

Bu proje, Nesne Yönelimli Programlama dersi kapsamında geliştirilmiş; dinamik sınıf yükleme ve modüler mimari prensiplerini esas alan bir Java uygulamasıdır.

Proje, Java'nın Service Provider Interface (SPI) mekanizmasını (java.util.ServiceLoader) kullanarak, ana uygulamayı değiştirmeden sisteme yeni özelliklerin (pluginlerin) eklenebilmesini sağlar.

🚀 Özellikler

Bu sistem, metin işleme üzerine kurulu modüler bir yapı sunar. Ana uygulama (App), hangi pluginlerin yüklü olduğunu başlangıçta bilmez; çalışma zamanında (runtime) keşfeder.

Mevcut Eklentiler (Plugins)

Proje içerisinde şu an aktif olan 5 adet eklenti bulunmaktadır:

Upper Case Converter: Girilen metni tamamen büyük harflere çevirir.

Caesar Cipher Encryption: Metni Sezar şifreleme algoritmasıyla (3 harf kaydırarak) şifreler.

SHA-256 Hash: Metnin geri dönüştürülemez kriptografik özetini (hash) çıkarır. (Güvenlik amaçlı)

Text Reverser: Girilen metni tersten yazar.

Extra Space Remover: Metin içindeki gereksiz boşlukları temizler ve düzeltir.

🛠️ Mimari ve Tasarım Desenleri

Proje Gevşek Bağlılık (Loose Coupling) prensibine göre tasarlanmıştır.

com.odev.api.ITextProcessor: Tüm eklentilerin uyması gereken ortak sözleşme (Interface).

com.odev.plugins: İş mantığını barındıran somut sınıflar. Ana uygulamadan bağımsızdırlar.

java.util.ServiceLoader: Eklentilerin dinamik olarak bulunmasını ve yüklenmesini sağlayan Java mekanizması.

META-INF/services: Java'nın eklentileri tanıması için gerekli konfigürasyon dosyası.

📂 Proje Yapısı

src/main/java
├── com.odev
│   ├── App.java                  # Ana Yönetici (Main Class)
│   ├── api
│   │   └── ITextProcessor.java   # Arayüz (Interface)
│   └── plugins                   # Eklenti Sınıfları
│       ├── UpperCasePlugin.java
│       ├── CaesarCipherPlugin.java
│       ├── Sha256Plugin.java
│       ├── ReversePlugin.java
│       └── SpaceCleanerPlugin.java
│
src/main/resources
└── META-INF
    └── services
        └── com.odev.api.ITextProcessor  # Plugin Tanımlama Dosyası


💻 Nasıl Çalıştırılır?

Bu bir Maven projesidir. Favori IDE'nizde (Eclipse, IntelliJ IDEA) veya terminal üzerinden çalıştırabilirsiniz.

Projeyi klonlayın veya indirin.

IDE'nizde File -> Open Project diyerek klasörü seçin.

src/main/java/com/odev/App.java dosyasına sağ tıklayıp Run diyerek başlatın.

Konsol ekranında işlem yapmak istediğiniz metni girin.

Açılan menüden uygulamak istediğiniz eklentiyi seçin.

🔍 Örnek Kullanım

=========================================
      JAVA PLUGIN MANAGER SYSTEM
=========================================
Enter the text you want to process: Merhaba Dunya

--- Available Plugins ---
1. Upper Case Converter
2. Caesar Cipher Encryption
3. SHA-256 Security Hash
4. Text Reverser
5. Extra Space Remover

Choose a plugin (1-5): 2

Running: Caesar Cipher Encryption (Shift+3)...
-----------------------------------------
RESULT: Phrkded Gxqbd
-----------------------------------------
