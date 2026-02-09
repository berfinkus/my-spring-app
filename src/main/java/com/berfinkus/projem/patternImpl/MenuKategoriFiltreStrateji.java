package com.berfinkus.projem.patternImpl;

import com.berfinkus.projem.dto.MenuResponseDTO;
import com.berfinkus.projem.entity.MenuKategori;
import com.berfinkus.projem.pattern.IMenuFiltreStrateji;

public class MenuKategoriFiltreStrateji implements IMenuFiltreStrateji {

    private final MenuKategori kategori;

    public MenuKategoriFiltreStrateji(MenuKategori kategori) {
        this.kategori = kategori;
    }

    @Override
    public boolean filtrele(MenuResponseDTO menu) {
        return menu.getKategori().equals(kategori.name());
    }

}