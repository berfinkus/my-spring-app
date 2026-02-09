package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class KayipEsyaRequestDTO {
    private String esyaAd;
    private String tarih; 
    private String detay; 
    private Long kullaniciId;
}


