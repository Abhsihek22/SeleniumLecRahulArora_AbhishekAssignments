
public class Test7 {
	
	
	
	public static void main(String[] args) {
		
		
		int num=(int)(Math.random()*20);
		System.out.println(num);
		
		if(num>10)
	
			System.out.println("Greater than 10");
		else if(num>10 && num<5)
			System.out.println(num+ "betwee 10 and 20");
		else
			System.out.println("Less than or equal to 10");
	}
	
}
