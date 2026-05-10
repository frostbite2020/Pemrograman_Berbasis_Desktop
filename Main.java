import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori;

    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Main {
    // Deklarasi variabel statis untuk menyimpan pesanan tanpa menggunakan array / loop
    static String nama1 = "", nama2 = "", nama3 = "", nama4 = "";
    static int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;
    static double harga1 = 0, harga2 = 0, harga3 = 0, harga4 = 0;
    static String kat1 = "", kat2 = "", kat3 = "", kat4 = "";
    static double subTotal1 = 0, subTotal2 = 0, subTotal3 = 0, subTotal4 = 0;
    
    static double totalPesanan = 0;
    static double diskonBogo = 0;
    static String itemBogo = "";
    static double diskon10Persen = 0;
    static double pajak = 0;
    static double biayaPelayanan = 20000;
    static double grandTotal = 0;

    public static void main(String[] args) {
        // Menginisialisasi array menu (minimal 4 makanan, 4 minuman)
        Menu[] menuArray = new Menu[8];
        menuArray[0] = new Menu("Nasi Goreng", 25000, "Makanan");
        menuArray[1] = new Menu("Nasi Padang", 30000, "Makanan");
        menuArray[2] = new Menu("Ayam Bakar", 35000, "Makanan");
        menuArray[3] = new Menu("Mie Goreng", 20000, "Makanan");
        menuArray[4] = new Menu("Es Teh", 5000, "Minuman");
        menuArray[5] = new Menu("Es Jeruk", 8000, "Minuman");
        menuArray[6] = new Menu("Kopi Susu", 10000, "Minuman");
        menuArray[7] = new Menu("Jus Mangga", 15000, "Minuman");

        tampilkanMenu(menuArray);
        
        Scanner scanner = new Scanner(System.in);
        menerimaPesanan(menuArray, scanner);
        
        menghitungTotal();
        mencetakStruk();
        
        scanner.close();
    }

    public static void tampilkanMenu(Menu[] menuArray) {
        System.out.println("\n===== DAFTAR MENU RESTORAN =====");
        System.out.println("--- Kategori: Makanan ---");
        // Mencetak kategori makanan tanpa perulangan
        if (menuArray[0].kategori.equalsIgnoreCase("Makanan")) System.out.println("- " + menuArray[0].nama + " \t(Rp " + menuArray[0].harga + ")");
        if (menuArray[1].kategori.equalsIgnoreCase("Makanan")) System.out.println("- " + menuArray[1].nama + " \t(Rp " + menuArray[1].harga + ")");
        if (menuArray[2].kategori.equalsIgnoreCase("Makanan")) System.out.println("- " + menuArray[2].nama + " \t(Rp " + menuArray[2].harga + ")");
        if (menuArray[3].kategori.equalsIgnoreCase("Makanan")) System.out.println("- " + menuArray[3].nama + " \t(Rp " + menuArray[3].harga + ")");
        if (menuArray[4].kategori.equalsIgnoreCase("Makanan")) System.out.println("- " + menuArray[4].nama + " \t(Rp " + menuArray[4].harga + ")");
        if (menuArray[5].kategori.equalsIgnoreCase("Makanan")) System.out.println("- " + menuArray[5].nama + " \t(Rp " + menuArray[5].harga + ")");
        if (menuArray[6].kategori.equalsIgnoreCase("Makanan")) System.out.println("- " + menuArray[6].nama + " \t(Rp " + menuArray[6].harga + ")");
        if (menuArray[7].kategori.equalsIgnoreCase("Makanan")) System.out.println("- " + menuArray[7].nama + " \t(Rp " + menuArray[7].harga + ")");
        
        System.out.println("\n--- Kategori: Minuman ---");
        // Mencetak kategori minuman tanpa perulangan
        if (menuArray[0].kategori.equalsIgnoreCase("Minuman")) System.out.println("- " + menuArray[0].nama + " \t(Rp " + menuArray[0].harga + ")");
        if (menuArray[1].kategori.equalsIgnoreCase("Minuman")) System.out.println("- " + menuArray[1].nama + " \t(Rp " + menuArray[1].harga + ")");
        if (menuArray[2].kategori.equalsIgnoreCase("Minuman")) System.out.println("- " + menuArray[2].nama + " \t(Rp " + menuArray[2].harga + ")");
        if (menuArray[3].kategori.equalsIgnoreCase("Minuman")) System.out.println("- " + menuArray[3].nama + " \t(Rp " + menuArray[3].harga + ")");
        if (menuArray[4].kategori.equalsIgnoreCase("Minuman")) System.out.println("- " + menuArray[4].nama + " \t(Rp " + menuArray[4].harga + ")");
        if (menuArray[5].kategori.equalsIgnoreCase("Minuman")) System.out.println("- " + menuArray[5].nama + " \t(Rp " + menuArray[5].harga + ")");
        if (menuArray[6].kategori.equalsIgnoreCase("Minuman")) System.out.println("- " + menuArray[6].nama + " \t(Rp " + menuArray[6].harga + ")");
        if (menuArray[7].kategori.equalsIgnoreCase("Minuman")) System.out.println("- " + menuArray[7].nama + " \t(Rp " + menuArray[7].harga + ")");
    }

    public static void menerimaPesanan(Menu[] menuArray, Scanner scanner) {
        System.out.println("\n===== PEMESANAN =====");
        System.out.println("Masukkan pesanan Anda (Maksimal 4 menu).");
        System.out.println("Format: Nama Menu = Jumlah (Contoh: Nasi Padang = 2)");
        System.out.println("Tekan Enter tanpa mengetik apa-apa jika sudah selesai sebelum 4 menu.");
        
        // Pesanan 1
        System.out.print("Pesanan 1: ");
        String input1 = scanner.nextLine();
        if (!input1.isEmpty()) {
            boolean ok1 = parseInput(1, input1, menuArray);
            if (!ok1) {
                System.out.println("Input tidak valid. Silakan coba lagi untuk Pesanan 1.");
                System.out.print("Pesanan 1 (Ulang): ");
                input1 = scanner.nextLine();
                if (!input1.isEmpty()) parseInput(1, input1, menuArray);
            }

            // Pesanan 2
            System.out.print("Pesanan 2: ");
            String input2 = scanner.nextLine();
            if (!input2.isEmpty()) {
                boolean ok2 = parseInput(2, input2, menuArray);
                if (!ok2) {
                    System.out.println("Input tidak valid. Silakan coba lagi untuk Pesanan 2.");
                    System.out.print("Pesanan 2 (Ulang): ");
                    input2 = scanner.nextLine();
                    if (!input2.isEmpty()) parseInput(2, input2, menuArray);
                }

                // Pesanan 3
                System.out.print("Pesanan 3: ");
                String input3 = scanner.nextLine();
                if (!input3.isEmpty()) {
                    boolean ok3 = parseInput(3, input3, menuArray);
                    if (!ok3) {
                        System.out.println("Input tidak valid. Silakan coba lagi untuk Pesanan 3.");
                        System.out.print("Pesanan 3 (Ulang): ");
                        input3 = scanner.nextLine();
                        if (!input3.isEmpty()) parseInput(3, input3, menuArray);
                    }

                    // Pesanan 4
                    System.out.print("Pesanan 4: ");
                    String input4 = scanner.nextLine();
                    if (!input4.isEmpty()) {
                        boolean ok4 = parseInput(4, input4, menuArray);
                        if (!ok4) {
                            System.out.println("Input tidak valid. Silakan coba lagi untuk Pesanan 4.");
                            System.out.print("Pesanan 4 (Ulang): ");
                            input4 = scanner.nextLine();
                            if (!input4.isEmpty()) parseInput(4, input4, menuArray);
                        }
                    }
                }
            }
        }
    }
    
    public static boolean parseInput(int index, String input, Menu[] menuArray) {
        String[] parts = input.split("=");
        if (parts.length == 2) {
            String nama = parts[0].trim();
            int qty;
            try {
                qty = Integer.parseInt(parts[1].trim());
            } catch (NumberFormatException e) {
                System.out.println("Jumlah harus berupa angka!");
                return false;
            }
            
            Menu m = cariMenu(menuArray, nama);
            if (m != null) {
                switch(index) {
                    case 1:
                        nama1 = m.nama; qty1 = qty; harga1 = m.harga; kat1 = m.kategori;
                        break;
                    case 2:
                        nama2 = m.nama; qty2 = qty; harga2 = m.harga; kat2 = m.kategori;
                        break;
                    case 3:
                        nama3 = m.nama; qty3 = qty; harga3 = m.harga; kat3 = m.kategori;
                        break;
                    case 4:
                        nama4 = m.nama; qty4 = qty; harga4 = m.harga; kat4 = m.kategori;
                        break;
                }
                return true;
            } else {
                System.out.println("Menu '" + nama + "' tidak ditemukan di daftar!");
                return false;
            }
        } else {
            System.out.println("Format pesanan salah! Harus 'Nama Menu = Jumlah'");
            return false;
        }
    }

    public static Menu cariMenu(Menu[] menuArray, String nama) {
        // Pencarian sekuensial menggunakan if-else if (tanpa pengulangan)
        if (nama.equalsIgnoreCase(menuArray[0].nama)) return menuArray[0];
        else if (nama.equalsIgnoreCase(menuArray[1].nama)) return menuArray[1];
        else if (nama.equalsIgnoreCase(menuArray[2].nama)) return menuArray[2];
        else if (nama.equalsIgnoreCase(menuArray[3].nama)) return menuArray[3];
        else if (nama.equalsIgnoreCase(menuArray[4].nama)) return menuArray[4];
        else if (nama.equalsIgnoreCase(menuArray[5].nama)) return menuArray[5];
        else if (nama.equalsIgnoreCase(menuArray[6].nama)) return menuArray[6];
        else if (nama.equalsIgnoreCase(menuArray[7].nama)) return menuArray[7];
        
        return null;
    }

    public static void menghitungTotal() {
        subTotal1 = harga1 * qty1;
        subTotal2 = harga2 * qty2;
        subTotal3 = harga3 * qty3;
        subTotal4 = harga4 * qty4;
        
        totalPesanan = subTotal1 + subTotal2 + subTotal3 + subTotal4;
        
        // Skenario struktur keputusan if-else if untuk promo
        if (totalPesanan > 100000) {
            diskon10Persen = totalPesanan * 0.1; // Diskon 10%
        } else if (totalPesanan > 50000) {
            // Nested if untuk promo Beli 1 Gratis 1 Minuman
            if (kat1.equalsIgnoreCase("Minuman") && qty1 >= 1 && diskonBogo == 0) {
                diskonBogo = harga1;
                itemBogo = nama1;
            } else if (kat2.equalsIgnoreCase("Minuman") && qty2 >= 1 && diskonBogo == 0) {
                diskonBogo = harga2;
                itemBogo = nama2;
            } else if (kat3.equalsIgnoreCase("Minuman") && qty3 >= 1 && diskonBogo == 0) {
                diskonBogo = harga3;
                itemBogo = nama3;
            } else if (kat4.equalsIgnoreCase("Minuman") && qty4 >= 1 && diskonBogo == 0) {
                diskonBogo = harga4;
                itemBogo = nama4;
            }
        }
        
        double totalSetelahDiskon = totalPesanan - diskonBogo - diskon10Persen;
        
        pajak = totalSetelahDiskon * 0.1;
        
        grandTotal = totalSetelahDiskon + pajak + biayaPelayanan;
    }

    public static void mencetakStruk() {
        System.out.println("\n================ STRUK PESANAN ================");
        if (qty1 > 0) System.out.println(nama1 + "\t\tx " + qty1 + " @ Rp " + harga1 + "\t= Rp " + subTotal1);
        if (qty2 > 0) System.out.println(nama2 + "\t\tx " + qty2 + " @ Rp " + harga2 + "\t= Rp " + subTotal2);
        if (qty3 > 0) System.out.println(nama3 + "\t\tx " + qty3 + " @ Rp " + harga3 + "\t= Rp " + subTotal3);
        if (qty4 > 0) System.out.println(nama4 + "\t\tx " + qty4 + " @ Rp " + harga4 + "\t= Rp " + subTotal4);
        
        System.out.println("-----------------------------------------------");
        System.out.println("Total Pesanan\t\t\t\t= Rp " + totalPesanan);
        
        if (diskonBogo > 0) {
            System.out.println("Promo Beli 1 Gratis 1 (" + itemBogo + ")\t= -Rp " + diskonBogo);
        }
        if (diskon10Persen > 0) {
            System.out.println("Diskon 10%\t\t\t\t= -Rp " + diskon10Persen);
        }
        
        double totalSetelahDiskon = totalPesanan - diskonBogo - diskon10Persen;
        if (diskonBogo > 0 || diskon10Persen > 0) {
            System.out.println("Total Setelah Diskon\t\t\t= Rp " + totalSetelahDiskon);
        }
        
        System.out.println("Pajak 10%\t\t\t\t= Rp " + pajak);
        System.out.println("Biaya Pelayanan\t\t\t\t= Rp " + biayaPelayanan);
        System.out.println("-----------------------------------------------");
        System.out.println("GRAND TOTAL\t\t\t\t= Rp " + grandTotal);
        System.out.println("===============================================");
    }
}
