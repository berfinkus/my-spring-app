package com.berfinkus.projem.patternImpl; 

import com.berfinkus.projem.entity.KayipEsya;
import com.berfinkus.projem.pattern.IEsyaEslesmeStratejisi;

import java.util.List;
import java.util.stream.Collectors;

public class DetayIcerikEslesmeStratejisi implements IEsyaEslesmeStratejisi {

    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        return tumEsyalar.stream()
                .filter(e -> e.getAciklama() != null && 
                             e.getAciklama().toLowerCase().contains(yeniEsya.getAciklama().toLowerCase()))
                .collect(Collectors.toList());
    }
}



