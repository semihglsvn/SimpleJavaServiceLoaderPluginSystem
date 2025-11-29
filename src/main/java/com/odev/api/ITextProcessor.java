package com.odev.api;

/**
 * Tüm pluginlerin uygulaması gereken ortak arayüz.
 * Bu arayüz sayesinde ana uygulama (App) pluginlerin detayını bilmek zorunda kalmaz.
 */

public interface ITextProcessor {
	
	String getName();
	
	String process(String text);

}
