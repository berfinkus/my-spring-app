package com.berfinkus.projem.patternImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.berfinkus.projem.entity.KayipEsya;
import com.berfinkus.projem.pattern.IEsyaEslesmeStratejisi;

@Component("ISIM")
public class IsmeGoreEslesmeStratejisi implements IEsyaEslesmeStratejisi {

	@Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        return tumEsyalar.stream()
                .filter(e -> e.getAd().equalsIgnoreCase(yeniEsya.getAd()))
                .collect(Collectors.toList());
    }
}
