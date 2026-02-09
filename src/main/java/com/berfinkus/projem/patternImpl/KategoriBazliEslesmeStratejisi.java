package com.berfinkus.projem.patternImpl;

import com.berfinkus.projem.entity.KayipEsya;
import com.berfinkus.projem.pattern.IEsyaEslesmeStratejisi;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component("KATEGORI")
public class KategoriBazliEslesmeStratejisi implements IEsyaEslesmeStratejisi {
    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        String kategori = yeniEsya.getAd().split(" ")[0];
        return tumEsyalar.stream()
                .filter(e -> e.getAd().contains(kategori))
                .collect(Collectors.toList());
    }
}	