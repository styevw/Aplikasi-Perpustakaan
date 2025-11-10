import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class KoneksiDatabase {
  
    private static final String DB_URL = "jdbc:mysql://localhost:3306/db_perpustakaan";
    private static final String DB_USER = "root"; 
    private static final String DB_PASS = "";     

    public static Connection connect() {
        Connection conn = null;
        try {
      
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
       
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            System.out.println("Koneksi ke MySQL (XAMPP) berhasil.");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Koneksi Database Gagal: " + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, 
                "Driver MySQL Connector/J tidak ditemukan!", 
                "Driver Error", 
                JOptionPane.ERROR_MESSAGE);
        }
        return conn;
    }
}