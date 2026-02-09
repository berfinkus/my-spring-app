package com.berfinkus.projem.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="urunler")

public class Urun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name="satici_kullanici_id", nullable=false)
    private Kullanici satici;
    
    @Column(nullable=false)
    private String ad;
    
    @Column(nullable=false)
    private Double fiyat;

    @Lob
    private String aciklama;
    
    @Column(nullable=false)
    private String kategori;
    
    private String fotografUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UrunDurum durum = UrunDurum.SATISTA;
  
    @Column(nullable = false)
    private LocalDateTime eklenmeTarihi = LocalDateTime.now();
    
    
    
}

