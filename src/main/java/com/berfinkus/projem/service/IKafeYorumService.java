package com.berfinkus.projem.service;

import com.berfinkus.projem.dto.KafeYorumRequestDTO;
import com.berfinkus.projem.dto.KafeYorumResponseDTO;
import java.util.List;

public interface IKafeYorumService {
	
    KafeYorumResponseDTO yeniYorumEkle(KafeYorumRequestDTO dto);
    
    List<KafeYorumResponseDTO> getKullaniciyaGore(Long kullaniciId);
    
    List<KafeYorumResponseDTO> getKafeyeGore(Long kafeId);
    
    KafeYorumResponseDTO yorumGuncelle(Long id, KafeYorumRequestDTO dto);
    
    void yorumSil(Long id);
    
}