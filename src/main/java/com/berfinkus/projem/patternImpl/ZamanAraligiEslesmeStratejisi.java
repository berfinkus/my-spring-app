package com.berfinkus.projem.patternImpl;

import com.berfinkus.projem.entity.KayipEsya;
import com.berfinkus.projem.pattern.IEsyaEslesmeStratejisi;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component("ZAMAN")
public class ZamanAraligiEslesmeStratejisi implements IEsyaEslesmeStratejisi {
    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        return tumEsyalar.stream()
                .filter(e -> Math.abs(ChronoUnit.DAYS.between(e.getTarih(), yeniEsya.getTarih())) <= 7)
                .filter(e -> e.getAd().equalsIgnoreCase(yeniEsya.getAd()))
                .collect(Collectors.toList());
    }
}