package com.berfinkus.projem.service;

import com.berfinkus.projem.dto.UrunRequestDTO;
import com.berfinkus.projem.dto.UrunResponseDTO;
import java.util.List;

public interface IUrunYonetme {
	
    UrunResponseDTO urunEkle(UrunRequestDTO dto, Long saticiId);
    UrunResponseDTO urunGuncelle(Long urunId, UrunRequestDTO dto, Long saticiId);
    List<UrunResponseDTO> urunAra(String aramaKriteri);
    UrunResponseDTO urunGetir(Long urunId); 
    void ilanSil(Long urunId, Long saticiId); 
    void satinAl(Long urunId, Long aliciId);
    void iptalEt(); 
    
}