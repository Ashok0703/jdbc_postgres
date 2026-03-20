/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jdbcconnectivity;
import java.sql.*;

/**
 *
 * @author D E L L
 */
public class JDBCconnectivity {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException {
        commit_demo2();
       // commit_demo();
        //callfunction_table();
        //callfunction_column();
       // callfunction_row();
        //delete();
       //readrecords();
        //insert();
    }
    public static void readrecords(){
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        String qry="select * from exercise";
        Statement st;
        ResultSet rs;
        try{
            conn=DriverManager.getConnection(url,username,pass);
            st=conn.createStatement();
            rs=st.executeQuery(qry);
            while(rs.next()){
                System.out.println("ID : "+rs.getInt(1));
                System.out.println("NAME : "+rs.getString(2));
                System.out.println("GPA : "+rs.getFloat(3));
            }
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void insert(){
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        String name="latha";
        float gpa=(float) 9.0;
        String qry="insert into exercise(name,gpa) values(?,?);";
        PreparedStatement st;
        ResultSet rs;
        try{
            conn=DriverManager.getConnection(url,username,pass);
            st=conn.prepareStatement(qry);
            st.setString(1,name);
            st.setFloat(2, gpa);
            int n=st.executeUpdate();
            System.out.println("No of rows inserted"+n);
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
        
    }
    public static void delete(){
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        int id=5;
        
        String qry="DELETE FROM exercise WHERE id=? ;";
        PreparedStatement st;
        ResultSet rs;
        try{
            conn=DriverManager.getConnection(url,username,pass);
            st=conn.prepareStatement(qry);
            st.setInt(1, id);
            int n=st.executeUpdate();
            System.out.println("No of rows deleted"+n);
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
        
    }
    public static void callfunction_table(){
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        String qry="select * from get_details()";
        Statement st;
        ResultSet rs;
        try{
            conn=DriverManager.getConnection(url,username,pass);
            st=conn.createStatement();
            rs=st.executeQuery(qry);
            while(rs.next()){
                System.out.println("ID : "+rs.getInt(1));
                System.out.println("NAME : "+rs.getString(2));
                System.out.println("GPA : "+rs.getFloat(3));
            }
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void callfunction_row(){
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        String qry="select * from get_details()";
        Statement st;
        ResultSet rs;
        try{
            conn=DriverManager.getConnection(url,username,pass);
            st=conn.createStatement();
            rs=st.executeQuery(qry);
            if(rs.next()){
                System.out.println("ID : "+rs.getInt(1));
                System.out.println("NAME : "+rs.getString(2));
                System.out.println("GPA : "+rs.getFloat(3));
            }
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
   
    public static void callfunction_column(){
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        String qry="select getnamebyid(?)as name;";
        PreparedStatement st;
        ResultSet rs;
        try{
            conn=DriverManager.getConnection(url,username,pass);
            st=conn.prepareStatement(qry);
            st.setInt(1, 1);
            rs=st.executeQuery();
            if(rs.next()){
               System.out.print(rs.getString("name"));
            }
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void commit_demo(){
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        String qry1="update exercise set gpa=6 where id=1;";
        String qry2="updte exercise set gpa=6 where id=2;";
        Statement st;
        ResultSet rs;
        try{
            conn=DriverManager.getConnection(url,username,pass);
            conn.setAutoCommit(false);
            st=conn.createStatement();
            int r1=st.executeUpdate(qry1);
            int r2=st.executeUpdate(qry2);
            System.out.println(r1);
            System.out.println(r2);
            if(r1<1 && r2<1){
                conn.rollback();
                System.out.print("roll backed");
            }
            conn.commit();
            conn.close();
            
            
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void batch_demo(){
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        String qry1="update exercise set gpa=5 where id=1;";
        String qry2="update exercise set gpa=5 where id=2;";
        String qry3="update exercise set gpa=5 where id=3;";
         String qry4="update exercise set gpa=5 where id=4;";
        Statement st;
        ResultSet rs;
        try{
            conn=DriverManager.getConnection(url,username,pass);
            conn.setAutoCommit(false);
            st=conn.createStatement();
            st.addBatch(qry1);
            st.addBatch(qry2);
            st.addBatch(qry3);
            st.addBatch(qry4);
            int r[]=st.executeBatch();
            for(int i:r){
                if(i>0){
                    conn.rollback();
                }
                else{
                   // conn.rollback();
            }
                conn.commit();
            conn.close();
            }
            
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void commit_demo2() throws SQLException{
        Connection conn;
        String url="jdbc:postgresql://localhost:5432/jdbcconnectivity";
        String username="postgres";
        String pass="postgresql";
        conn=DriverManager.getConnection(url,username,pass);
        String qry1="insert into exercise (id,name,gpa)values (8,'dhamu',9.9)";
        String qry2="insert into exercise (id,name,gpa)values (1,'dhamu',9.9)";
        Statement st;
        ResultSet rs;
        Savepoint sp=null;
        try{
           
            conn.setAutoCommit(false);
            st=conn.createStatement();
            int r1=st.executeUpdate(qry1);
            sp=conn.setSavepoint();
            int r2=st.executeUpdate(qry2);
            System.out.println(r1);
            System.out.println(r2);
            conn.commit();
            conn.close();
        
        }
        catch(Exception e){
            conn.rollback(sp);
            System.out.print("Transaction after roo back");
            conn.commit();
        }
    }

}
