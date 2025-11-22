
package datamahasiswa;
import java.util.Scanner;
class Mahasiswa{
    String nama;
    String npm;
    String kelas;
    
    Mahasiswa(String nama, String npm, String kelas){
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }
    
    void tampil(){
        System.out.println("===Data Mahasiswa===");
        System.out.println("Nama Mahasiswa : " + this.nama);
        System.out.println("Npm : " + this.npm);
        System.out.println("kelas : " + this.kelas);
    }
}
public class DataMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan Nama Mahasiswa : ");
        String nama = input.nextLine();
        
        System.out.print("Masukan Npm  : ");
        String npm = input.nextLine();
        
        System.out.print("Masukan kelas : ");
        String kelas  = input.nextLine();
        
        Mahasiswa m = new Mahasiswa(nama, npm, kelas);
        
        m.tampil();
        
        
        
    }
    
}
