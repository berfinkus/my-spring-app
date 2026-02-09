package com.berfinkus.projem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bildirimler")
public class Bildirim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kullanici_id", nullable = false)
    private Kullanici alici;

    @Column(nullable = false, length = 500)
    private String icerik;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BildirimTuru tur;

    private Long ilgiliVarlikId;

    @Column(nullable = false)
    private boolean okundu = false;

    @Column(nullable = false)
    private LocalDateTime gonderimZamani = LocalDateTime.now();
}







