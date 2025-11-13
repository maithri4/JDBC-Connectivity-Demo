import java.sql.*;
import java.util.Scanner;
public class PreparedStatementExample 
{
    public static void main(String[] args) throws SQLException
    {
        Scanner sd=new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String user = "jyothishr";
        String password = "8247695501";

        Connection conn = DriverManager.getConnection(url, user, password);
        System.out.println("Connected to MySQL Database(jdbc) succesfully..!!");
        PreparedStatement stmnt = null;
        String sql = "SELECT * FROM student where id=? AND gender=?";
        stmnt =  conn.prepareStatement(sql);
        // System.out.println("Enter the id of the record which u want:");
        // int id = sd.nextInt();
        stmnt.setInt(1, 101);
        stmnt.setString(2, "male");
        ResultSet res = stmnt.executeQuery();
        System.out.println("Fetching The Records From The Database:");
        System.out.println("---------------------------------------");
        while(res.next())
        {
            System.out.println("ID: "+res.getInt(1)+"    "+"Name: "+res.getString(2)+"         "+"Gender: "+res.getString(3));
        }
        stmnt.close();
        res.close();
    }

}
