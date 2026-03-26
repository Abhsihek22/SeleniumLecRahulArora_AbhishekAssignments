package TwoDArray;

public class twoDAarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int [][] myArray=new int[2][3];
		
		myArray [0][0]=1;
		myArray [0][1]=2;	
		myArray [0][2]=3;
		myArray [1][0]=4;
		myArray [1][1]=5;
		myArray [1][2]=6;
		
		System.out.println("Array at [0][1] index is "+myArray[0][1]);
		System.out.println(myArray.length);
		System.out.println(myArray[0].length);
		System.out.println(myArray[1].length);
		
		System.out.println("-------Printing 2D Array-------");
		for(int i=0;i<myArray.length;i++) {
			for(int j=0;j<myArray[i].length;j++) {
				System.out.print("  ");
				System.out.print(myArray[i][j]);
			}
			System.out.println("");
		}
		
	}

}
