package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder 
@NoArgsConstructor
@AllArgsConstructor
public class MenuResponseDTO {
    private Long id;
    private String ad;
    private Double fiyat;
    private String kategori;
    private String ekOzellikler;
    private Long kafeId;
}