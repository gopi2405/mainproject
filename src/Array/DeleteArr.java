package Array;

import java.util.Arrays;

public class DeleteArr {

	public static void main(String[] args) {
		int arr[] = {1,3,7,55,33,90};
		int position = 5;
		int []newArr= new int[arr.length-1];
		int j = 0;
		/**for(int i=0;i<position;i++) {
			newArr[i]=arr[i];
		}
		//delete element
		System.out.println("delete element: "+Arrays.toString(newArr));
		for(int i=position+1;i<arr.length;i++) {
		     newArr[i+1]=arr[i];
		}**/
		
		for(int i=0;i<arr.length;i++) {
			if(i == position) {
				continue;
			}
			newArr[j]=arr[i];
			j++;
		}
		
		System.out.println("old array element: "+Arrays.toString(arr));
		System.out.println("new array: "+Arrays.toString(newArr));
	}
	

}
