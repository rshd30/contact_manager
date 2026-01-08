public class Main {
    public static void main(String[] args) {
        ContactDAO dao = new ContactDAO();

        // Tambah kontak baru
        Contact budi = new Contact("Budi", "08123456789", "budi@gmail.com", "Yogyakarta");
        dao.insertContact(budi);

        // Ambil semua kontak
        for (Contact c : dao.getAllContacts()) {
            System.out.println(c.getId() + " | " + c.getNama() + " | " + c.getNomor() + " | " + c.getEmail() + " | " + c.getAlamat());
        }
    }
}