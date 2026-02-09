package com.berfinkus.projem.pattern;

import com.berfinkus.projem.entity.Bildirim;

public interface BildirimKonusu {
	
	void gozlemciEkle(IObserver gozlemci);
    void gozlemciCikar(IObserver gozlemci);
    void gozlemcilereBildir(Bildirim bildirim);
    
}


