import java.sql.*;

public class readjdbc {
    private static final String url = "jdbc:mysql://localhost:3306/STUDENTINFORMATION";
    private static final String username = "root";
    private static final String password = "RAJA0101";

    public static void main(String[] args) {
        // load Driver class
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            String query = "SELECT * FROM StudentInfo";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("These are my all Data");
            System.out.println("Roll\tName\t\tAge");

            while (rs.next()) {
                int roll = rs.getInt("roll");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                System.out.println(roll + "\t" + name + "\t\t" + age);
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

