package com.odev.plugins;

import com.odev.api.ITextProcessor;

/**
 * Büyük Harf Çevirici Eklentisi.
 * Girilen metindeki tüm karakterleri büyük harfe dönüştürür.
 */
public class UpperCasePlugin implements ITextProcessor {

    @Override
    public String getName() {
        return "Büyük Harf Çevirici";
    }

    @Override
    public String process(String text) {
        // Null kontrolü: Eğer metin boşsa hata vermemesi için boş string döneriz.
        if (text == null) return "";
        
        // Java'nın yerleşik metodu ile dönüşüm yapılır.
        return text.toUpperCase();
    }
}