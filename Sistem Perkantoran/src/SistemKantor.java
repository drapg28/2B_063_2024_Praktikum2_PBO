import java.util.Scanner;

public class SistemKantor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Kantor kantor = new Kantor(50); // Kapasitas 50 karyawan
        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n=== MENU SISTEM KANTOR ===");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Lihat Daftar Karyawan");
            System.out.println("3. Update Data Karyawan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("ID Karyawan: ");
                    String id = sc.nextLine();
                    System.out.print("Jabatan: ");
                    String jabatan = sc.nextLine();

                    kantor.tambahKaryawan(new Karyawan(nama, id, jabatan));
                    break;

                case 2:
                    kantor.lihatKaryawan();
                    break;

                case 3:
                    kantor.lihatKaryawan();
                    if (kantor.getJumlahKaryawan() == 0) {
                        break;
                    }

                    System.out.print("Pilih nomor karyawan yang akan diupdate: ");
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();

                    System.out.print("Nama baru (kosongkan jika tidak diubah): ");
                    String namaBaru = sc.nextLine();
                    System.out.print("ID baru (kosongkan jika tidak diubah): ");
                    String idBaru = sc.nextLine();
                    System.out.print("Jabatan baru (kosongkan jika tidak diubah): ");
                    String jabatanBaru = sc.nextLine();

                    kantor.updateKaryawan(idx, namaBaru, idBaru, jabatanBaru);
                    break;

                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }
        }
        sc.close();
    }
}