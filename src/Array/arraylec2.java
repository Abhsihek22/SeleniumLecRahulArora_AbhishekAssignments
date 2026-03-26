package Array;

public class arraylec2 {
	
	public static void main(String[] args) {
	int[] array=new int[5];
//	String [] myArray=new String[20];
//	
//	
//	System.out.println("Array at [1] index is "+array[1]);
//	
	for(int index=0;index<array.length;index++) {
		
		array[index]=(int)(Math.random()*1000);
		System.out.println("Array at index "+index+" is "+array[index]);
		
	}
	}
}
