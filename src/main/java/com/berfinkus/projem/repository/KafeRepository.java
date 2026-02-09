package com.berfinkus.projem.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.berfinkus.projem.entity.Kafe;

@Repository
public interface KafeRepository extends JpaRepository<Kafe, Long> {

		
}
