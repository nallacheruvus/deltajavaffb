package co.sa.dbs;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import co.sa.mods.AddRegCls;
import co.sa.mods.Register;
import xo.sa.inte.DbConsts;

public class DbHelper implements DbConsts {
	static Connection conn = null;
	static {
		try {
			Class.forName(className);
			conn = DriverManager.getConnection(url, user, pass);
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public List<Register> retList() {
		List<Register> li = new ArrayList<Register>();
		try {
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(firstQuery);
			while (rs.next()) {
				li.add(new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}

	public List<AddRegCls> retJQuery() {
		List<AddRegCls> li = new ArrayList<>();
		try {
			Statement st = conn.createStatement();
			//Scrollable statement
			ResultSet rs = st.executeQuery(secQuery);
			ResultSetMetaData rsd=rs.getMetaData();
			while (rs.next()) {
				li.add(new AddRegCls(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}
	
	public List<Register> retSpReg(){
		List<Register> li = new ArrayList<>();
		try {
			CallableStatement cs=conn.prepareCall(thirdQuery);
			ResultSet rs=cs.executeQuery();
			while (rs.next()) {
				li.add(new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}
	
	public List<Register> retLista() {
		List<Register> li = new ArrayList<Register>();
		try {
			PreparedStatement ps=conn.prepareStatement(fourthQuery);
			ps.setInt(1, 5);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				li.add(new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}
	
	public int retMax() {
		int a=0;
		try {
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(fifthQuery);
			ResultSetMetaData rsd=rs.getMetaData();
			while (rs.next()) {
				a=rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return a;
	}
	
}
