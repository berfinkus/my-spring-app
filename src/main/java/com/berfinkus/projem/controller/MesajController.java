package com.berfinkus.projem.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.service.IMesajlasmaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/mesajlar")
@RequiredArgsConstructor
public class MesajController {

    private final IMesajlasmaService mesajService;

    @PostMapping
    public ResponseEntity<MesajResponseDTO> gonder(@RequestBody MesajRequestDTO dto) {
        return ResponseEntity.ok(mesajService.mesajGonder(dto));
    }

        @GetMapping("/gelen/{kullaniciAdi}")
    public ResponseEntity<List<MesajResponseDTO>> gelenKutusu(@PathVariable String kullaniciAdi) {
        return ResponseEntity.ok(mesajService.mesajlariGetir(kullaniciAdi));
    }

        @PutMapping("/{id}")
    public ResponseEntity<MesajResponseDTO> guncelle(@PathVariable Long id, @RequestBody String yeniIcerik) {
        return ResponseEntity.ok(mesajService.mesajGuncelle(id, yeniIcerik));
    }

        @DeleteMapping("/{id}")
    public ResponseEntity<Void> sil(@PathVariable Long id) {
        mesajService.mesajSil(id);
        return ResponseEntity.noContent().build();
    }
}