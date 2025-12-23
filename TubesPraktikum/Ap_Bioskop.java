import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Ap_Bioskop {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Admin admin = new Admin();
        admin.loadData();

        User user = new User(admin);

        int menuUtama;

    do {
        System.out.println("\n==== APLIKASI BIOSKOP ====");
        System.out.println("1. Login sebagai Admin");
        System.out.println("2. Login sebagai User");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
        menuUtama = input.nextInt();
        input.nextLine();

    // ================= LOGIN ADMIN =================
        if (menuUtama == 1) {
            System.out.print("Masukkan Username Admin: ");
            String username = input.next();
            System.out.print("Masukkan Password Admin: ");
            String password = input.next();

            if (username.equals("admin") && password.equals("admin123")) {
                int menu;
                boolean keMenuUtama = false;

                do {
                    System.out.println("\n=== MENU ADMIN ===");
                    System.out.println("1. Input data film");
                    System.out.println("2. Hapus data film");
                    System.out.println("3. Lihat data film");
                    System.out.println("4. Edit film");
                    System.out.println("5. Promo film");
                    System.out.println("6. Tampilkan film berdasarkan tanggal dan genre");
                    System.out.println("7. Urutkan film (ASC / DESC)");
                    System.out.println("8. Logout");
                    System.out.print("Pilih menu: ");
                    menu = input.nextInt();
                    input.nextLine();

                    switch (menu) {
                        case 1 -> admin.inputfilm(input);
                        case 2 -> admin.hapusData(input);
                        case 3 -> admin.tampilFilm();
                        case 4 -> admin.editData(input);
                        case 5 -> admin.tambahPromo(input);
                        case 6 -> admin.tampilBerdasarkanTanggalDanGenre(input);
                        case 7 -> admin.sortFilm(input);
                        case 8 -> {
                            System.out.println("Logout dari Admin...");
                            break;
                        }
                        default -> {
                            System.out.println("Menu tidak valid!");
                            continue;
                        }
                    }

                    // 🔽 MENU NAVIGASI (SELAMA BUKAN LOGOUT)
                    if (menu != 8) {
                        System.out.println("\n1. Kembali ke menu admin");
                        System.out.println("2. Kembali ke menu utama");
                        System.out.print("Pilih: ");
                        int nav = input.nextInt();
                        input.nextLine();

                        if (nav == 2) keMenuUtama = true;
                    }

                } while (menu != 8 && !keMenuUtama);

            } else {
                System.out.println("Username atau password salah!");
            }
        }

    // ================= LOGIN USER =================
        else if (menuUtama == 2) {
            int menu;
            boolean keMenuUtama = false;

            do {
                System.out.println("\n=== MENU USER ===");
                System.out.println("1. Lihat daftar film");
                System.out.println("2. Lihat promo film");
                System.out.println("3. Pesan tiket film");
                System.out.println("4. Lihat riwayat pesanan");
                System.out.println("5. Cari film");
                System.out.println("6. Urutkan film (ASC / DESC)");
                System.out.println("7. Logout");
                System.out.print("Pilih menu: ");
                menu = input.nextInt();
                input.nextLine();

                switch (menu) {
                    case 1 -> user.lihatFilm();
                    case 2 -> admin.tampilPromo();
                    case 3 -> user.pesanTiket(input);
                    case 4 -> user.lihatRiwayatPesanan();
                    case 5 -> admin.cariFilm(input);
                    case 6 -> admin.sortFilm(input);
                    case 7 -> {
                        System.out.println("Logout dari User...");
                        break;
                    }
                    default -> {
                        System.out.println("Menu tidak valid!");
                        continue;
                    }
                }

                // 🔽 MENU NAVIGASI
                    if (menu != 7) {
                        System.out.println("\n1. Kembali ke menu user");
                        System.out.println("2. Kembali ke menu utama");
                        System.out.print("Pilih: ");
                        int nav = input.nextInt();
                        input.nextLine();

                        if (nav == 2) keMenuUtama = true;
                    }

            } while (menu != 7 && !keMenuUtama);
        }

    } while (menuUtama != 0);

        input.close();
}

    // ================= CLASS ADMIN ===================
    public static class Admin {

        ArrayList<String> judul = new ArrayList<>();
        ArrayList<String> genre = new ArrayList<>();
        ArrayList<Integer> durasi = new ArrayList<>();
        ArrayList<String> tanggal = new ArrayList<>();
        ArrayList<Integer> rating = new ArrayList<>();
        ArrayList<String> jadwal = new ArrayList<>(); 
        ArrayList<Integer> jumlahTayang = new ArrayList<>();

        private final String FILE_PATH = "data_film.txt";
        private String promoFilm = "Belum ada promo";

        // === INPUT DATA FILM ===
        public void inputfilm(Scanner input) {
            System.out.println("\n=== INPUT DATA FILM ===");
            System.out.print("Judul film: ");
            String j = input.nextLine();
            System.out.print("Genre film: ");
            String g = input.nextLine();
            System.out.print("Durasi film (menit): ");
            int d = input.nextInt();
            input.nextLine();

            System.out.print("Tanggal Film (dd-mm-yy): ");
            String t = input.nextLine();
            System.out.print("Rating film: ");
            int r = input.nextInt();
            input.nextLine();


            System.out.print("Jumlah tayang harian: ");
            int jt = input.nextInt();
            input.nextLine();

            String semuaJadwal = "";

            for (int i = 0; i < jt; i++){
                System.out.println("Jadwal tayang ke-" + (i + 1) + "(dd-hh)");
                String jh = input.nextLine();
                semuaJadwal += jh;
                if (i < jt - 1){
                    semuaJadwal += ", ";
                }
            }

                judul.add(j);
                genre.add(g);
                durasi.add(d);
                tanggal.add(t);
                rating.add(r);
                jumlahTayang.add(jt);
                jadwal.add(semuaJadwal);

            System.out.println("Film berhasil ditambahkan!");
            saveData();
        }


        // === MENAMPILKAN DATA FILM ===
        public void tampilFilm() {
            System.out.println("\n=== DAFTAR FILM ===");
            if (judul.isEmpty()) {
                System.out.println("Belum ada data film.");
            } else {
                for (int i = 0; i < judul.size(); i++) {
                    System.out.println("----------------------");
                    System.out.println("Film ke - " + (i + 1));
                    System.out.println("Judul   : " + judul.get(i));
                    System.out.println("Genre   : " + genre.get(i));
                    System.out.println("Durasi  : " + durasi.get(i) + " menit");
                    System.out.println("Tanggal : " + tanggal.get(i));
                    System.out.println("Rating  : " + rating.get(i));
                    System.out.println("Jumlah tayang : " + jumlahTayang.get(i));
                    System.out.println("Jadwal tayang : " + jadwal.get(i));
                }
            }
        }


        // === TAMPIL DETAIL UNTUK BAGIAN SEARCHING ===
        public void tampilDetail(int i) {
            System.out.println("----------------------");
            System.out.println("Judul   : " + judul.get(i));
            System.out.println("Genre   : " + genre.get(i));
            System.out.println("Durasi  : " + durasi.get(i) + " menit");
            System.out.println("Tanggal : " + tanggal.get(i));
            System.out.println("Rating  : " + rating.get(i));
            System.out.println("Jumlah tayang : " + jumlahTayang.get(i));
            System.out.println("Jadwal tayang : " + jadwal.get(i));
        }


        // SEARCHING FILM BERDASARKAN JUDUL/GENRE/TANGGAL
        public void cariFilm(Scanner input) {
            if (judul.isEmpty()) {
                System.out.println("Belum ada data film");
                return;
            }

            System.out.println("\n=== PENCARIAN FILM ===");
            System.out.println("1. Berdasarkan Judul");
            System.out.println("2. Berdasarkan Genre");
            System.out.println("3. Berdasarkan Tanggal");
            System.out.print("Pilih: ");
            int pilih = input.nextInt();
            System.out.print("Masukan (Judul/Genre/Tanggal) sesuai menu yang dipilih: ");
            input.nextLine();

            boolean ditemukan = false;

            for (int i = 0; i < judul.size(); i++) {
                if ((pilih == 1 && judul.get(i).equalsIgnoreCase(input.nextLine())) ||
                    (pilih == 2 && genre.get(i).equalsIgnoreCase(input.nextLine())) ||
                    (pilih == 3 && tanggal.get(i).equals(input.nextLine()))) {
                    tampilDetail(i);
                    ditemukan = true;
                }
            }

            if (!ditemukan) {
                System.out.println("Data film tidak ditemukan.");
            }
        }

        // == MENAMPILKAN LIST BERDASARKAN TANGGAL DAN GENRE //
        public void tampilBerdasarkanTanggalDanGenre(Scanner input) {
            if (judul.isEmpty()) {
                System.out.println("Belum ada data film.");
                return;
            }

            System.out.println("\n=== FILTER FILM ===");
            System.out.print("Masukkan tanggal (dd-mm-yy): ");
            String cariTanggal = input.nextLine();

            System.out.print("Masukkan genre: ");
            String cariGenre = input.nextLine();

            boolean ditemukan = false;

            System.out.println("\nHasil pencarian:");
            for (int i = 0; i < judul.size(); i++) {
                if (tanggal.get(i).equalsIgnoreCase(cariTanggal) &&
                    genre.get(i).equalsIgnoreCase(cariGenre)) {

                    System.out.println("----------------------");
                    System.out.println("Judul         : " + judul.get(i));
                    System.out.println("Genre         : " + genre.get(i));
                    System.out.println("Durasi        : " + durasi.get(i) + " menit");
                    System.out.println("Tanggal       : " + tanggal.get(i));
                    System.out.println("Rating        : " + rating.get(i));
                    System.out.println("Jumlah tayang : " + jumlahTayang.get(i));
                    System.out.println("Jadwal tayang : " + jadwal.get(i));
                    ditemukan = true;
                }
            }

            if (!ditemukan) {
                System.out.println("Film dengan tanggal dan genre tersebut tidak ditemukan.");
            }
        }


        // === HAPUS DATA FILM ===
        public void hapusData(Scanner input) {
            if (judul.isEmpty()) return;

            tampilFilm();
            System.out.print("Nomor film yang ingin dihapus: ");
            int pilih = input.nextInt();
            input.nextLine();

            if (pilih >= 1 && pilih <= judul.size()) {
                int index = pilih - 1;
                judul.remove(index);
                genre.remove(index);
                durasi.remove(index);
                tanggal.remove(index);
                rating.remove(index); // FIX
                jumlahTayang.remove(index);
                jadwal.remove(index);
                saveData();
                System.out.println("Film berhasil dihapus.");
            }
        }


        
        // === MENAMBAHKAN PROMO ===
        public void tambahPromo(Scanner input){
            System.out.print("Masukkan promo: ");
            promoFilm = input.nextLine();
            System.out.println("Promo berhasil diperbarui");

        }

        // === MENAMPILKAN PROMO YANG TERSEDIA ===
        public void tampilPromo(){
            System.out.println("=== PROMO FILM ===");
            System.out.println(promoFilm);
        }


        // === EDIT DATA FILM ===
        public void editData(Scanner input) {
            if (judul.isEmpty()) return;

            tampilFilm();
            System.out.print("Nomor film yang ingin diedit: ");
            int index = input.nextInt() - 1;
            input.nextLine();

            if (index >= 0 && index < judul.size()) {
                System.out.print("Judul baru: ");
                String j = input.nextLine();
                if (!j.isEmpty()) judul.set(index, j);

                System.out.print("Genre baru: ");
                String g = input.nextLine();
                if (!g.isEmpty()) genre.set(index, g);

                System.out.print("Durasi baru: ");
                String d = input.nextLine();
                if (!d.isEmpty()) durasi.set(index, Integer.parseInt(d));

                System.out.print("Tanggal baru: ");
                String t = input.nextLine();
                if (!t.isEmpty()) tanggal.set(index, t);
                
                System.out.print("Rating baru: ");
                String r = input.nextLine();
                if (!r.isEmpty()) rating.set(index, Integer.parseInt(r));
                
                System.out.print("Jumlah tayang baru: ");
                String jt = input.nextLine();

                if (!jt.isEmpty()) {
                    int jumlah = Integer.parseInt(jt);
                    jumlahTayang.set(index, jumlah);

                    String semuaJadwal = "";

                    for (int i = 0; i < jumlah; i++) {
                        System.out.print("Jadwal ke-" + (i + 1) + ": ");
                        String ja = input.nextLine();

                        semuaJadwal += ja;

                        if (i < jumlah - 1) {
                            semuaJadwal += ", ";
                        }
                    }

                    jadwal.set(index, semuaJadwal);
                }


                saveData();
                System.out.println("Data berhasil diperbarui!");
            }
        }

        private void tukarData(int i, int j) {
            // Judul
            String tempJudul = judul.get(i);
            judul.set(i, judul.get(j));
            judul.set(j, tempJudul);

            // Genre
            String tempGenre = genre.get(i);
            genre.set(i, genre.get(j));
            genre.set(j, tempGenre);

            // Durasi
            int tempDurasi = durasi.get(i);
            durasi.set(i, durasi.get(j));
            durasi.set(j, tempDurasi);

            // Tanggal
            String tempTanggal = tanggal.get(i);
            tanggal.set(i, tanggal.get(j));
            tanggal.set(j, tempTanggal);

            // Rating
            int tempRating = rating.get(i);
            rating.set(i, rating.get(j));
            rating.set(j, tempRating);

            // Jumlah tayang
            int tempJT = jumlahTayang.get(i);
            jumlahTayang.set(i, jumlahTayang.get(j));
            jumlahTayang.set(j, tempJT);

            // Jadwal
            String tempJadwal = jadwal.get(i);
            jadwal.set(i, jadwal.get(j));
            jadwal.set(j, tempJadwal);
        }


        // === SORTING FILM MENGGUNAKAN SELECTION SORT ===
        public void sortFilm(Scanner input) {
            if (judul.isEmpty()) {
                System.out.println("Belum ada data film.");
                return;
            }

            System.out.println("\n=== SORTING FILM ===");
            System.out.println("1. Ascending (A - Z)");
            System.out.println("2. Descending (Z - A)");
            System.out.print("Pilih: ");
            int pilih = input.nextInt();
            input.nextLine();

            for (int i = 0; i < judul.size() - 1; i++) {
                int idx = i;

                for (int j = i + 1; j < judul.size(); j++) {
                    if (pilih == 1) {
                        // ASCENDING
                        if (judul.get(j).compareToIgnoreCase(judul.get(idx)) < 0) {
                            idx = j;
                        }
                    } else if (pilih == 2) {
                        // DESCENDING
                        if (judul.get(j).compareToIgnoreCase(judul.get(idx)) > 0) {
                            idx = j;
                        }
                    }
                }

                // Tukar semua data film (HARUS SERENTAK)
                tukarData(i, idx);
            }

            System.out.println("Data film berhasil diurutkan.");
            tampilFilm();
        }


        // === SAVE DATA KE data_film.txt ===
        public void saveData() {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
                for (int i = 0; i < judul.size(); i++) {
                    bw.write(judul.get(i) + "|" + genre.get(i) + "|" +
                             durasi.get(i) + "|" + tanggal.get(i) + "|" +
                             rating.get(i) + "|" + jumlahTayang.get(i) + "|" + jadwal.get(i));
                    bw.newLine();
                }
            } catch (IOException e) {
                System.out.println("Gagal menyimpan data.");
            }
        }

        // === LOAD DATA UNTUK MEMANGGIL DATA dari data_film.txt ===
        public void loadData() {
            File file = new File(FILE_PATH);
            if (!file.exists()) return;

            try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|");
                    if (data.length == 7) {
                        judul.add(data[0]);
                        genre.add(data[1]);
                        durasi.add(Integer.parseInt(data[2]));
                        tanggal.add(data[3]);
                        rating.add(Integer.parseInt(data[4]));
                        jumlahTayang.add(Integer.parseInt(data[5]));
                        jadwal.add((data[6]));
                    }
                }
            } catch (IOException e) {
                System.out.println("Gagal memuat data.");
            }
        }

        // === NAVIGASI KE MENU UTAMA 
        public static int menuNavigasi(Scanner input) {
            System.out.println("\n=== NAVIGASI ===");
            System.out.println("1. Kembali ke menu sebelumnya");
            System.out.println("2. Kembali ke menu utama");
            System.out.print("Pilih: ");
            int pilih = input.nextInt();
            input.nextLine();
            return pilih;
    }          


    }

    // ================= CLASS USER ===================
    public static class User {
        private Admin admin;
        private boolean[][] kursi = new boolean[4][5];
        private final String PESANAN_FILE = "pesanan.txt";
        private final int HARGA_TIKET = 50000;

        public User(Admin admin) {
            this.admin = admin;
        }

        public void lihatFilm() {
            admin.tampilFilm();
        }


        // === MENAMPILKAN KETERSEDIAN KURSI ===
        public void tampilKursi() {
            char baris = 'A';
            for (int i = 0; i < kursi.length; i++) {
                for (int j = 0; j < kursi[i].length; j++) {
                    System.out.print(baris + "" + (j + 1) + (kursi[i][j] ? "[X] " : "[ ] "));
                }
                baris++;
                System.out.println();
            }
        }

        // === PESAN TIKET (MEMASUKAN DATA HARGA TOTAL KE pesanan.txt)
        public void pesanTiket(Scanner input) {
            if (admin.judul.isEmpty()){
                System.out.println("Belum ada film yang tersedia");
                return;
            }
            admin.tampilFilm();
            System.out.print("Pilih film: ");
            int pilih = input.nextInt() - 1;
            input.nextLine();

            tampilKursi();
            System.out.print("Jumlah tiket: ");
            int jumlah = input.nextInt();
            input.nextLine();

            for (int i = 0; i < jumlah; i++) {
                System.out.print("Pilih kursi: ");
                String k = input.nextLine().toUpperCase();
                int r = k.charAt(0) - 'A';
                int c = Integer.parseInt(k.substring(1)) - 1;
                if (!kursi[r][c]) kursi[r][c] = true;
            }

            int total = jumlah * HARGA_TIKET;
            System.out.println("Total bayar: Rp " + total);


            try (BufferedWriter bw = new BufferedWriter(new FileWriter(PESANAN_FILE, true))) {
                bw.write(admin.judul.get(pilih) + "|" + jumlah + "|" + total);
                bw.newLine();
            } catch (IOException e) {
                System.out.println("Gagal simpan pesanan.");
            }
        }

        // === MENGAMBIL DATA DARI pesanan_file.txt ===
        public void lihatRiwayatPesanan() {
            File file = new File(PESANAN_FILE);
            if (!file.exists()) return;

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.out.println("Gagal baca riwayat.");
            }
        }
    }
}
