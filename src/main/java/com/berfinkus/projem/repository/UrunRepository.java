package com.berfinkus.projem.repository;

import org.springframework.stereotype.Repository;

import com.berfinkus.projem.entity.Urun;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface UrunRepository extends JpaRepository<Urun, Long> {
    
    
    List<Urun> findByAdContainingIgnoreCase(String ad);   
    List<Urun> findBySatici_Id(Long saticiId); 
}