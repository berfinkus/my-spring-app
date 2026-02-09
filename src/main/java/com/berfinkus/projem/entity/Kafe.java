package com.berfinkus.projem.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

	@Entity
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Table(name="kafeler")
	public class Kafe {
	   
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    @OneToOne
	    @JoinColumn(name="isletmeci_kullanici_id", nullable=false) 
	    private Kullanici isletmeci;
	    
	    @Column (nullable=false)
	    private String ad;

	    private String adres;
	    private String fotoUrl;
	    
	    @Column(columnDefinition = "DOUBLE PRECISION DEFAULT 0.0")
	    private Double ortalamaPuan=0.0;
	    
	    @Column(nullable=false)
	    private boolean menuyeErisimAcikMi=false;
	    
	    @OneToMany(mappedBy = "kafe", cascade = CascadeType.ALL, orphanRemoval = true)
    	private java.util.List<MenuOgesi> menuOgeleri;
	    
	}
	
	
	
