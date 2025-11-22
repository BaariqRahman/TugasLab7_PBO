
package mnhitngkellngprsgipnjng;
import java.util.Scanner;
class PersegiPanjang{
    int panjang;
    int lebar;
    
    int Hitungkeliling(){
        return 2 * (panjang + lebar);
        
    }
}

public class MnhitngKellngPrsgiPnjng {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        PersegiPanjang p = new PersegiPanjang();
        
        System.out.print("Masukan panjanng : ");
        p.panjang = input.nextInt();
        System.out.print("Masukan lebar : ");
        p.lebar = input.nextInt();
        
        System.out.println("keliling : " + p.Hitungkeliling());
        
    }
    
}
