package com.berfinkus.projem.service.impl;

import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.entity.*;
import com.berfinkus.projem.repository.*;
import com.berfinkus.projem.service.IKafeYorumService;
import com.berfinkus.projem.pattern.YorumAkisiTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KafeYorumServiceImpl extends YorumAkisiTemplate implements IKafeYorumService {

    private final KafeRepository kafeRepository;       
    private final KullaniciRepository kullaniciRepository;
    private final KafeYorumRepository repository;

    @Override
    public KafeYorumResponseDTO yeniYorumEkle(KafeYorumRequestDTO dto) {
        return yorumSureciniYonet(dto); 
    }

    @Override
    protected void kullaniciDogrula() {
         System.out.println("Kullanıcı doğrulandı.");
    }

    @Override
    protected void icerikDenetle(String metin) {
        if (metin == null || metin.trim().length() < 5) {
            throw new RuntimeException("Yorum içeriği en az 5 karakter olmalıdır!");
        }
    }

    @Override
    @Transactional
    protected KafeYorumResponseDTO yorumuKaydet(KafeYorumRequestDTO dto) {
    	
        Kafe kafe = kafeRepository.findById(dto.getKafeId())
                .orElseThrow(() -> new RuntimeException("Kafe bulunamadı!"));

        Kullanici kullanici = kullaniciRepository.findById(dto.getKullaniciId()) 
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        KafeYorum yorum = new KafeYorum();
        
        yorum.setYorumMetni(dto.getYorumMetni());
        yorum.setPuan(dto.getPuan());
        yorum.setKafe(kafe);
        yorum.setYorumcu(kullanici);

        return convertToDTO(repository.save(yorum));
    }

    @Override
    protected void kafePuaniniGuncelle(Long kafeId) {
        System.out.println(kafeId + " ID'li kafenin puanı yeniden hesaplanıyor...");
    }

    @Override
    public List<KafeYorumResponseDTO> getKullaniciyaGore(Long kullaniciId) {
        return repository.findByYorumcu_Id(kullaniciId).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<KafeYorumResponseDTO> getKafeyeGore(Long kafeId) {
        return repository.findByKafe_Id(kafeId).stream().map(this::convertToDTO).toList();
    }

    @Override
    @Transactional
    public KafeYorumResponseDTO yorumGuncelle(Long id, KafeYorumRequestDTO dto) {
        KafeYorum mevcutYorum = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Yorum bulunamadı!"));
        
        mevcutYorum.setYorumMetni(dto.getYorumMetni());
        mevcutYorum.setPuan(dto.getPuan());
        
        return convertToDTO(repository.save(mevcutYorum));
    }

    @Override
    public void yorumSil(Long id) {
        repository.deleteById(id);
    }

    private KafeYorumResponseDTO convertToDTO(KafeYorum entity) {
    	
        KafeYorumResponseDTO res = new KafeYorumResponseDTO();
        
        res.setId(entity.getId());
        res.setYorumMetni(entity.getYorumMetni());
        res.setPuan(entity.getPuan());
        return res;
        
    }
}