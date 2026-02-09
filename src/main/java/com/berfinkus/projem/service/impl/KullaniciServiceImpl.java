package com.berfinkus.projem.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.entity.*;
import com.berfinkus.projem.repository.KullaniciRepository;
import com.berfinkus.projem.service.IKullaniciService;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KullaniciServiceImpl implements IKullaniciService {

    private final KullaniciRepository kullaniciRepository;

    @Override
    @Transactional
    public KullaniciResponseDTO kullaniciKaydet(KullaniciRequestDTO dto) {
        if (kullaniciRepository.existsByEposta(dto.getEposta())) {
            throw new RuntimeException("Bu e-posta adresi zaten kullanımda.");
        }
        Kullanici kullanici = new Kullanici();
        kullanici.setAd(dto.getAd());
        kullanici.setEposta(dto.getEposta());
        kullanici.setSifreHash(dto.getSifre());
        kullanici.setKullaniciAdi(dto.getAd().replaceAll("\\s+", "").toLowerCase()); 
        kullanici.setRol(Rol.OGRENCI);
        kullanici.setAktifMi(true);
        return mapToResponse(kullaniciRepository.save(kullanici));
    }

    @Override
    public KullaniciResponseDTO getById(Long id) {
        Kullanici kullanici = kullaniciRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı."));
        return mapToResponse(kullanici);
    }

    @Override
    public List<KullaniciResponseDTO> tumunuGetir() {
        return kullaniciRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public KullaniciResponseDTO profilGuncelle(Long id, KullaniciGuncelleRequestDTO dto) {
        Kullanici kullanici = kullaniciRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı."));
        kullanici.setEgitimBilgileri(dto.getEgitimBilgileri());
        kullanici.setTelefon(dto.getTelefon());
        kullanici.setBiyografi(dto.getBiyografi());
        return mapToResponse(kullaniciRepository.save(kullanici));
    }

    @Override
    @Transactional
    public void kullaniciSil(Long id) {
        if (!kullaniciRepository.existsById(id)) {
            throw new RuntimeException("Silinecek kullanıcı bulunamadı.");
        }
        kullaniciRepository.deleteById(id);
    }

    private KullaniciResponseDTO mapToResponse(Kullanici entity) {
        return new KullaniciResponseDTO(
            entity.getId(),
            entity.getAd(),
            entity.getEposta(),
            entity.getKullaniciAdi(),
            entity.getProfilFotoUrl(),
            entity.getEgitimBilgileri(),
            entity.getRol().name()
        );
    }
}