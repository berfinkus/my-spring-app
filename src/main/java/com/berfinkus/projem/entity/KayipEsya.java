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
@Table(name = "kayip_esyalar")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class KayipEsya {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "bildirim_kullanici_id", nullable = false)
    private Kullanici bildirimKullanici;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EsyaDurum durum; 

    @Column(nullable = false)
    private String ad; 

    @Lob
    private String aciklama; 

    @Column(nullable = false)
    private LocalDateTime tarih = LocalDateTime.now(); 

    private boolean eslesmeVarMi = false;

    private boolean teslimEdildiMi = false;
    

}
