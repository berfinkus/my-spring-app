package com.berfinkus.projem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.berfinkus.projem.dto.KafeRequestDTO;
import com.berfinkus.projem.dto.KafeResponseDTO;
import com.berfinkus.projem.service.IKafeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/kafeler")
@RequiredArgsConstructor
public class KafeController {

    private final IKafeService kafeService;

    @PostMapping
    public ResponseEntity<KafeResponseDTO> kafeEkle(@RequestBody KafeRequestDTO dto) {
        KafeResponseDTO response = kafeService.kafeOlustur(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<KafeResponseDTO> kafeGetir(@PathVariable Long id) {
        return ResponseEntity.ok(kafeService.kafeGetir(id));
    }
    
    @GetMapping("/tumu")
    public ResponseEntity<List<KafeResponseDTO>> tumKafeleriGetir() {
        return ResponseEntity.ok(kafeService.tumKafeleriGetir());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<KafeResponseDTO> kafeGuncelle(@PathVariable Long id, @RequestBody KafeRequestDTO dto) {
        return ResponseEntity.ok(kafeService.kafeGuncelle(id, dto));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> kafeSil(@PathVariable Long id) {
        kafeService.kafeSil(id);
        return ResponseEntity.noContent().build(); 
    }
}






