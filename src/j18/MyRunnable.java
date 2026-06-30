package j18;

public class MyRunnable {

	public static void main(String []args) {
		Runnable r=()->{
			for(int i=0; i<=10;i++) {
				System.out.println("seetha thread");
			}
		};
		Thread t = new Thread(r);
		t.start();
	}
}

