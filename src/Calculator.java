
public class Calculator {
	
	
	
	public int addSum(int num1, int num2)
	{
	    int i=num1 +num2;
	    return i;
	}
	
	
	public int minsSub(int num1, int num2)
	{
	 
	    return num1 - num2;
	}
	
	public int multp(int num1, int num2)
	{
	 
	    return num1 * num2;
	}

	public int div(int num1, int num2)
	{
	 
	    return num1 / num2;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Calculator c=new Calculator();
		int i=c.addSum(10, 20);
		System.out.println("The sum is "+c.addSum(10, 20));
		
		int j=c.minsSub(20, 10);
		System.out.println("The sub is "+j);
		
		int k=c.multp(10, 20);
		System.out.println("The multp is "+k);
		
		int l=c.div(40, 20);
		System.out.println("The div is "+l);
		
	
		
	}

}
