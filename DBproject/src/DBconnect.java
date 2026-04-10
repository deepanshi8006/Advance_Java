import java.sql.*;
public class DBconnect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system" , "Oracle@8anime");
			System.out.println("connnected");
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}
