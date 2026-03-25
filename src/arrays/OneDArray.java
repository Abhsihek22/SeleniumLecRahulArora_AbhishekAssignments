package arrays;

public class OneDArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int [] array=new int[5];

array[0]=7;
array[1]=78;
array[2]=19;
array[3]=56;
array[4]=32;

for(int index=0;index<array.length;index++) {
	
	System.out.println("Array at index "+index+" is "+array[index]);
}

System.out.println("-------Printing in reverse order-------");

for(int index=array.length-1;index>=0;index--) {
	
	System.out.println("Array at index "+index+" is "+array[index]);
}
	}

}
