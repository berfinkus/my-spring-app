	package com.berfinkus.projem.entity;
	
	import jakarta.persistence.Column;
	import jakarta.persistence.Entity;
	import jakarta.persistence.FetchType;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.JoinColumn;
	import jakarta.persistence.ManyToOne;
	import jakarta.persistence.Table;
	import lombok.Data;
	import lombok.NoArgsConstructor;
	import lombok.AllArgsConstructor;
	import java.time.LocalDateTime;
	
	@Entity
	@Table(name = "kafe_yorumlar")
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class KafeYorum {
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "kafe_id", nullable = false)
	    private Kafe kafe;
	
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "kullanici_id", nullable = false)
	    private Kullanici yorumcu;
	
	    @Column(nullable = false)
	    private String yorumMetni;
	
	    @Column(nullable = false)
	    private Integer puan; 
	
	    @Column(nullable = false)
	    private LocalDateTime tarih = LocalDateTime.now();
		
		
	}
