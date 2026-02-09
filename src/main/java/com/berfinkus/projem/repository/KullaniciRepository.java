package com.berfinkus.projem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.berfinkus.projem.entity.Kullanici;

import java.util.Optional;

@Repository
public interface KullaniciRepository extends JpaRepository<Kullanici, Long> {
    
  
    boolean existsByEposta(String eposta);
    Optional<Kullanici> findByEposta(String eposta);
    @Query("SELECT k FROM Kullanici k WHERE LOWER(k.kullaniciAdi) = LOWER(:kullaniciAdi)")
    Kullanici findByKullaniciAdi(@Param("kullaniciAdi") String kullaniciAdi);
}

