package com.berfinkus.projem.patternImpl;

import org.springframework.stereotype.Component;

import com.berfinkus.projem.pattern.MesajFiltre;

@Component
public class GuvenlikFiltresi extends MesajFiltre{
	
	@Override
    public boolean uygunMu(String icerik) {
		
        if (icerik.contains("kötü_söz") || icerik.contains("spam_link")) return false;
        
        return (sonraki == null) || sonraki.uygunMu(icerik);
    }
	
}
