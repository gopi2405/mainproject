package oops;

public class Student {
private int stId;
private String stname;
static String stDept;

public void setName(int stId) {
	this.stId=stId;
}
public int getName() {
		return stId;
}

public void setName2(String stname) {
	this.stname =stname;
}
public String getName1() {
		return stname;
}

public void display() {
	stDept="HOD";
	System.out.println(stDept);
	System.out.println(stId);
	System.out.println(stname);
	
}

}
