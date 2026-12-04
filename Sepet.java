package kitaptekrar.java.bolum_9.test;
import java.util.ArrayList;
import java.util.List;

public class Sepet {
    private final List<Urun> urunler = new ArrayList<>();
    public void urunEkle(String ad, int fiyat){
        urunler.add(new Urun(ad,fiyat));
    }
    public void urunSil(int index){
        if(index >= 0 && index < urunler.size()){
            urunler.remove(index);  
        }
    }
    public int sepetiBosalt(){
        int toplam = 0;
        for(Urun urun : urunler){
            toplam += urun.getFiyat();
        }
        return toplam;
    }
    public List<Urun> getUrunler(){
        return urunler;
    }
}
