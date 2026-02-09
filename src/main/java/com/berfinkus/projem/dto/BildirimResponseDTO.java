package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BildirimResponseDTO {
    private Long id;
    private String icerik;
    private String tur;
    private boolean okundu;
    private Long ilgiliVarlikId;
    private LocalDateTime gonderimZamani;
}

