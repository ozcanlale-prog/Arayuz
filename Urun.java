package kitaptekrar.java.bolum_9.test;

public class Urun {
    private String ad;
    private int fiyat;
        
    public Urun(String ad, int fiyat){
        this.ad = ad;
        this.fiyat = fiyat;
    }
    public String getAd(){
        return ad;
    }
    public int getFiyat(){
        return fiyat;
    }
    @Override
    public String toString(){
        return ad + " - " + fiyat + " TL";
    }
}
