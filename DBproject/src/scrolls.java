import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class scrolls {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system" , "Oracle@8anime");
			System.out.println("connnected");
			Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			ResultSet rs= st.executeQuery("Select * from student1");
			
			while(rs.next()){
				System.out.println(rs.getInt(1) + " " + rs.getString(2));
			}
			System.out.println("-----backward------");
			rs.afterLast();
			while(rs.previous()){
				System.out.println(rs.getInt(1) + " " + rs.getString(2));
			}
			
			rs.absolute(5);
			System.out.println("name at 5th row= "+ rs.getString("name"));
		}catch(Exception e){
			e.printStackTrace();
		}

	}

}
