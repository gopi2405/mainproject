package polymorph;

import java.util.Objects;

public class Sample {
	private int num1;
	private int num2;
	
	Sample(){
		num1 = 230;
		num2 = 234;
	}
	void display() {
		System.out.println("num1 value: "+num1);
		System.out.println("num2 value: "+num2);
	}
	@Override
	public String toString() {
		return "Sample [num1=" + num1 + ", num2=" + num2 + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(num1, num2);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Sample other = (Sample) obj;
		return num1 == other.num1 && num2 == other.num2;
	}
	
	
	
}
