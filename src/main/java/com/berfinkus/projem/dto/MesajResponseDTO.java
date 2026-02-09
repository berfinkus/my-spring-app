package com.berfinkus.projem.dto;

import lombok.Data;


@Data
public class MesajResponseDTO {
    private Long id;
    private String icerik;
    private String gonderenAdi;
    private String gonderimZamani; 
}
