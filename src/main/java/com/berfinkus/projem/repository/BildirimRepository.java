package com.berfinkus.projem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.berfinkus.projem.entity.Bildirim;

import java.util.List;

public interface BildirimRepository extends JpaRepository<Bildirim, Long> {

    List<Bildirim> findByAliciIdOrderByGonderimZamaniDesc(Long aliciId);
    
    List<Bildirim> findByAliciIdAndOkunduFalse(Long aliciId);
    
    void deleteByAliciId(Long aliciId);
    
}