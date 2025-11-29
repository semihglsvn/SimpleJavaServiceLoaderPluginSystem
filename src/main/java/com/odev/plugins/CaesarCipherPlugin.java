package com.odev.plugins;

import com.odev.api.ITextProcessor;

/**
 * Sezar Şifreleme Eklentisi.
 * Basit bir kriptografi örneğidir. Her harfi alfabede 3 sıra ileri kaydırır.
 * Örn: A -> D, B -> E
 */
public class CaesarCipherPlugin implements ITextProcessor {

    @Override
    public String getName() {
        return "Sezar Şifreleme (3 Harf Kaydırma)";
    }

    @Override
    public String process(String text) {
        if (text == null) return "";
        
        StringBuilder result = new StringBuilder();
        int shift = 3; // Kaydırma miktarı

        for (char character : text.toCharArray()) {
            // Sadece harfleri şifreliyoruz, sayı ve sembollere dokunmuyoruz.
            if (Character.isLetter(character)) {
                // Büyük/Küçük harf başlangıç noktasını belirle (ASCII tablosuna göre)
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                
                // Matematiksel formül: (Karakter + Kaydırma) mod 26
                // Bu sayede Z harfinden sonra tekrar A harfine döner.
                char encrypted = (char) ((character - base + shift) % 26 + base);
                result.append(encrypted);
            } else {
                // Harf değilse olduğu gibi ekle
                result.append(character);
            }
        }
        return result.toString();
    }
}