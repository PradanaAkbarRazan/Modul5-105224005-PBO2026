public class RekeningBank {
    private String nomorRekening;
    private double saldo;

    public RekeningBank(String nomorRekening, double saldoAwal) {
        this.nomorRekening = nomorRekening;

        if (saldoAwal >= 0) {
            this.saldo = saldoAwal;
        } else {
            this.saldo = 0;
            System.out.println("Saldo awal negatif tidak valid, otomatis ke 0.");
        }
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldoBaru) {
   
        if (saldoBaru >= 0) {
            this.saldo = saldoBaru;
        } else {
            System.out.println("Pengubahan saldo ke angka NEGATIF ditolak! ");
        }
    }


    public void tampilkanInfo() {
        System.out.println("No. Rekening: " + nomorRekening + " | Saldo: Rp " + saldo);
    }


    public static void main(String[] args) {
        System.out.println(" Sistem Bank \n");


        RekeningBank akunPradana = new RekeningBank("987654321", 500000);
        akunPradana.tampilkanInfo();

      
        System.out.println("\nUpdate saldo menjadi Rp 750.000...");
        akunPradana.setSaldo(750000);
        System.out.println("Saldo sekarang: " + akunPradana.getSaldo());

       
        System.out.println("\nUpdate saldo menjadi Rp -100.000...");
        akunPradana.setSaldo(-100000); 

       
        System.out.println("Saldo akhir tetap aman di: " + akunPradana.getSaldo());
        System.out.println("\n Selesai ");
    }
}