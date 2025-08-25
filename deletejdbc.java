import java.sql.*;
import java.util.Scanner;
public class deletejdbc {
    private static final  String url="jdbc:mysql://localhost:3306/STUDENTINFORMATION";
    private static final  String username="root";
    private static  final String password="RAJA0101";


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //load Driver class
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
            //  e.printStackTrace();
        }
        System.out.println("Enter the roll Number for delete ");
        int roll =sc.nextInt();
//        sc.nextLine();
//        System.out.println("Enter the name");
//        String name=sc.nextLine();
//        System.out.println(" Enter the age ");
//        int age =sc.nextInt();

        try{
            Connection con = DriverManager.getConnection(url,username,password);
            String query="DELETE FROM StudentInfo where roll = ? ";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,roll);
//            ps.setString(2,name);
//            ps.setInt(3,age);

            int rowsAffect=ps.executeUpdate();

            if(rowsAffect > 0){
                System.out.println("Data  deleted successfully");

            }
            else{
                System.out.println("delete  failed");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }


    }
}

