package Array;

import java.util.Arrays;

public class Insert {

	public static void main(String[] args) {
		int arr[] = {1,2,6,3,9,5};
		int position = 4;
		int element = 88;
		int []newarr = new int[arr.length+1];
		//insert values upto position
		for(int i = 0; i<position;i++) {
			newarr[i]=arr[i];
		}
		//insert element at specific position
		newarr[position]=element;
		//insert remaining values inside new array
		for(int i=position;i<arr.length;i++) {
			newarr[i+1]=arr[i];
		}
		System.out.println("old array :"+ Arrays.toString(arr));
		System.out.println("old array :"+ Arrays.toString(newarr));
		
		
	}

}
