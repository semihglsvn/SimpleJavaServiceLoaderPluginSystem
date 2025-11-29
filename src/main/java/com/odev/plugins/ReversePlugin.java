package com.odev.plugins;

import com.odev.api.ITextProcessor;

/**
 * Metin Ters Çevirme Eklentisi.
 * Girilen metni sondan başa doğru yazar.
 */
public class ReversePlugin implements ITextProcessor {

    @Override
    public String getName() {
        return "Metni Ters Çevir";
    }

    @Override
    public String process(String text) {
        if (text == null) return "";
        // StringBuilder sınıfının hazır 'reverse' metodu en performanslı yöntemdir.
        return new StringBuilder(text).reverse().toString();
    }
}