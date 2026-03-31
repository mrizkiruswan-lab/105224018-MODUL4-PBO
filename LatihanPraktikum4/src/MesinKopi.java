// soal 1
class MesinKopi {
    // atribut
    int bijiKopi; // gram
    int air;      // ml
    int susu;     // ml

    // Soal 4 default constructor
    MesinKopi() {
        bijiKopi = 0;
        air = 0;
        susu = 0;
    }

    // Soal 2 method isi ulang bahan
    void isiUlangBahan(int kopi, int air, int susu) {
        this.bijiKopi += kopi;
        this.air += air;
        this.susu += susu;

        System.out.println("Bahan baku berhasil diisi ulang.");
    }

    // Soal 3 cek ketersediaan cappuccino
    boolean cekKetersediaanCappuccino() {
        if (bijiKopi >= 15 && air >= 50 && susu >= 100) {
            return true;
        } else {
            return false;
        }
    }
    
}
