
public class MethodCalling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodCalling m=new MethodCalling();
		
		m.go();
		
	}

	
	public void go()
	{
		System.out.println("Inside go method");
		go1();
	}
	
	public void go1()
	{
		System.out.println("Inside go1 method");
	}
	
	public void go2()
	{
		System.out.println("Inside go2 method");
	}
	
}
