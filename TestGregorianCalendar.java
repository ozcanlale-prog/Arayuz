
package kitaptekrar.java.bolum_9.test;

import java.util.GregorianCalendar;

public class TestGregorianCalendar {
  
    public static void main(String[] args) {
        
    GregorianCalendar g = new GregorianCalendar();
    
        System.out.println(g.get(GregorianCalendar.YEAR));
        System.out.println(g.get(GregorianCalendar.MONTH));
        System.out.println(g.get(GregorianCalendar.DAY_OF_MONTH));
        
        System.out.println(g.get(GregorianCalendar.DATE));
        System.out.println(g.get(GregorianCalendar.DAY_OF_WEEK_IN_MONTH));
        System.out.println(g.get(GregorianCalendar.WEEK_OF_YEAR));
        System.out.println(g.get(GregorianCalendar.ERA));
    }
    
}
