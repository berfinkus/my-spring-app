package com.berfinkus.projem.service.impl;

import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.entity.*;
import com.berfinkus.projem.repository.*;
import com.berfinkus.projem.pattern.ICommand;
import com.berfinkus.projem.service.IUrunYonetme;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UrunServiceImpl implements IUrunYonetme {

    private final UrunRepository urunRepository;
    private final KullaniciRepository kullaniciRepository;
    private final ICommand commandService;

    @Override
    @Transactional
    public UrunResponseDTO urunEkle(UrunRequestDTO dto, Long saticiId) {
        Kullanici satici = kullaniciRepository.findById(saticiId)
                .orElseThrow(() -> new RuntimeException("Satıcı bulunamadı."));

        Urun urun = new Urun();
        urun.setAd(dto.getUrunAd());
        urun.setFiyat(dto.getFiyat());
        urun.setAciklama(dto.getAciklama());
        urun.setKategori(dto.getKategori());
        urun.setFotografUrl(dto.getFotoUrl());
        urun.setSatici(satici);
        urun.setDurum(UrunDurum.SATISTA);

        return nesneyeDonustur(urunRepository.save(urun));
    }
    
    
    @Override
    @Transactional
    public UrunResponseDTO urunGuncelle(Long urunId, UrunRequestDTO dto, Long saticiId) {
        Urun urun = urunRepository.findById(urunId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı."));

        if (!urun.getSatici().getId().equals(saticiId)) {
            throw new SecurityException("Sadece kendi ilanınızı güncelleyebilirsiniz!");
        }

        urun.setAd(dto.getUrunAd());
        urun.setFiyat(dto.getFiyat());
        urun.setAciklama(dto.getAciklama());
        urun.setKategori(dto.getKategori());
        urun.setFotografUrl(dto.getFotoUrl());

        return nesneyeDonustur(urunRepository.save(urun));
    }

    @Override
    @Transactional
    public void ilanSil(Long urunId, Long saticiId) {
        Urun urun = urunRepository.findById(urunId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı."));

        if (!urun.getSatici().getId().equals(saticiId)) {
            throw new SecurityException("Sadece kendi ilanınızı silebilirsiniz!");
        }
        urunRepository.delete(urun);
    }

    @Override
    public UrunResponseDTO urunGetir(Long urunId) {
        Urun urun = urunRepository.findById(urunId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı."));
        return nesneyeDonustur(urun);
    }

    @Override
    public List<UrunResponseDTO> urunAra(String aramaKriteri) {
        List<Urun> urunler = (aramaKriteri == null || aramaKriteri.isEmpty()) 
                ? urunRepository.findAll() 
                : urunRepository.findByAdContainingIgnoreCase(aramaKriteri);
        
        return urunler.stream().map(this::nesneyeDonustur).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void satinAl(Long urunId, Long aliciId) {
    	
        commandService.calistir(urunId, aliciId);
        
    }
    
    @Override
    @Transactional
    public void iptalEt() {
    	
        commandService.geriAl();
        
    }
    private UrunResponseDTO nesneyeDonustur(Urun urun) {
                return UrunResponseDTO.builder()
                .id(urun.getId())
                .urunAd(urun.getAd())
                .fiyat(urun.getFiyat())
                .durum(urun.getDurum().name())
                .saticiBilgisi(new KullaniciResponseDTO(urun.getSatici().getId(), urun.getSatici().getAd(), null, null, null, null, null))
                .build();
    }
}