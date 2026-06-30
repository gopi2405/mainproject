package pattrens;

public class ReverseArr {

	public static void main(String[] args) {
		int num=1234;
		int temp;
		int rev=0;
		int c;
		for(int i=0;i!=num;) {
			temp =num%10;
			rev=rev*10+temp;
			  String s1 = Integer.toString(rev);
			  
		        String s2 = Integer.toString(num/10);
		        // Concatenate both strings
		        String s = s1 + s2;

		        // Convert the concatenated string
		        // to integer
		        if(s!="43210") {
		        c = Integer.parseInt(s);
		        System.out.println(c);
		        }
			num=num/10;
		}
		

	}

}
