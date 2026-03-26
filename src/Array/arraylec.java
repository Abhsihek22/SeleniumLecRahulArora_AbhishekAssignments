package Array;

public class arraylec {
	
	public static void main(String[] args) {
	int[] array=new int[5];
	String [] myArray=new String[20];
	System.out.println(array.length);
	System.out.println(myArray.length);
	System.out.println(array);
	
	array[0]=7;
	array[1]=78;
	array[2]=19;
	array[3]=56;
	array[4]=32;
	
	System.out.println("Array at [1] index is "+array[1]);
	
	for(int index=0;index<array.length;index++) {
		System.out.println("Array at index "+index+" is "+array[index]);
	}
	}
}
