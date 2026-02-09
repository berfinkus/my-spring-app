package com.berfinkus.projem.service.impl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.berfinkus.projem.dto.KafeRequestDTO;
import com.berfinkus.projem.dto.KafeResponseDTO;
import com.berfinkus.projem.entity.Kafe;
import com.berfinkus.projem.entity.Kullanici;
import com.berfinkus.projem.repository.KafeRepository;
import com.berfinkus.projem.repository.KullaniciRepository;
import com.berfinkus.projem.service.IKafeService;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafeServiceImpl implements IKafeService {

    private final KafeRepository kafeRepository;
    private final KullaniciRepository kullaniciRepository;

    @Override
    @Transactional
    public KafeResponseDTO kafeOlustur(KafeRequestDTO dto) {
        Kullanici isletmeci = kullaniciRepository.findById(dto.getIsletmeciId())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı ID: " + dto.getIsletmeciId()));

        Kafe kafe = new Kafe();
        kafe.setAd(dto.getAd());
        kafe.setAdres(dto.getAdres());
        kafe.setFotoUrl(dto.getFotoUrl());
        kafe.setMenuyeErisimAcikMi(dto.isMenuyeErisimAcikMi());
        kafe.setIsletmeci(isletmeci);

        Kafe kaydedilen = kafeRepository.save(kafe);

        return convertToResponseDTO(kaydedilen);
    }

    @Override
    @Transactional(readOnly = true)
    public KafeResponseDTO kafeGetir(Long id) {
        Kafe kafe = kafeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kafe bulunamadı ID: " + id));

        return convertToResponseDTO(kafe);
    }

    private KafeResponseDTO convertToResponseDTO(Kafe kafe) {
        KafeResponseDTO response = new KafeResponseDTO();
        response.setId(kafe.getId());
        response.setAd(kafe.getAd());
        response.setAdres(kafe.getAdres());
        response.setFotoUrl(kafe.getFotoUrl());
        response.setOrtalamaPuan(kafe.getOrtalamaPuan());
        return response;
    }
    
    @Override
    public List<KafeResponseDTO> tumKafeleriGetir() {
        return kafeRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public KafeResponseDTO kafeGuncelle(Long id, KafeRequestDTO dto) {
        Kafe mevcutKafe = kafeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kafe bulunamadı: " + id));
        
        mevcutKafe.setAd(dto.getAd());
        mevcutKafe.setAdres(dto.getAdres());

        Kafe güncellenmişKafe = kafeRepository.save(mevcutKafe);
        return convertToDTO(güncellenmişKafe);
    }

    @Override
    @Transactional
    public void kafeSil(Long id) {
        if (!kafeRepository.existsById(id)) {
            throw new RuntimeException("Silinecek kafe bulunamadı: " + id);
        }
        kafeRepository.deleteById(id);
    }

    private KafeResponseDTO convertToDTO(Kafe kafe) {
        return KafeResponseDTO.builder()
                .id(kafe.getId())
                .ad(kafe.getAd())
                .adres(kafe.getAdres())
                .build();
    }
}