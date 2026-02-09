package com.berfinkus.projem.service;

import com.berfinkus.projem.dto.KayipEsyaRequestDTO;
import com.berfinkus.projem.dto.KayipEsyaResponseDTO;
import java.util.List;

public interface IKayipEsyaService {
    KayipEsyaResponseDTO ilanVer(KayipEsyaRequestDTO dto, String stratejiTipi);
    List<KayipEsyaResponseDTO> tumunuListele();
    List<KayipEsyaResponseDTO> getKullaniciyaGore(Long kullaniciId);
    KayipEsyaResponseDTO ilanGuncelle(Long id, KayipEsyaRequestDTO dto); 
    void ilanSil(Long id);

}

