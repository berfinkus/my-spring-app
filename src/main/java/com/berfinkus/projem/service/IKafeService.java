package com.berfinkus.projem.service;

import com.berfinkus.projem.dto.KafeResponseDTO;

import java.util.List;

import com.berfinkus.projem.dto.KafeRequestDTO;


public interface IKafeService {

	 KafeResponseDTO kafeOlustur(KafeRequestDTO dto);
     KafeResponseDTO kafeGetir(Long id);
     List<KafeResponseDTO> tumKafeleriGetir();
     KafeResponseDTO kafeGuncelle(Long id, KafeRequestDTO dto);
     void kafeSil(Long id);
}
