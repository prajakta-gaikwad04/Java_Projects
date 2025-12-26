package com.tka.dec26;

public class Player {
	
		int jersey_no;
		String p_name;
		int runs;
		int wickets;
		String team_name;
		Player(int j,String n,int r,int w,String t){
			j=jersey_no;
			n=p_name;
			r=runs;
			w= wickets;
			t=team_name;}
			
			 void display() {
			        System.out.println("Jersey No : " + jersey_no);
			        System.out.println("Name      : " + p_name);
			        System.out.println("Runs      : " + runs);
			        System.out.println("Wickets   : " + wickets);
			        System.out.println("Team      : " + team_name);
			        System.out.println("---------------------------");
			
			
		
		
			 }
	}



