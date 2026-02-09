package com.berfinkus.projem.dto;

import com.berfinkus.projem.entity.BildirimTuru;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BildirimRequestDTO {
    private Long aliciId;       
    private String icerik;
    private BildirimTuru tur;
    private Long ilgiliVarlikId;
}
