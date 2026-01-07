import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import BankApp.Account;
import BankApp.AccountHelper;
import java.util.Scanner;

public class BankClient {
    public static void main(String args[]) {
        try {
            // 1. Inisialisasi CORBA (Standard)
            ORB orb = ORB.init(args, null);
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            
            // 2. Cari Object "BankService"
            String name = "BankService";
            Account accountImpl = AccountHelper.narrow(ncRef.resolve_str(name));

            // --- TAMPILAN IDENTITAS ---
            System.out.println("\n*********************************************");
            System.out.println("* APLIKASI BANK CLIENT-SERVER                 *");
            System.out.println("* Dibuat Oleh:                                *");
            System.out.println("* NAMA : I Gede Sangga Buana Putra            *");
            System.out.println("* NIM  : 2205551130                           *");
            System.out.println("*********************************************\n");

            Scanner sc = new Scanner(System.in);
            boolean isRunning = true;

            // 3. Loop Menu Utama
            while (isRunning) {
                System.out.println("\n=== MENU PILIHAN ===");
                System.out.println("1. Deposit (Setor Tunai)");
                System.out.println("2. Lihat Saldo");
                System.out.println("3. Penarikan Tunai");
                System.out.println("4. Keluar");
                System.out.print("Pilih menu (1-4): ");
                
                int pilihan = sc.nextInt();
                System.out.println("-------------------------");

                switch (pilihan) {
                    case 1:
                        System.out.print("Masukkan jumlah deposit: Rp ");
                        float dep = sc.nextFloat();
                        accountImpl.deposit(dep);
                        // Kita panggil cek saldo sebentar untuk konfirmasi
                        System.out.println("-> Sukses! Saldo terbaru: Rp " + accountImpl.checkBalance());
                        break;

                    case 2:
                        float saldo = accountImpl.checkBalance();
                        System.out.println("-> Saldo Anda saat ini: Rp " + saldo);
                        break;

                    case 3:
                        System.out.print("Masukkan jumlah penarikan: Rp ");
                        float with = sc.nextFloat();
                        String result = accountImpl.withdraw(with);
                        System.out.println("-> Status Transaksi: " + result);
                        System.out.println("-> Sisa Saldo: Rp " + accountImpl.checkBalance());
                        break;

                    case 4:
                        System.out.println("Terima kasih telah menggunakan layanan kami.");
                        isRunning = false; // Menghentikan loop
                        break;

                    default:
                        System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                }
            }

        } catch (Exception e) {
            System.out.println("ERROR Client: " + e);
            e.printStackTrace();
        }
    }
}