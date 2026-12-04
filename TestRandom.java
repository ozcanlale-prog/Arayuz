package kitaptekrar.java.bolum_9.test;

import java.util.Random;

public class TestRandom {
    public static void main(String[] args) {
        Random rd = new Random();
        rd.setSeed(1000);
        int sayac = 0;
        int sayac2 = 0;
        for (int i = 0; i < 49; i++) {
            int t = rd.nextInt(1000)%100;
            /*if(t%5==0||t%10==0){ // 5 in katları
              System.out.println("Birinci : " + t); 
              sayac++;
            }*/
            /*if (t%3==0 && !(t%9==0)) { // 3 ün katları ama karesinin değil
                System.out.println("Ikinci : " + t);
                sayac++;
            }*/
            
            /*if ((30<=t && 80>=t) && !(50<=t && 60>=t)) { // 30-80 arasında ama 50-60 aralığğı dahil değil
                System.out.println(t);
                sayac++;
            }*/
            if ((t%7==0) && !(t%14==0) && !(t%21==0)) {
                System.out.println(t);
                sayac++;
            }else{
                if((t%7==0) && (t>90)){
                    System.err.println("Kritik eleman: " + t);
                    sayac2++;
                }
            }
        }
            System.out.println("Sayi adedi: " + sayac + " Hata adedi: " + sayac2);
            
    }
}
