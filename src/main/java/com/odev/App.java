package com.odev;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.ServiceLoader;
import com.odev.api.ITextProcessor;

/**
 * Ana Uygulama (Plugin Manager)
 * * Bu sınıf projenin giriş noktasıdır. ServiceLoader mekanizmasını kullanarak
 * dışarıdan (META-INF/services üzerinden) tanımlanan pluginleri dinamik olarak bulur,
 * yükler ve kullanıcının seçimine sunar.
 */
public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("      JAVA PLUGIN YÖNETİM SİSTEMİ");
        System.out.println("=========================================");
        
        // 1. Kullanıcıdan işlenecek metni al
        System.out.print("İşlenecek metni giriniz: ");
        String inputText = scanner.nextLine();

        // 2. ServiceLoader Mekanizması 
        // ITextProcessor arayüzünü implemente eden ve META-INF'te tanımlı
        // tüm sınıfları dinamik olarak tarar ve yükler.
        ServiceLoader<ITextProcessor> loader = ServiceLoader.load(ITextProcessor.class);
        
        // 3. Bulunan pluginleri bir Listeye aktar
        // (Böylece indeks numarası ile [1, 2, 3] erişebiliriz)
        List<ITextProcessor> pluginList = new ArrayList<>();
        for (ITextProcessor plugin : loader) {
            pluginList.add(plugin);
        }

        // 4. Plugin bulunup bulunmadığını kontrol et
        if (pluginList.isEmpty()) {
            System.out.println("\n[HATA] Hiçbir plugin bulunamadı!");
            System.out.println("Lütfen src/main/resources/META-INF/services klasörünü kontrol edin.");
            return;
        }

        // 5. Mevcut Pluginleri Menü Olarak Listele
        System.out.println("\n--- Yüklü Eklentiler (Plugins) ---");
        for (int i = 0; i < pluginList.size(); i++) {
            // Kullanıcıya 1'den başlayan bir liste göstermek için (i + 1) yapıyoruz.
            System.out.println((i + 1) + ". " + pluginList.get(i).getName());
        }
        
        // 6. Kullanıcıdan Seçim Al ve Çalıştır
        System.out.print("\nBir eklenti seçiniz (1-" + pluginList.size() + "): ");
        
        try {
            int choice = scanner.nextInt();
            
            // Geçerli bir sayı girildi mi kontrol et
            if (choice < 1 || choice > pluginList.size()) {
                System.out.println("Geçersiz seçim! Lütfen programı yeniden başlatın.");
            } else {
                // 7. Seçilen plugini çalıştır
                // Listeler 0'dan başlar, bu yüzden kullanıcının seçiminden 1 çıkarıyoruz.
                ITextProcessor selectedPlugin = pluginList.get(choice - 1);
                
                System.out.println("\nÇalıştırılıyor: " + selectedPlugin.getName() + "...");
                
                // Polimorfizm: Hangi plugin seçildiyse onun 'process' metodu çalışır.
                String result = selectedPlugin.process(inputText);
                
                System.out.println("-----------------------------------------");
                System.out.println("SONUÇ: " + result);
                System.out.println("-----------------------------------------");
            }
            
        } catch (Exception e) {
            System.out.println("Hatalı giriş! Lütfen sadece sayı giriniz.");
        }
        
        scanner.close();
    }
}