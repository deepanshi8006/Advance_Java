import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class preparestjava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system" , "Oracle@8anime");
			System.out.println("connnected");
			con.setAutoCommit(false);
			String query3="insert into student1 values(?,?)";
			PreparedStatement pst3= con.prepareStatement(query3);
			pst3.setInt(1, 2);
			pst3.setString(2, "rahul");
			pst3.executeUpdate();
			String query = "update student1 set name=? where id=?";
			PreparedStatement pst= con.prepareStatement(query);
			Scanner sc= new Scanner(System.in);
			pst.setString(1, sc.next());
			pst.setInt(2,1);
			pst.executeUpdate();
			
			String query2 = "Delete From student1 Where id=?";
				PreparedStatement pst2 = con.prepareStatement(query2);
				pst2.setInt(1,4);
				pst2.executeUpdate();
				
			String query4 = "Select * from student1";
				PreparedStatement pst4 = con.prepareStatement(query4);
				ResultSet rs= pst4.executeQuery();
				while(rs.next()) {
					System.out.println(rs.getInt(1)+ " " + rs.getString("name"));
				}
			con.commit(); 
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}
