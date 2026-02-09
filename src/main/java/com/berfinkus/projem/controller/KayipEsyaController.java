package com.berfinkus.projem.controller;

import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.service.IKayipEsyaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/kayip-esyalar")
@RequiredArgsConstructor
public class KayipEsyaController {

    private final IKayipEsyaService kayipEsyaService;

    @PostMapping
    public ResponseEntity<KayipEsyaResponseDTO> ilanVer(
            @RequestBody KayipEsyaRequestDTO dto,
            @RequestParam(required = false, defaultValue = "ISIM") String strateji) {
        return ResponseEntity.status(HttpStatus.CREATED).body(kayipEsyaService.ilanVer(dto, strateji));
    }


    @GetMapping("/tumu")
    public ResponseEntity<List<KayipEsyaResponseDTO>> listele() {
        return ResponseEntity.ok(kayipEsyaService.tumunuListele());
    }

    @GetMapping("/kullanici/{kullaniciId}")
    public ResponseEntity<List<KayipEsyaResponseDTO>> kullaniciIlanlari(@PathVariable Long kullaniciId) {
        return ResponseEntity.ok(kayipEsyaService.getKullaniciyaGore(kullaniciId));
    }


    @PutMapping("/{id}")
    public ResponseEntity<KayipEsyaResponseDTO> guncelle(@PathVariable Long id, @RequestBody KayipEsyaRequestDTO dto) {
        return ResponseEntity.ok(kayipEsyaService.ilanGuncelle(id, dto));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> sil(@PathVariable Long id) {
        kayipEsyaService.ilanSil(id);
        return ResponseEntity.noContent().build();
    }
}