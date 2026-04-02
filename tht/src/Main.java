class Karyawan {
    private String idKaryawan;
    private String nama;
    private double gajiPokok;
    protected String departemen;

    public Karyawan(String idKaryawan, String nama){
        this.idKaryawan = idKaryawan;
        this.nama = nama;
    }

    public String getIdkaryawan(){
        return idKaryawan;
    }

    public void setIdkaryawan(String idKaryawan){
        this.idKaryawan = idKaryawan;
    }

    public String getNama(){
        return nama;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public double getGajiPokok(){
        return gajiPokok;
    }

    public void setGajiPokok(double gajiPokok){
        if (gajiPokok >= 0){
        this.gajiPokok = gajiPokok;
        } else{
        System.out.println("gaji tak boleh kurang dari nol atau negatif!");
        }
    
    }

    public String getDepartemen(){
        return departemen;
    }

    public void setDepartemen(String departemen){
        this.departemen = departemen;
    }

    public void tampilkanDataKaryawan(){
        System.out.println("idKaryawan : " + idKaryawan);
        System.out.println("nama : " + nama);
        System.out.println("gajiPokok : " + gajiPokok);
        System.out.println("departemen : " + departemen);
    }

}

public class Main {
    public static void main(String[] args) {
        Karyawan karyawanBaru = new Karyawan("105224005", "Pradana Akbar");

        karyawanBaru.setDepartemen("Computer");

        karyawanBaru.setGajiPokok(-100000);

        karyawanBaru.setGajiPokok(7500000);

        System.out.println("Profil Karyawan");
        karyawanBaru.tampilkanDataKaryawan();
    }
}