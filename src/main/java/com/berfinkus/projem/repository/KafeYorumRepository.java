package com.berfinkus.projem.repository;

import com.berfinkus.projem.entity.KafeYorum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository 
public interface KafeYorumRepository extends JpaRepository<KafeYorum, Long> {
	
    List<KafeYorum> findByYorumcu_Id(Long kullaniciId);
    
    List<KafeYorum> findByKafe_Id(Long kafeId);
}