package com.berfinkus.projem.controller;

import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.service.IUrunYonetme;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/urunler")
@RequiredArgsConstructor
public class UrunController {

    private final IUrunYonetme urunService;

        @GetMapping("/tumu")
    public ResponseEntity<List<UrunResponseDTO>> urunAra(@RequestParam(required = false) String kriter) {
        return ResponseEntity.ok(urunService.urunAra(kriter));
    }

        @GetMapping("/{id}")
    public ResponseEntity<UrunResponseDTO> urunGetir(@PathVariable Long id) {
        return ResponseEntity.ok(urunService.urunGetir(id));
    }

        @PostMapping
    public ResponseEntity<UrunResponseDTO> ilanEkle(
            @RequestBody UrunRequestDTO dto, 
            @RequestHeader("X-Kullanici-ID") Long saticiId) {
        return new ResponseEntity<>(urunService.urunEkle(dto, saticiId), HttpStatus.CREATED);
    }

        @PutMapping("/{id}")
    public ResponseEntity<UrunResponseDTO> ilanGuncelle(
            @PathVariable Long id,
            @RequestBody UrunRequestDTO dto,
            @RequestHeader("X-Kullanici-ID") Long saticiId) {
        return ResponseEntity.ok(urunService.urunGuncelle(id, dto, saticiId));
    }

        @DeleteMapping("/{id}")
    public ResponseEntity<Void> ilanSil(
            @PathVariable Long id,
            @RequestHeader("X-Kullanici-ID") Long saticiId) {
        urunService.ilanSil(id, saticiId);
        return ResponseEntity.noContent().build();
    }

        @PostMapping("/{id}/satin-al")
    public ResponseEntity<Void> satinAl(
            @PathVariable Long id,
            @RequestHeader("X-Kullanici-ID") Long aliciId) {
        urunService.satinAl(id, aliciId);
        return ResponseEntity.ok().build();
    }
}