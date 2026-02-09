package com.berfinkus.projem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.berfinkus.projem.entity.Mesaj;


@Repository
public interface MesajRepository extends JpaRepository<Mesaj, Long> {
    
    List<Mesaj> findByAliciAdiOrderByTarihDesc(String aliciAdi);
    List<Mesaj> findByGonderenAdiOrderByTarihDesc(String gonderenAdi);
}
