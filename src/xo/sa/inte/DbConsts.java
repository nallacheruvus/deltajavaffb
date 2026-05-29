package xo.sa.inte;

public interface DbConsts {
	public String className="com.mysql.cj.jdbc.Driver";
	public String url="jdbc:mysql://localhost:3306/deltajavamay";
	public String user="root";
	public String pass="admin";
	public String firstQuery="select * from register";
	public String secQuery="select * from viewaddreg";
	public String thirdQuery="call procreg";
	public String fourthQuery="select * from register where id<?";
	public String fifthQuery="select max(id) as a from register";
}
