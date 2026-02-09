package com.berfinkus.projem.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "menu_ogeleri")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class MenuOgesi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String urunAd;

    @Column(nullable = false)
    private Double fiyat;

   
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MenuKategori kategori;

   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kafe_id", nullable = false)
    private Kafe kafe;
	
}
