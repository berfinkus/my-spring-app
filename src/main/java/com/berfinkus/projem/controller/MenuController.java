package com.berfinkus.projem.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.berfinkus.projem.dto.*;
import com.berfinkus.projem.service.IMenuService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/menuler")
@RequiredArgsConstructor
public class MenuController {

    private final IMenuService menuService;

    @PostMapping
    public ResponseEntity<MenuResponseDTO> menuEkle(@RequestBody MenuRequestDTO dto) {
        return ResponseEntity.status(201).body(menuService.menuEkle(dto));
    }

    @GetMapping("/kafe/{kafeId}")
    public ResponseEntity<List<MenuResponseDTO>> menuGetir(@PathVariable Long kafeId) {
        return ResponseEntity.ok(menuService.menuyuGetir(kafeId));
    }

    @GetMapping("/tumu")
    public ResponseEntity<List<MenuResponseDTO>> tumunuListele() {
        return ResponseEntity.ok(menuService.tumUrunleriListele());
    }

        @PutMapping("/{id}")
    public ResponseEntity<MenuResponseDTO> urunGuncelle(@PathVariable Long id, @RequestBody MenuRequestDTO dto) {
        return ResponseEntity.ok(menuService.urunGuncelle(id, dto));
    }

        @DeleteMapping("/{id}")
    public ResponseEntity<Void> urunSil(@PathVariable Long id) {
        menuService.urunSil(id);
        return ResponseEntity.noContent().build();
    }
}