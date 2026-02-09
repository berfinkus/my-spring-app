package com.berfinkus.projem.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KafeRequestDTO {
    private String ad;
    private String adres;
    private String fotoUrl;
    private boolean menuyeErisimAcikMi;
    private Long isletmeciId; 
}


