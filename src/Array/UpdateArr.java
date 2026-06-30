package Array;

import java.util.Arrays;

public class UpdateArr {
	public static void updateElement(int arr[],int size, int position, int newValue){
		if(position<0 || position>=size) {
			System.out.println("invalid positions");
		}else {
			arr[position] = newValue;
			System.out.println("updated data :"+position+ " "+newValue);
		}
		
	}
	public static void main(String[] args) {
		int arr[]= {1,4,5,7,3,9,10};
		updateElement(arr,arr.length,3,88);
		System.out.println(Arrays.toString(arr));
	}

}
