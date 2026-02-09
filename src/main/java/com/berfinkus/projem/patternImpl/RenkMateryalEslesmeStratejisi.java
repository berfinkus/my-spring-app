package com.berfinkus.projem.patternImpl;

import com.berfinkus.projem.entity.KayipEsya;
import com.berfinkus.projem.pattern.IEsyaEslesmeStratejisi;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component("RENK")
public class RenkMateryalEslesmeStratejisi implements IEsyaEslesmeStratejisi {
    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        String[] kritikKelimeler = {"mavi", "siyah", "deri", "metal", "altın", "gümüş", "kırmızı", "plastik"};
        return tumEsyalar.stream()
                .filter(e -> {
                    for (String kelime : kritikKelimeler) {
                        if (e.getAciklama().toLowerCase().contains(kelime) && 
                            yeniEsya.getAciklama().toLowerCase().contains(kelime)) {
                            return true;
                        }
                    }
                    return false;
                })
                .collect(Collectors.toList());
    }
}