
// Main class
public class Main {
    public static void main(String[] args) {

        // membuat objek mesinLobby
        MesinKopi mesinLobby = new MesinKopi();

        // contoh pengisian bahan
        mesinLobby.isiUlangBahan(20, 100, 150);

        // cek cappuccino
        boolean tersedia = mesinLobby.cekKetersediaanCappuccino();

        System.out.println("Cappuccino tersedia: " + tersedia);
    }
}