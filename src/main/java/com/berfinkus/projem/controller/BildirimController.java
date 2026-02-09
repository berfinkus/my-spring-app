package com.berfinkus.projem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.service.IBildirimService;
import java.util.List;

@RestController
@RequestMapping("/api/bildirimler")
@RequiredArgsConstructor

public class BildirimController {

    private final IBildirimService bildirimService;

    @PostMapping
    public ResponseEntity<BildirimResponseDTO> bildirimOlustur(@RequestBody BildirimRequestDTO istek) {
        return ResponseEntity.ok(bildirimService.bildirimOlustur(istek));
    }

    @GetMapping("/okunmamis")
    public ResponseEntity<List<BildirimResponseDTO>> okunmamisBildirimleriGetir(
            @RequestHeader("X-Kullanici-ID") Long kullaniciId) {
        return ResponseEntity.ok(bildirimService.okunmamisBildirimleriGetir(kullaniciId));
    }

    @GetMapping("/tumu")
    public ResponseEntity<List<BildirimResponseDTO>> tumBildirimleriGetir(
            @RequestHeader("X-Kullanici-ID") Long kullaniciId) {
        return ResponseEntity.ok(bildirimService.kullaniciBildirimleri(kullaniciId));
    }

    @PutMapping("/{bildirimId}/okundu")
    public ResponseEntity<Void> bildirimOkunduIsaretle(@PathVariable Long bildirimId) {
        bildirimService.bildirimOkunduIsaretle(bildirimId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{bildirimId}")
    public ResponseEntity<Void> bildirimSil(@PathVariable Long bildirimId) {
        bildirimService.bildirimSil(bildirimId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/tumu")
    public ResponseEntity<Void> tumBildirimleriSil(@RequestHeader("X-Kullanici-ID") Long kullaniciId) {
        bildirimService.tumBildirimleriSil(kullaniciId);
        return ResponseEntity.noContent().build();
    }
}	

