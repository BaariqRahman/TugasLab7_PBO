
package civitas;

public class MainCivitas {
    public static void main(String[] args) {
        Dosen d = new Dosen("Pak Sutono");
        Mahasiswa m = new Mahasiswa("Baariq");
        Staff s = new Staff("Pak Tarmin");
        
        d.tampil();
        m.tampil();
        s.tampil();
    }
}
