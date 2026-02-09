package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KafeYorumResponseDTO {
 private Long id;
 private String yorumMetni;
 private Integer puan;
 private KullaniciResponseDTO yorumYapan; 
 private String yorumTarihi;
}


