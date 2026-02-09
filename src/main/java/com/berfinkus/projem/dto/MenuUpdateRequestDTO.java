package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.berfinkus.projem.entity.MenuKategori;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuUpdateRequestDTO {
    private Long id; 
    private String ad;
    private Double fiyat; 
    private MenuKategori kategori;
   
}