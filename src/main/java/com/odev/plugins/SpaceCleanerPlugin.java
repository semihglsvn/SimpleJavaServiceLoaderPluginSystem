package com.odev.plugins;

import com.odev.api.ITextProcessor;

/**
 * Boşluk Temizleme Eklentisi.
 * Metin içindeki gereksiz, fazladan boşlukları temizler.
 * Örn: "Ali    gel" -> "Ali gel"
 */
public class SpaceCleanerPlugin implements ITextProcessor {

    @Override
    public String getName() {
        return "Fazla Boşlukları Temizle";
    }

    @Override
    public String process(String text) {
        if (text == null) return "";
        
        // 1. trim(): Metnin başındaki ve sonundaki boşlukları siler.
        // 2. replaceAll("\\s+", " "): Regex kullanarak yan yana 1'den fazla olan
        //    tüm boşlukları tek bir boşluğa indirir.
        return text.trim().replaceAll("\\s+", " ");
    }
}