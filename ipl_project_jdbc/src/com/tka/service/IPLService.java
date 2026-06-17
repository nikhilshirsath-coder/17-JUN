package com.tka.service;

import java.util.List;
import com.tka.dao.IPLDao;
import com.tka.entity.Player;

public class IPLService {
	
	private List<Player> ipl_db=null;
	private IPLDao ipldao=null;
	
	public List<Player> getAllPlayer() {
		
		ipldao=new IPLDao();
		ipl_db=ipldao.getAllPlayer();
		
		return ipl_db;
	}

	public List<Player> getPlayersByTeam(String str) {
		
		ipldao=new IPLDao();
		ipl_db=ipldao.getPlayersBYTeam(str);
		return ipl_db;
	}

	public int insertPlayer(Player p1) {
		
		ipldao=new IPLDao();
		int ack=ipldao.insertPlayer(p1);
		return ack;
	}

	public int updatePlayerTeam(int i, String str) {
		
		ipldao=new IPLDao();
		int ack=ipldao.updatePlayerTeam(i,str);
		return ack;
	}

	public int deletePlayer(int i) {
		
		ipldao=new IPLDao();
		int ack=ipldao.deletePlayer(i);
		return ack;
	}
}
