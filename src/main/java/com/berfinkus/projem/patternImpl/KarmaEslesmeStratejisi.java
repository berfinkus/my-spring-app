package com.berfinkus.projem.patternImpl;

import com.berfinkus.projem.entity.KayipEsya;
import com.berfinkus.projem.pattern.IEsyaEslesmeStratejisi;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component("KARMA")
public class KarmaEslesmeStratejisi implements IEsyaEslesmeStratejisi{
    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        return tumEsyalar.stream()
                .filter(e -> e.getAd().equalsIgnoreCase(yeniEsya.getAd()) || 
                             e.getAciklama().equalsIgnoreCase(yeniEsya.getAciklama()))
                .collect(Collectors.toList());
    }
}