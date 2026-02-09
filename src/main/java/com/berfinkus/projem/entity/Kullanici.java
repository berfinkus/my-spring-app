package com.berfinkus.projem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "kullanicilar")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Kullanici {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String ad; 

    @Column(nullable = false, unique = true)
    private String kullaniciAdi;
    
    @Column(name="eposta",  nullable = false, unique = true)
    private String eposta;
    
    @Column(nullable = false)
    private String sifreHash;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;
    
    private String profilFotoUrl;
    
    private String egitimBilgileri; 
    
    private String telefon; 

    @Column(length = 500)
    private String biyografi;
    
    @Column(nullable = false)
    private boolean aktifMi = true;

    @OneToMany(mappedBy = "yorumcu", cascade = CascadeType.ALL)
    private List<KafeYorum> yorumlar;

    @OneToMany(mappedBy = "bildirimKullanici", cascade = CascadeType.ALL)
    private List<KayipEsya> kayipEsyalar;
}