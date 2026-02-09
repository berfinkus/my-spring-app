package com.berfinkus.projem.service;

import java.util.List;

import com.berfinkus.projem.dto.MenuResponseDTO;
import com.berfinkus.projem.dto.MenuRequestDTO;



public interface IMenuService {
    MenuResponseDTO menuEkle(MenuRequestDTO dto);
    List<MenuResponseDTO> menuyuGetir(Long kafeId);
    List<MenuResponseDTO> tumUrunleriListele(); 
    MenuResponseDTO urunGuncelle(Long id, MenuRequestDTO dto); 
    void urunSil(Long id); 
}