import java.sql.*;
import java.sql.DriverManager;
import java.sql.Statement;

public class Updaters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system" , "Oracle@8anime");
			System.out.println("connnected");
			Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
			ResultSet rs= st.executeQuery("select id,name from student1");
			rs.absolute(2);
			rs.updateString("name", "sita");
			rs.updateRow();
			
//			rs.beforeFirst();
//			rs.moveToInsertRow();
//			rs.updateInt("id", 11);
//			rs.updateString("name", "friend");
//			rs.insertRow();
//			
//			rs.absolute(4);
//			rs.deleteRow();
//			
			while(rs.next()) {
				int r = rs.getInt("id");
				if(r==2) {
					rs.updateString("name", "deep");
					rs.updateRow();
				}
			}
			
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		

	}

}
