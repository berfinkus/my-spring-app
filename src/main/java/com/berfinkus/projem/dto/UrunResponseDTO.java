package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder; 
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder 
@NoArgsConstructor
@AllArgsConstructor
public class UrunResponseDTO {
    private Long id;
    private String urunAd;
    private Double fiyat;
    private String aciklama;
    private String kategori;
    private String fotoUrl;
    private KullaniciResponseDTO saticiBilgisi; 
    private String durum; 
    private String eklenmeTarihi;
}