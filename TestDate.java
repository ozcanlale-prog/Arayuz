
package kitaptekrar.java.bolum_9.test;

import java.util.Date;

public class TestDate {
    
    
    
    
    public static void main(String[] args) {
        Date dt=new Date();
        
        for (long i = 10000; i < 1e11; i*=10) {
            
            dt.setTime(i);
            System.out.println(dt.toString());
            
        }
        
        
        
    }
}
