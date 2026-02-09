package com.berfinkus.projem.service;

import com.berfinkus.projem.dto.KullaniciRequestDTO;
import com.berfinkus.projem.dto.KullaniciResponseDTO;

import java.util.List;

import com.berfinkus.projem.dto.KullaniciGuncelleRequestDTO; 


public interface IKullaniciService {
	
    KullaniciResponseDTO kullaniciKaydet(KullaniciRequestDTO dto);
    KullaniciResponseDTO getById(Long id);
    List<KullaniciResponseDTO> tumunuGetir();
    KullaniciResponseDTO profilGuncelle(Long id, KullaniciGuncelleRequestDTO dto);
    void kullaniciSil(Long id);
    
}