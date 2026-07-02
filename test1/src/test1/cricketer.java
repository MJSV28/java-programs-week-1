package test1;

public class cricketer { 
	
	
	static String teamname = "indian team";
	
	String playername;
	int runs;
	
	
	
	
	public static void main(String[] args) {  
		
		cricketer c1 = new cricketer();
		c1.playername = "rohit";
		c1.runs = 77;
		System.out.println("Team Name : "+teamname);
		System.out.println("player name : "+c1.playername);
		System.out.println("Team Name : "+c1.runs);
	     
		
		cricketer c2 = new cricketer();
		c2.playername = "rohit";
		c2.runs = 77;
		teamname = "africa";
		System.out.println("Team Name : "+teamname);
		System.out.println("player name : "+c2.playername);
		System.out.println("Team Name : "+c2.runs);
	     
		
		
		}
		
}

