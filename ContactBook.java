import java.sql.*;
import java.util.Scanner;

public class ContactBook {

    // MySQL connection details
    static final String URL = "jdbc:mysql://localhost:3306/contactbook";
    static final String USER = "root";
    static final String PASS = "Manibala@0707"; // change this to your MySQL root password

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Contact Book ---");
            System.out.println("1. Add Contact");
            System.out.println("2. List Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Edit Contact");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addContact(sc);
                    break;
                case 2:
                    listContacts();
                    break;
                case 3:
                    searchContact(sc);
                    break;
                case 4:
                    editContact(sc);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // Add a new contact
    static void addContact(Scanner sc) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Phone: ");
            String phone = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();

            String sql = "INSERT INTO contacts(name, phone, email) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);

            ps.executeUpdate();
            System.out.println("Contact added successfully!");

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // List all contacts
    static void listContacts() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM contacts");

            System.out.println("\nID | Name | Phone | Email");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("phone") + " | " +
                        rs.getString("email")
                );
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search contact by name or phone
    static void searchContact(Scanner sc) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            System.out.print("Enter name or phone to search: ");
            String keyword = sc.nextLine();

            String sql = "SELECT * FROM contacts WHERE name LIKE ? OR phone LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;
            System.out.println("\nID | Name | Phone | Email");
            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("phone") + " | " +
                        rs.getString("email")
                );
            }
            if (!found) {
                System.out.println("No contacts found!");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Edit an existing contact
    static void editContact(Scanner sc) {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);

        System.out.print("Enter name or phone of contact to edit: ");
        String keyword = sc.nextLine();

        String searchSql = "SELECT * FROM contacts WHERE name LIKE ? OR phone LIKE ?";
        PreparedStatement searchPs = con.prepareStatement(searchSql);
        searchPs.setString(1, "%" + keyword + "%");
        searchPs.setString(2, "%" + keyword + "%");

        ResultSet rs = searchPs.executeQuery();

        if (!rs.next()) {
            System.out.println("No contact found with this name/phone!");
            con.close();
            return;
        }

        int id = rs.getInt("id");
        String currentName = rs.getString("name");
        String currentPhone = rs.getString("phone");
        String currentEmail = rs.getString("email");

        System.out.println("Current Name: " + currentName);
        System.out.println("Current Phone: " + currentPhone);
        System.out.println("Current Email: " + currentEmail);

        System.out.print("Enter new Name (press Enter to keep current): ");
        String name = sc.nextLine();
        if (name.isEmpty()) name = currentName; // keep old value

        System.out.print("Enter new Phone (press Enter to keep current): ");
        String phone = sc.nextLine();
        if (phone.isEmpty()) phone = currentPhone;

        System.out.print("Enter new Email (press Enter to keep current): ");
        String email = sc.nextLine();
        if (email.isEmpty()) email = currentEmail;

        String updateSql = "UPDATE contacts SET name=?, phone=?, email=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(updateSql);
        ps.setString(1, name);
        ps.setString(2, phone);
        ps.setString(3, email);
        ps.setInt(4, id);

        ps.executeUpdate();
        System.out.println("Contact updated successfully!");

        con.close();
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

}
