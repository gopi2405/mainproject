package exceptionhandling;

public class InsufFunds extends RuntimeException {
	InsufFunds(String str){
		super(str);//calling the super class perameterized constructor
	}
	
}
