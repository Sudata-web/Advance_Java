import java.sql.*;
import java.util.Scanner;

class updatejdbc {
    private static final String url = "jdbc:mysql://localhost:3306/STUDENTINFORMATION";
    private static final String username = "root";
    private static final String password = "RAJA0101";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // load Driver class
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Enter the roll number to update: ");
        int roll = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.println("Enter the new name: ");
        String name = sc.nextLine();

        System.out.println("Enter the new age: ");
        int age = sc.nextInt();

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            String query = "UPDATE StudentInfo SET name = ?, age = ? WHERE roll = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, roll);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Data updated successfully!");
            } else {
                System.out.println("Update failed! Roll number not found.");
            }

            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
