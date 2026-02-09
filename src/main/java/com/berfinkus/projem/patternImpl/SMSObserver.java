package com.berfinkus.projem.patternImpl;

import com.berfinkus.projem.pattern.IObserver;

import org.springframework.stereotype.Component;


import com.berfinkus.projem.entity.Bildirim;

@Component
public class SMSObserver implements IObserver{

	@Override
	public void guncelle(Bildirim bildirim) {
		if (bildirim == null || bildirim.getAlici() == null) {
            System.out.println("SMS HATASI: Bildirim alıcısı bulunamadı, mail gönderilemiyor.");
            return;
        }
		System.out.println("SMS GÖNDERİLDİ: " + bildirim.getTur() + 
                " türündeki bildirim iletildi.");
		
	}

}
