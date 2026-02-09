package com.berfinkus.projem.dto;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
import com.berfinkus.projem.entity.MenuKategori;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuRequestDTO {
    private String ad; 
    private Double fiyat; 
    private MenuKategori kategori;
    private Long kafeId; 
}