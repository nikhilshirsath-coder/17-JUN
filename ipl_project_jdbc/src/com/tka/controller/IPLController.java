package com.tka.controller;

import java.util.List;

import com.tka.entity.Player;
import com.tka.service.IPLService;

public class IPLController {
	
	public static void main(String[] args) {
		
		IPLService iplservice=new IPLService();
		
		List<Player> allPlayer = iplservice.getAllPlayer();
		allPlayer.forEach(p-> System.out.println(p.getName()+"-->"+p.getTeam()));
		System.out.println();
		
		/* System.out.println("All MI Players");
		List<Player> get_team=iplservice.getPlayersByTeam("MI");
		get_team.forEach(p-> System.out.println(p.getName()));
		System.out.println();
		
		Player p1=new Player(45,"MS Dhoni","CSK",7,"Wicketkeeper","India",18000,2);
		int ack=iplservice.insertPlayer(p1);
		if(ack>0)
			System.out.println("Data inserted");
		else
			System.out.println("Not inserted"); */
		
		/* int ack1=iplservice.updatePlayerTeam(45,"IND");
		if(ack1>0)
			System.out.println("Data Update");
		else
			System.out.println("Not Update");
		*/
		
		/* int ack2=iplservice.deletePlayer(45);
		if(ack2>0)
			System.out.println("Data delete");
		else
			System.out.println("Not delete"); */
	}
}
