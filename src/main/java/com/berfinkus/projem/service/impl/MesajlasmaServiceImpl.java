package com.berfinkus.projem.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.entity.Mesaj;
import com.berfinkus.projem.entity.Kullanici; 
import com.berfinkus.projem.pattern.IMesajMediator;
import com.berfinkus.projem.patternImpl.GuvenlikFiltresi;
import com.berfinkus.projem.repository.MesajRepository;
import com.berfinkus.projem.repository.KullaniciRepository; 
import com.berfinkus.projem.service.IMesajlasmaService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MesajlasmaServiceImpl implements IMesajlasmaService {

    private final MesajRepository repository;
    private final KullaniciRepository kullaniciRepository; 
    private final IMesajMediator mediator;       
    private final GuvenlikFiltresi filtreZinciri; 

    @Override
    @Transactional
    
    public MesajResponseDTO mesajGonder(MesajRequestDTO dto) {
    	
        if (!filtreZinciri.uygunMu(dto.getIcerik())) {
            throw new RuntimeException("Mesaj içeriği topluluk kurallarına aykırı!");
        }

        String arananAlici = dto.getAliciAdi().toLowerCase().trim();
        
        Kullanici alici = kullaniciRepository.findByKullaniciAdi(arananAlici);
        
        if (alici == null) {
                        throw new RuntimeException("Hata: '" + dto.getAliciAdi() + "' kullanıcı adına sahip bir alıcı bulunamadı!");
        }

        Mesaj mesaj = new Mesaj();
        mesaj.setIcerik(dto.getIcerik());
        mesaj.setGonderenAdi(dto.getGonderenAdi());
        mesaj.setAliciAdi(alici.getKullaniciAdi()); 
        mesaj.setTarih(LocalDateTime.now());
        
        Mesaj kaydedilen = repository.save(mesaj);
        
        mediator.ilet(kaydedilen, alici.getKullaniciAdi());

        return mapToResponseDTO(kaydedilen);
    }
    
    
    @Override
    public List<MesajResponseDTO> mesajlariGetir(String kullaniciAdi) {
        return repository.findByAliciAdiOrderByTarihDesc(kullaniciAdi)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MesajResponseDTO mesajGuncelle(Long id, String yeniIcerik) {
        if (!filtreZinciri.uygunMu(yeniIcerik)) {
            throw new RuntimeException("Yeni içerik kurallara aykırı!");
        }
        
        Mesaj mesaj = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesaj bulunamadı."));
        
        mesaj.setIcerik(yeniIcerik);
                
        return mapToResponseDTO(repository.save(mesaj));
    }

    @Override
    @Transactional
    public void mesajSil(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Mesaj zaten mevcut değil.");
        }
        repository.deleteById(id);
    }

    private MesajResponseDTO mapToResponseDTO(Mesaj mesaj) {
        MesajResponseDTO response = new MesajResponseDTO();
        response.setId(mesaj.getId());
        response.setIcerik(mesaj.getIcerik());
        response.setGonderenAdi(mesaj.getGonderenAdi());
        response.setGonderimZamani(mesaj.getTarih().toString());
        return response;
    }
}