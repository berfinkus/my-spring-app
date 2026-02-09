package com.berfinkus.projem.pattern;

import com.berfinkus.projem.dto.ProfilOzetiResponseDTO;
import com.berfinkus.projem.dto.KullaniciResponseDTO;
import com.berfinkus.projem.service.IKullaniciService;
import com.berfinkus.projem.service.IKayipEsyaService; 
import com.berfinkus.projem.service.IKafeYorumService; 
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor

public class ProfilFacade {

    private final IKullaniciService kullaniciService;
    private final IKayipEsyaService kayipEsyaService;
    private final IKafeYorumService kafeYorumService;

    public ProfilOzetiResponseDTO tamProfilGetir(Long id) {
    	
        KullaniciResponseDTO kullanici = kullaniciService.getById(id);

        ProfilOzetiResponseDTO profil = new ProfilOzetiResponseDTO();
        
        profil.setAd(kullanici.getAd());
        profil.setKullaniciAdi(kullanici.getKullaniciAdi());
        profil.setEposta(kullanici.getEposta());
        profil.setProfilFotoUrl(kullanici.getProfilFotoUrl());
        profil.setEgitimBilgileri(kullanici.getEgitimBilgileri());
        
        profil.setSonKayipEsyalar(kayipEsyaService.getKullaniciyaGore(id));
        profil.setSonYorumlar(kafeYorumService.getKullaniciyaGore(id));

        return profil;
    }
}

