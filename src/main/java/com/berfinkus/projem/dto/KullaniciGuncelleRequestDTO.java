package com.berfinkus.projem.dto;
import lombok.Data;

@Data
public class KullaniciGuncelleRequestDTO {
    private String egitimBilgileri;
    private String telefon;
    private String biyografi;
}