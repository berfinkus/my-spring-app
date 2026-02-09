package com.berfinkus.projem.pattern;


import java.util.List;

import com.berfinkus.projem.dto.MenuRequestDTO;
import com.berfinkus.projem.dto.MenuResponseDTO;
import com.berfinkus.projem.service.IMenuService;

public abstract class MenuDecorator implements IMenuService{

	protected final IMenuService service;

    protected MenuDecorator(IMenuService service) {
        this.service = service;
    }

    @Override
    public List<MenuResponseDTO> menuyuGetir(Long kafeId) {
        return service.menuyuGetir(kafeId);
    }

    @Override
    public MenuResponseDTO menuEkle(MenuRequestDTO dto) {
        return service.menuEkle(dto);
    }
	
}
