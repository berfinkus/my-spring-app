package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KafeYorumRequestDTO {
    private Long kafeId;
    private Long kullaniciId;
    private String yorumMetni;
    private Integer puan; 
}

