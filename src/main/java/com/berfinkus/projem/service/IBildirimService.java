package com.berfinkus.projem.service;

import java.util.List;

import com.berfinkus.projem.dto.BildirimRequestDTO;
import com.berfinkus.projem.dto.BildirimResponseDTO;

public interface IBildirimService {
	
    BildirimResponseDTO bildirimOlustur(BildirimRequestDTO istek);
    
    List<BildirimResponseDTO> kullaniciBildirimleri(Long kullaniciId);
    
    List<BildirimResponseDTO> okunmamisBildirimleriGetir(Long kullaniciId);
    
    void bildirimOkunduIsaretle(Long bildirimId);
    
    void bildirimSil(Long bildirimId);
    
    void tumBildirimleriSil(Long kullaniciId);
    
}
	
