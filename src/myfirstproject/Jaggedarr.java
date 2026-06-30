package myfirstproject;

public class Jaggedarr {

	public static void main(String[] args) {
		int [][]arr= {{45,78,90,30},{76,90},{12,25,50}};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}
