package com.berfinkus.projem.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 
import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.entity.*;
import com.berfinkus.projem.repository.*;
import com.berfinkus.projem.service.IMenuService;

import java.util.List;

@Service("menuServiceImpl")
@RequiredArgsConstructor
public class MenuServiceImpl implements IMenuService {

    private final MenuRepository menuRepository;
    private final KafeRepository kafeRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MenuResponseDTO> menuyuGetir(Long kafeId) {
        return menuRepository.findByKafeId(kafeId)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MenuResponseDTO> tumUrunleriListele() {
        return menuRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public MenuResponseDTO menuEkle(MenuRequestDTO dto) {
        Kafe kafe = kafeRepository.findById(dto.getKafeId())
                .orElseThrow(() -> new RuntimeException("Kafe bulunamadı"));

        MenuOgesi oge = new MenuOgesi();
        updateEntityFromDto(oge, dto, kafe);

        return convertToResponseDTO(menuRepository.save(oge));
    }

    @Override
    @Transactional
    public MenuResponseDTO urunGuncelle(Long id, MenuRequestDTO dto) {
        MenuOgesi mevcutOge = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı"));
        
        Kafe kafe = kafeRepository.findById(dto.getKafeId())
                .orElseThrow(() -> new RuntimeException("Kafe bulunamadı"));

        updateEntityFromDto(mevcutOge, dto, kafe);
        
        return convertToResponseDTO(menuRepository.save(mevcutOge));
    }

    @Override
    @Transactional
    public void urunSil(Long id) {
        if (!menuRepository.existsById(id)) {
            throw new RuntimeException("Silinecek ürün bulunamadı");
        }
        menuRepository.deleteById(id);
    }

        private void updateEntityFromDto(MenuOgesi entity, MenuRequestDTO dto, Kafe kafe) {
        entity.setUrunAd(dto.getAd());
        entity.setFiyat(dto.getFiyat());
        entity.setKategori(dto.getKategori());
        entity.setKafe(kafe);
    }

    private MenuResponseDTO convertToResponseDTO(MenuOgesi entity) {
        return MenuResponseDTO.builder()
                .id(entity.getId())
                .ad(entity.getUrunAd())
                .fiyat(entity.getFiyat())
                .kategori(entity.getKategori().name())
                .kafeId(entity.getKafe().getId())
                .build();
    }
}