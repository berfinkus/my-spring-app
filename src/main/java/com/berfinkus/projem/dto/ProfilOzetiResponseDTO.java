package com.berfinkus.projem.dto;

import lombok.Data;
import java.util.List;

@Data
public class ProfilOzetiResponseDTO {
    private String ad;
    private String kullaniciAdi;
    private String eposta;
    private String profilFotoUrl;
    private String egitimBilgileri;
    private String biyografi;
    private List<KayipEsyaResponseDTO> sonKayipEsyalar;
    private List<KafeYorumResponseDTO> sonYorumlar;
}



