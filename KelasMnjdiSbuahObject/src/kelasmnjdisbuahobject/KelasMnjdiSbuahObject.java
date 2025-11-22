
package kelasmnjdisbuahobject;

class Mobil{
    String Warna;
    int tahun;
    
void InfoMobil(){
    System.out.println("Mobil Warna : " + Warna);
    System.out.println("Mobil Tahun : " + tahun);
}

}

public class KelasMnjdiSbuahObject {
    public static void main(String[] args) {
        
        Mobil mobil = new Mobil();
        
        mobil.Warna = "hitam";
        mobil.tahun = 2020;
       
        mobil.InfoMobil();
    }
    
}
