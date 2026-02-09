package com.berfinkus.projem.service.impl;

import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.entity.*;
import com.berfinkus.projem.repository.*;
import com.berfinkus.projem.service.IKayipEsyaService;
import com.berfinkus.projem.pattern.IEsyaEslesmeStratejisi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class KayipEsyaServiceImpl implements IKayipEsyaService {

    private final KayipEsyaRepository kayipEsyaRepository;
    private final KullaniciRepository kullaniciRepository;
    private final Map<String, IEsyaEslesmeStratejisi> eslesmeStratejileri;

    @Override
    @Transactional
    public KayipEsyaResponseDTO ilanVer(KayipEsyaRequestDTO dto, String stratejiTipi) {
    	
        Kullanici bildiren = kullaniciRepository.findById(dto.getKullaniciId())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        KayipEsya yeniEsya = convertToEntity(dto, bildiren);
        
        String tip = (stratejiTipi != null) ? stratejiTipi.toUpperCase() : "ISIM";
        
        IEsyaEslesmeStratejisi strateji = eslesmeStratejileri.getOrDefault(tip, eslesmeStratejileri.get("ISIM"));
        
        List<KayipEsya> adaylar = kayipEsyaRepository.findByTeslimEdildiMiFalse();
       
        if (strateji != null) {
            List<KayipEsya> eslesenler = strateji.eslesmeBul(yeniEsya, adaylar);
            yeniEsya.setEslesmeVarMi(!eslesenler.isEmpty());
        }

        return convertToResponseDTO(kayipEsyaRepository.save(yeniEsya));
    }

    @Override
    @Transactional
    public KayipEsyaResponseDTO ilanGuncelle(Long id, KayipEsyaRequestDTO dto) {
    	
        KayipEsya mevcut = kayipEsyaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("İlan bulunamadı"));
        
        mevcut.setAd(dto.getEsyaAd());
        mevcut.setAciklama(dto.getDetay());
        
        return convertToResponseDTO(kayipEsyaRepository.save(mevcut));
    }

    @Override
    @Transactional
    public void ilanSil(Long id) {
        if (!kayipEsyaRepository.existsById(id)) {
            throw new RuntimeException("Silinecek ilan bulunamadı");
        }
        kayipEsyaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<KayipEsyaResponseDTO> tumunuListele() {
        return kayipEsyaRepository.findAll().stream().map(this::convertToResponseDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<KayipEsyaResponseDTO> getKullaniciyaGore(Long kullaniciId) {
        return kayipEsyaRepository.findByBildirimKullanici_Id(kullaniciId).stream().map(this::convertToResponseDTO).toList();
    }

    private KayipEsya convertToEntity(KayipEsyaRequestDTO dto, Kullanici bildiren) {
       
    	KayipEsya entity = new KayipEsya();
        
        entity.setAd(dto.getEsyaAd());
        entity.setAciklama(dto.getDetay());
        entity.setDurum(EsyaDurum.KAYIP);
        entity.setBildirimKullanici(bildiren);
        entity.setTeslimEdildiMi(false);
        return entity;
        
    }

    private KayipEsyaResponseDTO convertToResponseDTO(KayipEsya entity) {
    	
        KayipEsyaResponseDTO dto = new KayipEsyaResponseDTO();
        
        dto.setId(entity.getId());
        dto.setEsyaAd(entity.getAd());
        dto.setDetay(entity.getAciklama());
        dto.setDurum(entity.getDurum().name());
        dto.setBildirenKullaniciId(entity.getBildirimKullanici().getId());
        
        dto.setBildirimTipi(entity.isEslesmeVarMi() ? "ESLESME_BULUNDU" : "YENI_ILAN");
        return dto;
        
    }
}