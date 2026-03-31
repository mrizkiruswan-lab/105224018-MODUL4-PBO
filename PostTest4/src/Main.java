import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //input data pelanggan
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Nomor HP: ");
        String hp = input.nextLine();

        Pelanggan pelanggan = new Pelanggan(nama, hp);

        //isi dana pertama
        System.out.print("Masukkan jumlah isi dana pertama: ");
        int dana1 = input.nextInt();
        pelanggan.isiDana(dana1);

        //bayar tagihan pertama
        System.out.print("Masukkan jumlah tagihan: ");
        int tagihan1 = input.nextInt();
        pelanggan.bayarTagihan(tagihan1);

        //isi dana kedua
        System.out.print("Masukkan jumlah isi dana kedua: ");
        int dana2 = input.nextInt();
        pelanggan.isiDana(dana2);

        //bayar tagihan lagi
        System.out.print("Masukkan jumlah tagihan lagi: ");
        int tagihan2 = input.nextInt();
        pelanggan.bayarTagihan(tagihan2);

        //tampilin saldo akhir
        pelanggan.tampilSaldo();

        input.close();
    }
}