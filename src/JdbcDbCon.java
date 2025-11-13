import java.sql.*;
public class JdbcDbCon
{
    public static void main(String[] args) 
    {
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String username = "jyothishr";
        String password = "8247695501";
        Connection dbcon = null;
        Statement statement = null;
        ResultSet resSet = null;
     try
    {
        dbcon = DriverManager.getConnection(url, username, password);
        dbcon.setAutoCommit(true);
        System.out.println("Connected to database successfully..!\n*************************************");
         statement = dbcon.createStatement();
        // boolean drop = statement.execute("drop table student");
        // boolean trunc = statement.execute("truncate table student");
        // boolean b = statement.execute("CREATE TABLE student(id INT, name varchar(20), gender varchar(10))");
        // int res = statement.executeUpdate("alter table student add primary key(id)");
        // String insert = "insert into student (id,name,gender) " + " values(101, 'Jyothish', 'Male')";
        // int rowsAffected = statement.executeUpdate(insert);
        // System.out.println(rowsAffected+" records are inserted");
        // statement.addBatch("INSERT INTO student values(101,'jyothish','male')");
        // statement.addBatch("INSERT INTO student values(102,'Maithri','Female')");
        //statement.addBatch("INSERT INTO student values(104,'venky','male')");
        // statement.addBatch("UPDATE student SET name='Jyothish R' where id=101");
        // statement.addBatch("UPDATE student SET name='Apple' where id=100");
         statement.executeBatch();
       // statement.setMaxRows(5);
        resSet = statement.executeQuery("select * from student order by id desc");
        System.out.println("Fetching the records from the Database");    
        System.out.println("_______________________________________");
        //System.out.println("id      name            age");
        while(resSet.next())
        {
            System.out.println(resSet.getInt("id")+"    "+resSet.getString(2)+"           "+resSet.getString(3));
        }
        dbcon.close();
        statement.close();
    }
    catch(SQLException e)
    {
        System.out.println(e);
    } 
    }
}
 