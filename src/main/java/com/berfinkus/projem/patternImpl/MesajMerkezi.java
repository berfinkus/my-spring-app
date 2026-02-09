package com.berfinkus.projem.patternImpl;

import org.springframework.stereotype.Component;

import com.berfinkus.projem.entity.Mesaj;
import com.berfinkus.projem.pattern.IMesajMediator;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MesajMerkezi implements IMesajMediator {
    private final BildirimMerkezi bildirimMerkezi; 

    @Override
    public void ilet(Mesaj mesaj, String aliciKullaniciAdi) {
        bildirimMerkezi.yayinla(aliciKullaniciAdi, "Yeni bir mesajınız var: " + mesaj.getIcerik()); 
    }
}
