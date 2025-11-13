import java.sql.*;
public class JdbcPostgresConn
{
    public static void main(String[] args) 
    {
        String url = "jdbc:postgresql://localhost:5432/jdbcdemo";
        String username = "postgres";
        String password = "9550182476";
     try
    {
        Connection dbcon = DriverManager.getConnection(url, username, password);
        System.out.println("Connected to database successfully..!\n");
        Statement statement = dbcon.createStatement();
    
        // String sql = "insert into stu values(102)";
        String trunc = "truncate table stu";
        int res = statement.executeUpdate(trunc);
        // System.out.println(res+" record(s) are inserted");

        ResultSet resSet = statement.executeQuery("select * from stu");

        System.out.println("Fetching the records from the Database");
        System.out.println("__________________________________________");
        while(resSet.next())
        {
            System.out.println(resSet.getInt("id"));
        }
        dbcon.close();
    }
    catch(SQLException e)
    {
        System.out.println(e);
    } 
    }
}
