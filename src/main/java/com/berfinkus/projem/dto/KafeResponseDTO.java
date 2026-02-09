
package com.berfinkus.projem.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KafeResponseDTO {
    private Long id;
    private String ad; 
    private String adres;
    private String fotoUrl; 
    private Double ortalamaPuan;
}