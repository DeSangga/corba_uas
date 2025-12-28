import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import BankApp.Account;
import BankApp.AccountHelper;
import java.util.Scanner;

public class BankClient {
    public static void main(String args[]) {
        try {
            // 1. Inisialisasi ORB
            ORB orb = ORB.init(args, null);

            // 2. Dapatkan referensi ke Naming Service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // 3. Cari objek dengan nama "BankService" di jaringan
            String name = "BankService";
            Account accountImpl = AccountHelper.narrow(ncRef.resolve_str(name));

            System.out.println("Terhubung ke Server Bank via CORBA.");
            System.out.println("-----------------------------------");

            // Interaksi Sederhana
            Scanner sc = new Scanner(System.in);
            
            // Tes Deposit
            System.out.print("Masukkan jumlah deposit: ");
            float dep = sc.nextFloat();
            accountImpl.deposit(dep);
            
            // Tes Cek Saldo
            System.out.println("Saldo saat ini (dari server): " + accountImpl.checkBalance());
            
            // Tes Penarikan
            System.out.print("Masukkan jumlah penarikan: ");
            float with = sc.nextFloat();
            String result = accountImpl.withdraw(with);
            System.out.println("Status Penarikan: " + result);
            
            System.out.println("Saldo akhir: " + accountImpl.checkBalance());

        } catch (Exception e) {
            System.out.println("EROR Client: " + e);
            e.printStackTrace();
        }
    }
}