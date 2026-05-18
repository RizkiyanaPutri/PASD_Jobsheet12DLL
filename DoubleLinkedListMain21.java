import java.util.Scanner;

public class DoubleLinkedListMain21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoubleLinkedList21 dll = new DoubleLinkedList21();
        int pilih;

        do {
            System.out.println("\n===== MENU DOUBLE LINKED LIST =====");
            System.out.println("1. Tambah data di awal");
            System.out.println("2. Tambah data di akhir");
            System.out.println("3. Sisipkan data di tengah (setelah NIM)");
            System.out.println("4. Hapus data di awal");
            System.out.println("5. Hapus data di akhir");
            System.out.println("6. Tampilkan data");
            System.out.println("7. Tampilkan data (reverse)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilih = sc.nextInt();
            sc.nextLine();
            switch (pilih) {
                case 1:
                    System.out.print("Masukkan NIM   : ");
                    String nim1 = sc.nextLine();
                    System.out.print("Masukkan Nama  : ");
                    String nama1 = sc.nextLine();
                    System.out.print("Masukkan Kelas : ");
                    String kelas1 = sc.nextLine();
                    System.out.print("Masukkan IPK   : ");
                    double ipk1 = sc.nextDouble();
                    dll.addFirst(
                            new Mahasiswa21(nim1, nama1, kelas1, ipk1));
                    break;
                case 2:

                    System.out.print("Masukkan NIM   : ");
                    String nim2 = sc.nextLine();
                    System.out.print("Masukkan Nama  : ");
                    String nama2 = sc.nextLine();
                    System.out.print("Masukkan Kelas : ");
                    String kelas2 = sc.nextLine();
                    System.out.print("Masukkan IPK   : ");
                    double ipk2 = sc.nextDouble();
                    dll.addLast(
                            new Mahasiswa21(nim2, nama2, kelas2, ipk2));
                    break;

                case 3:

                    System.out.print("Masukkan NIM acuan : ");
                    String key = sc.nextLine();
                    System.out.print("Masukkan NIM baru   : ");
                    String nim3 = sc.nextLine();
                    System.out.print("Masukkan Nama baru  : ");
                    String nama3 = sc.nextLine();
                    System.out.print("Masukkan Kelas baru : ");
                    String kelas3 = sc.nextLine();
                    System.out.print("Masukkan IPK baru   : ");
                    double ipk3 = sc.nextDouble();
                    dll.insertAfter(key,
                            new Mahasiswa21(nim3, nama3, kelas3, ipk3));
                    break;

                case 4:
                    dll.removeFirst();
                    break;

                case 5:
                    dll.removeLast();
                    break;

                case 6:
                    System.out.println("\nData Mahasiswa:");
                    dll.print();
                    break;
                    
                case 7:
                    System.out.println("\nData Mahasiswa (reverse):");
                    dll.printReverse();
                    break;

                case 0:
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Menu tidak tersedia");
            }
        } while (pilih != 0);
    }
}