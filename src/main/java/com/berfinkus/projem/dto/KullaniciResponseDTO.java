package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KullaniciResponseDTO {
 private Long id; 
 private String ad;
 private String eposta;
 private String kullaniciAdi;
 private String profilFotoUrl;
 private String egitimBilgileri;
 private String rol;
}
 
 