
public class Test {

	
	
	public static void main(String[] args) {
		
		//JDK ---> Java Compiler + JRE (JVM +lib files)
	Test t=new Test();
	t=null; //t is reference variable which is pointing to the object of Test class, now we are making it null, so there is no reference variable to point to that object, so that object will be eligible for garbage collection
	System.out.println(t);
	
	  
	
	new Test();  //garbage collector will remove this object as there is no reference variable to point to it
		
//		for(int i=0;;i++)
//		{
//			new Test();
//			System.out.println(i);
//		}
	}
}
