package com.tka.Jan1;

public class Test_Player {

	public static void main(String[] args) {
		    Player p1 = new Player(1, 18, "Virat Kohli", 7263, 4, "RCB");
		    System.out.println(p1.getP_id());
		    System.out.println(p1.getJ_no());
		    System.out.println(p1.getP_name());
		    System.out.println(p1.getRuns());
		    System.out.println(p1.getWickets());
		    System.out.println(p1.getT_name());
		    
		    p1.setRuns(7500);   
		    System.out.println("Updated Runs : " + p1.getRuns());

		    System.out.println("-----------------------------------");
		    Player p2  = new Player(2, 17, "AB de Villiers", 5162, 0, "RCB");
		    System.out.println(p2.getP_id());
		    System.out.println(p2.getJ_no());
		    System.out.println(p2.getP_name());
		    System.out.println(p2.getRuns());
		    System.out.println(p2.getWickets());
		    System.out.println(p2.getT_name()); 
		    p2.setRuns(5400);
            System.out.println("Updated Runs : " + p2.getRuns());
		    System.out.println("-----------------------------------");
	        Player p3  = new Player(3, 5, "Glenn Maxwell", 2771, 30, "RCB");
	        System.out.println(p3.getP_id());
		    System.out.println(p3.getJ_no());
		    System.out.println(p3.getP_name());
		    System.out.println(p3.getRuns());
		    System.out.println(p3.getWickets());
		    System.out.println(p3.getT_name());
		    
		    p3.setRuns(3000);
		    System.out.println("Updated Runs : " + p3.getRuns());
		    System.out.println("-----------------------------------");
	        Player p4  = new Player(4, 97, "Mohammed Siraj", 100, 109, "RCB");
	        System.out.println(p4.getP_id());
		    System.out.println(p4.getJ_no());
		    System.out.println(p4.getP_name());
		    System.out.println(p4.getRuns());
		    System.out.println(p4.getWickets());
		    System.out.println(p4.getT_name());
		    p4.setRuns(150);
		    System.out.println("Updated Runs : " + p4.getRuns());
		    System.out.println("-----------------------------------");
	        Player p5  = new Player(5, 31, "Faf du Plessis", 3403, 7, "RCB");
	        System.out.println(p5.getP_id());
		    System.out.println(p5.getJ_no());
		    System.out.println(p5.getP_name());
		    System.out.println(p5.getRuns());
		    System.out.println(p5.getWickets());
		    System.out.println(p5.getT_name());
		    
		    p5.setRuns(3600);
		    System.out.println("Updated Runs : " + p5.getRuns());
		    System.out.println("-----------------------------------");
	        Player p6  = new Player(6, 19, "Dinesh Karthik", 4516, 0, "RCB");
	        System.out.println(p1.getP_id());
		    System.out.println(p6.getJ_no());
		    System.out.println(p6.getP_name());
		    System.out.println(p6.getRuns());
		    System.out.println(p6.getWickets());
		    System.out.println(p6.getT_name());
		    
		    p6.setRuns(4700);
	        System.out.println("Updated Runs  : " + p6.getRuns());
		    System.out.println("-----------------------------------");
	        Player p7  = new Player(7, 10, "Devdutt Padikkal", 2615, 0, "RCB");
	        System.out.println(p7.getP_id());
		    System.out.println(p7.getJ_no());
		    System.out.println(p7.getP_name());
		    System.out.println(p7.getRuns());
		    System.out.println(p7.getWickets());
		    System.out.println(p7.getT_name());
		    
		    p7.setRuns(2800);
	        System.out.println("Updated Runs  : " + p7.getRuns());
		    System.out.println("-----------------------------------");
	        Player p8  = new Player(8, 25, "Wanindu Hasaranga", 300, 67, "RCB");
	        System.out.println(p8.getP_id());
		    System.out.println(p8.getJ_no());
		    System.out.println(p8.getP_name());
		    System.out.println(p8.getRuns());
		    System.out.println(p8.getWickets());
		    System.out.println(p8.getT_name());
		    
		     p8.setRuns(500);
		     System.out.println("Updated Runs  : " + p8.getRuns());
		    System.out.println("-----------------------------------");
	        Player p9  = new Player(9, 24, "Yuzvendra Chahal", 37, 139, "RCB");
	        System.out.println(p9.getP_id());
		    System.out.println(p9.getJ_no());
		    System.out.println(p9.getP_name());
		    System.out.println(p9.getRuns());
		    System.out.println(p9.getWickets());
		    System.out.println(p9.getT_name());
		    
		    p9.setRuns(100);
	        System.out.println("Updated Runs  : " + p9.getRuns());
		    System.out.println("-----------------------------------");
	        Player p10 = new Player(10, 99, "Harshal Patel", 200, 105, "RCB");
	        System.out.println(p10.getP_id());
		    System.out.println(p10.getJ_no());
		    System.out.println(p10.getP_name());
		    System.out.println(p10.getRuns());
		    System.out.println(p10.getWickets());
		    System.out.println(p10.getT_name());
		    
		    p10.setRuns(350);
	        System.out.println("Updated Runs  : " + p10.getRuns());
		    System.out.println("-----------------------------------");
	        Player p11 = new Player(11, 11, "Josh Hazlewood", 50, 25, "RCB");
	        System.out.println(p11.getP_id());
		    System.out.println(p11.getJ_no());
		    System.out.println(p11.getP_name());
		    System.out.println(p11.getRuns());
		    System.out.println(p11.getWickets());
		    System.out.println(p11.getT_name());
		    
		    p11.setRuns(120);
	        System.out.println("Updated Runs  : " + p11.getRuns());
		    System.out.println("-----------------------------------");

		    
	}

}
