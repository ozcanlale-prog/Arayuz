
package kitaptekrar.java.bolum_9.test;
import kitaptekrar.java.bolum_9.rect.Rectangle;

public class TestRectangle {
    public static void main(String[] args) {
       
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(12,23);
        Rectangle r3 = new Rectangle(124,112);
        
        System.out.println("1 - Alan ve Cevre: "+ r1.getArea()+", "+r1.getPerimeter());
        System.out.println("2 - Alan ve Cevre: "+ r2.getArea()+", "+r2.getPerimeter());
        System.out.println("3 - Alan ve Cevre: "+ r3.getArea()+", "+r3.getPerimeter());
        
    }
    
    
    
    
    
}
