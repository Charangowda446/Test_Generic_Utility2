package Tasks;

import java.sql.ResultSet;

import com.generic.databaseUtility.DataBaseUtility;


public class DataBaseExecution {

	public static void main(String[] args) throws Throwable  {
		
		DataBaseUtility db = new DataBaseUtility();
		db.getDbconnection();
		
//		ResultSet res = db.ExecuteQuery("select * from student");
//		while (res.next()) 
//			{
//				System.out.println(res.getString(1));
//		}
//		
		int result = db.ExecuteUpdate("insert into student values('Rajesh', 20, 90, 56)");
		System.out.println(result);
		System.out.println();
		
		//ExecuteQuery
		ResultSet resu = db.ExecuteQuery("select * from student ");
		while (resu.next()) 
		{
			System.out.println(resu.getString(1));
		}
		
		
	}
}
