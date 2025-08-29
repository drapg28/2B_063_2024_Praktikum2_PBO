class Karyawan {
    // Atribut private (Enkapsulasi)
    private String nama;
    private String idKaryawan;
    private String jabatan;

    // Constructor
    public Karyawan(String nama, String idKaryawan, String jabatan) {
        this.nama = nama;
        this.idKaryawan = idKaryawan;
        this.jabatan = jabatan;
    }

    // Getter methods
    public String getNama() { return nama; }
    public String getIdKaryawan() { return idKaryawan; }
    public String getJabatan() { return jabatan; }

    // Setter methods
    public void setNama(String nama) { this.nama = nama; }
    public void setIdKaryawan(String idKaryawan) { this.idKaryawan = idKaryawan; }
    public void setJabatan(String jabatan) { this.jabatan = jabatan; }

    // Method untuk menampilkan info
    public void tampilkanInfo() {
        System.out.println("Nama Karyawan  : " + nama);
        System.out.println("ID Karyawan    : " + idKaryawan);
        System.out.println("Jabatan        : " + jabatan);
    }
}