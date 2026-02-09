package com.berfinkus.projem.pattern;

import com.berfinkus.projem.dto.KafeYorumRequestDTO;
import com.berfinkus.projem.dto.KafeYorumResponseDTO;

public abstract class YorumAkisiTemplate {
    
	public final KafeYorumResponseDTO yorumSureciniYonet(KafeYorumRequestDTO dto) {
       
		kullaniciDogrula();
        icerikDenetle(dto.getYorumMetni());
        KafeYorumResponseDTO response = yorumuKaydet(dto);
        kafePuaniniGuncelle(dto.getKafeId());
        return response;
        
    }

    protected abstract void kullaniciDogrula();
    protected abstract void icerikDenetle(String metin);
    protected abstract KafeYorumResponseDTO yorumuKaydet(KafeYorumRequestDTO dto);
    protected abstract void kafePuaniniGuncelle(Long kafeId);
    
}