package com.odev.plugins;

import com.odev.api.ITextProcessor;
import java.security.MessageDigest;

/**
 * SHA-256 Güvenlik Eklentisi.
 * Metni, geri döndürülemez bir özet (hash) değerine çevirir.
 * Genellikle şifre saklama ve veri bütünlüğü doğrulama işlemlerinde kullanılır.
 */
public class Sha256Plugin implements ITextProcessor {

    @Override
    public String getName() {
        return "SHA-256 Hash (Güvenlik Özeti)";
    }

    @Override
    public String process(String text) {
        if (text == null) return "";
        
        try {
            // 1. Java Security kütüphanesinden SHA-256 algoritmasını çağırıyoruz.
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            
            // 2. Metni byte dizisine çevirip hash işlemini uyguluyoruz.
            byte[] encodedhash = digest.digest(text.getBytes("UTF-8"));
            
            // 3. Oluşan byte dizisini okunabilir Hexadecimal (16'lık taban) string'e çeviriyoruz.
            StringBuilder hexString = new StringBuilder();
            for (byte b : encodedhash) {
                // Byte'ı 16'lık tabana çevir (0xff maskelemesi ile)
                String hex = Integer.toHexString(0xff & b);
                // Tek basamaklı ise başına 0 ekle (görünüm düzgün olsun diye)
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
            
        } catch (Exception e) {
            return "Hata oluştu: " + e.getMessage();
        }
    }
}