import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class model {
  private String sname;
  private int phone;
  private String email;
  private String country;
  private PreparedStatement pst;
  private Connection connect;
  public String getSname() {
	return sname;
  }
  public void setSname(String sname) {
	this.sname = sname;
  }
  public int getPhone() {
	return phone;
  }
  public void setPhone(int phone) {
	this.phone = phone;
  }
  public String getEmail() {
	return email;
  }
  public void setEmail(String email) {
	this.email = email;
  }
  public String getCountry() {
	return country;
  }
  public void setCountry(String country) {
	this.country = country;
  }
  
  public int register() {
	  int row=0;
	  try {
		connect = jdbcutil.getConnection();
		String sql="INSERT INTO person(uname,phone,email,country) values(?,?,?,?)";
		pst=connect.prepareStatement(sql);
		pst.setString(1,sname);
		pst.setInt(2,phone);
		pst.setString(3,email);
		pst.setString(4,country);
		
		 row=pst.executeUpdate();
		 

	  } catch (SQLException e) {
			e.printStackTrace();
	  }
	  finally {
		  try {
			jdbcutil.closeConnection(connect, pst);
		  } catch (SQLException e) {
			
			e.printStackTrace();
		  }
	  }
	  return row;
  }
}
