package com.berfinkus.projem.controller;

import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.service.IKullaniciService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/kullanicilar")
@RequiredArgsConstructor
public class KullaniciController {

    private final IKullaniciService kullaniciService;

        @PostMapping 
    public ResponseEntity<KullaniciResponseDTO> kullaniciOlustur(@RequestBody KullaniciRequestDTO dto) {
        return ResponseEntity.ok(kullaniciService.kullaniciKaydet(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<KullaniciResponseDTO> kullaniciGetir(@PathVariable Long id) {
        return ResponseEntity.ok(kullaniciService.getById(id));
    }

    @GetMapping("/tumu")
    public ResponseEntity<List<KullaniciResponseDTO>> tumKullanicilar() {
        return ResponseEntity.ok(kullaniciService.tumunuGetir());
    }
    
    @PutMapping("/{id}") 
    public ResponseEntity<KullaniciResponseDTO> profilGuncelle(
            @PathVariable Long id, 
            @RequestBody KullaniciGuncelleRequestDTO dto) {
        return ResponseEntity.ok(kullaniciService.profilGuncelle(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> kullaniciSil(@PathVariable Long id) {
        kullaniciService.kullaniciSil(id);
        return ResponseEntity.noContent().build();
    }
}