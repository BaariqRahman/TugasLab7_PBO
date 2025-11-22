
package mnbkthundantnggal;

class TebakLahir{
    int hitung(int bulan, int tanggal){
        return (bulan * 100) + tanggal;
    }
}
public class MnbkThunDanTnggal {
    public static void main(String[] args) {
        TebakLahir t = new TebakLahir();
        
        int hasil = t.hitung(1,14);
        System.out.println("Hasil Akhir : " + hasil);
                
                
                
    }
    
}
