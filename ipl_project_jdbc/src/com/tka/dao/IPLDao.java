package com.tka.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Player;

public class IPLDao {
	
	private List<Player> ipl_db=null;
	private String path="com.mysql.cj.jdbc.Driver";
	private String url="jdbc:mysql://localhost:3306/advjava_433_db";
	private String user="root";
	private String pwd="root";
	private String getAllPlayer="select * from advjava_433_db.player";
	private String getPlayersBYTeam="select * from advjava_433_db.player where team = ?";
	private String insertPlayer = "insert into advjava_433_db.player values(?,?,?,?,?,?,?,?)";
	private String updatePlayerTeam="update advjava_433_db.player set team=? where id=?";
	private String deletePlayer = "delete from advjava_433_db.player where id=?";
	private Connection conn=null;
	private PreparedStatement pst=null;
	private ResultSet rs=null;
	
	public List<Player> getAllPlayer() {
		
		ipl_db=new ArrayList<>();
		
		try {
			
			Class.forName(path);
			conn=DriverManager.getConnection(url, user, pwd);
			pst=conn.prepareStatement(getAllPlayer);
			rs=pst.executeQuery();
			
			while(rs.next()) {
				
				int id=rs.getInt(1);
				String name=rs.getString(2);
				String team=rs.getString(3);
				int jn=rs.getInt(4);
				String role=rs.getString(5);
				String country=rs.getString(6);
				int run=rs.getInt(7);
				int wkt=rs.getInt(8);
				
				Player obj=new Player(id,name,team,jn,role,country,run,wkt);
				ipl_db.add(obj);
			}
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
		return ipl_db;
	}
	
	public List<Player> getPlayersBYTeam(String str) {
		
		ipl_db=new ArrayList<>();
		
		try {
			
			Class.forName(path);
			conn=DriverManager.getConnection(url, user, pwd);
			pst=conn.prepareStatement(getPlayersBYTeam);
			pst.setString(1, str);
			rs=pst.executeQuery();
			
			while(rs.next()) {
				
				int id=rs.getInt(1);
				String name=rs.getString(2);
				String team=rs.getString(3);
				int jn=rs.getInt(4);
				String role=rs.getString(5);
				String country=rs.getString(6);
				int run=rs.getInt(7);
				int wkt=rs.getInt(8);
				
				Player obj=new Player(id,name,team,jn,role,country,run,wkt);
				ipl_db.add(obj);
			}
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
		return ipl_db;
	}
	
	public int insertPlayer(Player p) {
		
		int ack=0;
	    try {

	        Class.forName(path);
	        conn = DriverManager.getConnection(url, user, pwd);
	        pst = conn.prepareStatement(insertPlayer);

	        pst.setInt(1, p.getId());
	        pst.setString(2, p.getName());
	        pst.setString(3, p.getTeam());
	        pst.setInt(4, p.getJerseyNo());
	        pst.setString(5, p.getRole());
	        pst.setString(6, p.getCountry());
	        pst.setInt(7, p.getRuns());
	        pst.setInt(8, p.getWickets());
	        
	        ack = pst.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return ack;
	}
	
	public int updatePlayerTeam(int id, String team) {

	    int ack = 0;

	    try {

	        Class.forName(path);
	        conn = DriverManager.getConnection(url, user, pwd);
	        pst = conn.prepareStatement(updatePlayerTeam);

	        pst.setString(1, team);
	        pst.setInt(2, id);

	        ack = pst.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return ack;
	}
	
	public int deletePlayer(int id) {

	    int ack = 0;

	    try {

	        Class.forName(path);
	        conn = DriverManager.getConnection(url, user, pwd);

	        pst = conn.prepareStatement(deletePlayer);

	        pst.setInt(1, id);

	        ack = pst.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return ack;
	}
}