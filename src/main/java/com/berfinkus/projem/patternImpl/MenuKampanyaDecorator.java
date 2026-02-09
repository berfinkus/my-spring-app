package com.berfinkus.projem.patternImpl;

import java.util.List;

import com.berfinkus.projem.dto.MenuRequestDTO;
import com.berfinkus.projem.dto.MenuResponseDTO;
import com.berfinkus.projem.pattern.MenuDecorator;
import com.berfinkus.projem.service.IMenuService;


public class MenuKampanyaDecorator extends MenuDecorator {

    public MenuKampanyaDecorator(IMenuService service) {
        super(service);
    }

    @Override
    public List<MenuResponseDTO> menuyuGetir(Long kafeId) {
        List<MenuResponseDTO> urunler = service.menuyuGetir(kafeId);

        return urunler.stream()
                .map(m -> {
                    m.setFiyat(m.getFiyat() * 0.9); 
                    return m;
                })
                .toList();
    }

    @Override
    public MenuResponseDTO menuEkle(MenuRequestDTO dto) {
        return service.menuEkle(dto);
    }

    @Override
    public List<MenuResponseDTO> tumUrunleriListele() {
        return service.tumUrunleriListele().stream()
                .peek(m -> m.setFiyat(m.getFiyat() * 0.9))
                .toList();
    }

    @Override
    public MenuResponseDTO urunGuncelle(Long id, MenuRequestDTO dto) {
        return service.urunGuncelle(id, dto);
    }

    @Override
    public void urunSil(Long id) {
        service.urunSil(id);
    }
}