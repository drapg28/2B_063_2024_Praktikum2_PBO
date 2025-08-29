public class Kantor {
    private Karyawan[] daftarKaryawan;
    private int jumlahKaryawan;

    // Constructor
    public Kantor(int kapasitas) {
        daftarKaryawan = new Karyawan[kapasitas];
        jumlahKaryawan = 0;
    }

    // Method untuk menambahkan karyawan
    public void tambahKaryawan(Karyawan k) {
        if (jumlahKaryawan < daftarKaryawan.length) {
            daftarKaryawan[jumlahKaryawan] = k;
            jumlahKaryawan++;
            System.out.println("Karyawan berhasil ditambahkan!");
        } else {
            System.out.println("Kapasitas penuh!");
        }
    }

    // Method untuk melihat daftar karyawan
    public void lihatKaryawan() {
        if (jumlahKaryawan == 0) {
            System.out.println("Belum ada data karyawan.");
        } else {
            System.out.println("\n=== DAFTAR KARYAWAN ===");
            for (int i = 0; i < jumlahKaryawan; i++) {
                System.out.println("[" + (i + 1) + "]");
                daftarKaryawan[i].tampilkanInfo();
                System.out.println("-----------------------");
            }
        }
    }

    // Method untuk mengupdate data karyawan
    public void updateKaryawan(int index, String nama, String id, String jabatan) {
        if (index >= 0 && index < jumlahKaryawan) {
            Karyawan k = daftarKaryawan[index];
            if (!nama.isEmpty()) k.setNama(nama);
            if (!id.isEmpty()) k.setIdKaryawan(id);
            if (!jabatan.isEmpty()) k.setJabatan(jabatan);
            System.out.println("Data karyawan berhasil diperbarui!");
        } else {
            System.out.println("Nomor karyawan tidak valid!");
        }
    }

    // Method untuk mengambil data jumlah karyawan
    public int getJumlahKaryawan() { return jumlahKaryawan; }
}