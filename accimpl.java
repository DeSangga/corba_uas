import BankApp.AccountPOA;
import java.sql.*;

class AccountImpl extends AccountPOA {
    // Konfigurasi Database
    private final String DB_URL = "jdbc:mysql://localhost:3306/bank_db"; 
    private final String USER = "root"; // Sesuaikan user DB Anda
    private final String PASS = "";     // Sesuaikan password DB Anda

    public AccountImpl() {
        super();
        // Load Driver MySQL (Opsional di JDBC baru, tapi baik untuk kompatibilitas lama)
        try { Class.forName("com.mysql.cj.jdbc.Driver"); } catch (Exception e) {}
    }

    // Helper method untuk koneksi
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    @Override
    public float checkBalance() {
        float bal = 0;
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
             
            // Query ambil saldo ID 1
            ResultSet rs = stmt.executeQuery("SELECT balance FROM accounts WHERE id=1");
            if (rs.next()) {
                bal = rs.getFloat("balance");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bal;
    }

    @Override
    public void deposit(float amount) {
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE id=1")) {
            
            pstmt.setFloat(1, amount);
            pstmt.executeUpdate();
            System.out.println("Deposit Database Berhasil: " + amount);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String withdraw(float amount) {
        float currentBal = checkBalance();
        if (amount > currentBal) {
            return "Gagal: Saldo Database tidak cukup.";
        }

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE id=1")) {
            
            pstmt.setFloat(1, amount);
            pstmt.executeUpdate();
            System.out.println("Penarikan Database Berhasil: " + amount);
            return "Sukses.";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error Database.";
        }
    }
}