package Array;

public class arraylec3 {
	
	public static void main(String[] args) {
	int[] array=new int[5];
//	String [] myArray=new String[20];
//	
//	
//	System.out.println("Array at [1] index is "+array[1]);
//	
	
	for (int var:array) {
		
		var=(int)(Math.random()*1000);
		System.out.println("Array at index is "+var);
	
	}
	System.out.println("-------Printing in reverse order-------");
	
	for(int index=array.length-1;index>=0;index--) {
		
		array[index]=(int)(Math.random()*1000);
		System.out.println("Array at index "+index+" is "+array[index]);
	}
	}
}
