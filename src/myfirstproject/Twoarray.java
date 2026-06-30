package myfirstproject;

public class Twoarray {
	public static void main(String[] args) {
		int [][]arr= {{45,78,90},{76,90,88},{12,25,50}};
		int max=arr[0][0];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				
				if(arr[i][j]>max) {
					max=arr[i][j];
				}
			}
		}
		System.out.println(max);
	}
}
