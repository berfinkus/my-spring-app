package com.berfinkus.projem.controller;

import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.service.IKafeYorumService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/yorumlar")
@RequiredArgsConstructor
public class KafeYorumController {

    private final IKafeYorumService service;

    @PostMapping
    public ResponseEntity<KafeYorumResponseDTO> yorumYap(@RequestBody KafeYorumRequestDTO dto) {
        return ResponseEntity.ok(service.yeniYorumEkle(dto));
    }

    @GetMapping("/kafe/{kafeId}")
    public ResponseEntity<List<KafeYorumResponseDTO>> kafeYorumlari(@PathVariable Long kafeId) {
        return ResponseEntity.ok(service.getKafeyeGore(kafeId));
    }

    @GetMapping("/kullanici/{kullaniciId}")
    public ResponseEntity<List<KafeYorumResponseDTO>> kullaniciYorumlari(@PathVariable Long kullaniciId) {
        return ResponseEntity.ok(service.getKullaniciyaGore(kullaniciId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<KafeYorumResponseDTO> guncelle(@PathVariable Long id, @RequestBody KafeYorumRequestDTO dto) {
        return ResponseEntity.ok(service.yorumGuncelle(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> sil(@PathVariable Long id) {
        service.yorumSil(id);
        return ResponseEntity.noContent().build();
    }
}

