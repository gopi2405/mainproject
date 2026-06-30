package string;

class Processor{
	protected String s ="data";
	void display() {
		System.out.println(s.length());
	}
}

public class Subclass extends Processor {

	public static void main(String[] args) {
		
		Subclass sb= new Subclass();
		sb.display();
	}

}
