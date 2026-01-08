import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ContactDAO {

    // tambah data
    public void insertContact(Contact c) {
        String sql = "INSERT INTO contacts (nama, nomor, email, alamat) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNama());
            ps.setString(2, c.getNomor());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getAlamat());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal insert data");
            e.printStackTrace();
        }
    }

    // ambil semua data
    public ArrayList<Contact> getAllContacts() {
        ArrayList<Contact> list = new ArrayList<>();
        String sql = "SELECT * FROM contacts";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Contact c = new Contact(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("nomor"),
                        rs.getString("email"),
                        rs.getString("alamat")
                );
                list.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data");
            e.printStackTrace();
        }

        return list;
    }

    // update data
    public void updateContact(Contact c) {
        String sql = "UPDATE contacts SET nama=?, nomor=?, email=?, alamat=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNama());
            ps.setString(2, c.getNomor());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getAlamat());
            ps.setInt(5, c.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal update data");
            e.printStackTrace();
        }
    }

    // hapus data
    public void deleteContact(int id) {
        String sql = "DELETE FROM contacts WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal hapus data");
            e.printStackTrace();
        }
    }
}
  