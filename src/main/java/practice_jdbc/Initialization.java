package practice_jdbc;
import java.sql.*;

public class Initialization {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/exemple_test_in_sql";
        String user = "practice_jdbc_user";
        String password = "1234";

        try{
            Connection con = DriverManager.getConnection(url,user,password);
            Statement st = con.createStatement();
            ResultSet rs =  st.executeQuery("SELECT * FROM some_random_table");
            
            while (rs.next()) {
                System.out.println("In id:" + rs.getInt("id") +" ,we have "+ rs.getString("name")+".");
            }
            rs.close();
            st.close();
            con.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    
}