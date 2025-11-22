
package rekursif;

class rkursif{
   void HitungMundur(int angka){
       if(angka == 0){
           System.out.println("Selesai!");
           return;
       }
       
       System.out.println(angka);
       HitungMundur(angka - 1);
   }
}
public class Rekursif {
    public static void main(String[] args) {
       rkursif r = new rkursif();
       
       r.HitungMundur(5);
    }
    
}
