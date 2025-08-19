package com.ethernos.hackerRank.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ethernos.hackerRank.Entity.Trader;
@Repository
public interface TraderRepository  extends JpaRepository<Trader, Long>{
	boolean existsByEmail(String email);
	Trader findByEmail(String email);
    
}
