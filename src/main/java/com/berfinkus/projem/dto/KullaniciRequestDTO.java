package com.berfinkus.projem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KullaniciRequestDTO {
	 private String ad;
	 private String eposta;
	 private String sifre;
}
