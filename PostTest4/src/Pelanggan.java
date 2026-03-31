public class Pelanggan {

    String nama;
    String nomorHP;
    int saldo;

    public Pelanggan(String nama, String nomorHP) {
        this.nama = nama;
        this.nomorHP = nomorHP;
        this.saldo = 0;
    }

    void isiDana(int jumlah) {
        if (jumlah < 10000) {
            System.out.println("Setoran ditolak (minimal Rp10.000)");
        } else {
            saldo += jumlah;
            System.out.println("Isi dana berhasil: Rp" + jumlah);
        }
    }

    void bayarTagihan(int jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;
            System.out.println("Pembayaran berhasil: Rp" + jumlah);
        } else {
            System.out.println("Saldo tidak cukup!");
        }
    }

    void tampilSaldo() {
        System.out.println("Saldo akhir: Rp" + saldo);
    }
}