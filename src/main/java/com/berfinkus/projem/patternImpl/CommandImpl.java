package com.berfinkus.projem.patternImpl;

import org.springframework.stereotype.Component;
import com.berfinkus.projem.dto.BildirimRequestDTO;
import com.berfinkus.projem.entity.BildirimTuru;
import com.berfinkus.projem.entity.Kullanici;
import com.berfinkus.projem.entity.Urun;
import com.berfinkus.projem.entity.UrunDurum;
import com.berfinkus.projem.repository.KullaniciRepository;
import com.berfinkus.projem.repository.UrunRepository;
import com.berfinkus.projem.service.IBildirimService;
import com.berfinkus.projem.pattern.ICommand;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor 
public class CommandImpl implements ICommand {

    private final UrunRepository urunRepository;
    private final KullaniciRepository kullaniciRepository;
    private final IBildirimService bildirimServisi;

    private UrunDurum eskiDurum; 
    private Urun saklananUrun;

    @Override
    public void calistir(Long urunId, Long aliciId) {
        
        Urun urun = urunRepository.findById(urunId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı."));

        Kullanici alici = kullaniciRepository.findById(aliciId)
                .orElseThrow(() -> new RuntimeException("Alıcı bulunamadı."));

        if (urun.getDurum() != UrunDurum.SATISTA) {
            throw new IllegalStateException("Ürün satışta değil veya rezerve edilmiş.");
        }

        this.saklananUrun = urun;         
        this.eskiDurum = urun.getDurum();  

        urun.setDurum(UrunDurum.SATILDI);
        urunRepository.save(urun);

        gonderBildirimler(urun, alici);
    }

    @Override
    public void geriAl() {
    	
        if (this.saklananUrun != null && this.eskiDurum != null) {
            this.saklananUrun.setDurum(this.eskiDurum);
            urunRepository.save(this.saklananUrun);
            System.out.println("İşlem geri alındı: Ürün tekrar " + eskiDurum + " moduna geçti.");
        } 
        else {
            System.out.println("Geri alınacak bir işlem bulunamadı.");
        }
    }

    private void gonderBildirimler(Urun urun, Kullanici alici) {
       
        BildirimRequestDTO saticiBildirim = BildirimRequestDTO.builder()
                .aliciId(urun.getSatici().getId())
                .tur(BildirimTuru.URUN_SATILDI)
                .icerik(urun.getAd() + " ürünü başarıyla satıldı.")
                .ilgiliVarlikId(urun.getId())
                .build();
        bildirimServisi.bildirimOlustur(saticiBildirim);

   
        BildirimRequestDTO aliciBildirim = BildirimRequestDTO.builder()
                .aliciId(alici.getId())
                .tur(BildirimTuru.URUN_SATIN_ALINDI)
                .icerik(urun.getAd() + " ürünü başarıyla satın aldınız.")
                .ilgiliVarlikId(urun.getId())
                .build();
        bildirimServisi.bildirimOlustur(aliciBildirim);
    }
}