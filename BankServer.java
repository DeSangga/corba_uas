import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import BankApp.Account;
import BankApp.AccountHelper;

public class BankServer {
    public static void main(String args[]) {
        try {
        System.out.println("==============================================");
        System.out.println("   SERVER BANK SYSTEM - STARTED");
        System.out.println("   Nama: I Gede Sangga Buana Putra");
        System.out.println("   NIM : 2205551130");
        System.out.println("==============================================");

            // 1. Inisialisasi ORB
            ORB orb = ORB.init(args, null);

            // 2. Dapatkan referensi ke RootPOA dan aktifkan POAManager
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            // 3. Buat instance servant (implementasi logika)
            AccountImpl accountImpl = new AccountImpl();

            // 4. Dapatkan referensi objek dari servant
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(accountImpl);
            Account href = AccountHelper.narrow(ref);

            // 5. Dapatkan referensi ke Naming Service (tnameserv)
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // 6. Bind (daftarkan) objek dengan nama "BankService"
            String name = "BankService";
            NameComponent path[] = ncRef.to_name(name);
            ncRef.rebind(path, href);

            System.out.println("Bank Server siap dan menunggu koneksi...");

            // 7. Tunggu panggilan dari client
            orb.run();
        } catch (Exception e) {
            System.err.println("EROR: " + e);
            e.printStackTrace(System.out);
        }
    }
}