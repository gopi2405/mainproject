package Array;

import java.util.Arrays;

public class MoveArra {

	public static void main(String[] args) {
		int arr[] = { 1, 0, 3, 0, 4, };
		int[] newArr = new int[arr.length];
		int j = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				newArr[j] = arr[i];
				j++;
			}
		}
		System.out.println("old array element: " + Arrays.toString(arr));
		System.out.println("new array: " + Arrays.toString(newArr));
	}

}
