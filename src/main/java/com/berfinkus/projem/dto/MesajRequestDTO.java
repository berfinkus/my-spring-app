package com.berfinkus.projem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MesajRequestDTO {
    @NotBlank(message = "Mesaj boş olamaz")
    private String icerik;
    private String gonderenAdi;
    private String aliciAdi;
}
