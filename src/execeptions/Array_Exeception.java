package execeptions;

public class Array_Exeception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("before try catch");
		try {
		int[] myArray = new int[5];

		myArray[6] = 10;
		}
		catch(Exception e)
		{
			System.out.println("error occured");
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

}
