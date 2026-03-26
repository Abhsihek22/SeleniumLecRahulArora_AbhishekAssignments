package execeptions;

public class Execeptions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("before try catch");

try {
	
	int divide=10/0;
	System.out.println(divide);
}
catch(Exception e)
{
	System.out.println("error occured");
	System.out.println(e.getMessage());
	e.printStackTrace();
}
System.out.println("after try catch");
	}
	

}
