package kitaptekrar.java.bolum_9.test;

import kitaptekrar.java.bolum_9.Stock;
public class TestStock {
    
    public static void main(String[] args) {
       Stock stc = new Stock();
       Stock stc2 = new Stock("ORCL","Oracle",34.5,34.35);
       Stock stc3 = new Stock(423,123);
        System.out.println("1. "+ stc.getChangePercent());
        System.out.println("2. "+ stc2.getChangePercent());
        System.out.println("3. "+ stc3.getChangePercent());

    }
    
}
