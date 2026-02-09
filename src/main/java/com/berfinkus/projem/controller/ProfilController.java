package com.berfinkus.projem.controller;

import com.berfinkus.projem.dto.ProfilOzetiResponseDTO;
import com.berfinkus.projem.pattern.ProfilFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profil")
@RequiredArgsConstructor
public class ProfilController {

    private final ProfilFacade profilFacade;

    @GetMapping("/{id}")
    public ResponseEntity<ProfilOzetiResponseDTO> getProfil(@PathVariable Long id) {
        return ResponseEntity.ok(profilFacade.tamProfilGetir(id));
    }
}

