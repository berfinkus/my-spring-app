package com.berfinkus.projem.service;

import java.util.List;
import com.berfinkus.projem.dto.MesajRequestDTO;
import com.berfinkus.projem.dto.MesajResponseDTO;

public interface IMesajlasmaService {
	
    MesajResponseDTO mesajGonder(MesajRequestDTO dto);
    List<MesajResponseDTO> mesajlariGetir(String kullaniciAdi);
    MesajResponseDTO mesajGuncelle(Long id, String yeniIcerik);
    void mesajSil(Long id);
    
}