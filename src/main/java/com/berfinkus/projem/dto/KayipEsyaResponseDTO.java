package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KayipEsyaResponseDTO {
    private Long id;
    private String esyaAd;
    private String detay;
    private Long bildirenKullaniciId; 
    private String bildirimTipi; 
    private String durum;
}