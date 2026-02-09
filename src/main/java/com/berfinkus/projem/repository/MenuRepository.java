package com.berfinkus.projem.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.berfinkus.projem.entity.MenuOgesi;

@Repository
public interface MenuRepository extends JpaRepository<MenuOgesi, Long> {
    List<MenuOgesi> findByKafeId(Long kafeId);
}