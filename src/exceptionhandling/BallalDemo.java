package exceptionhandling;

public class BallalDemo {
	public static void disx() throws NullPointerException {
		throw new NullPointerException("operation perform with variable having null");
		/**
		 * try { throw new NullPointerException("operation perform with variable having
		 * null"); } catch(Exception e) { System.out.println(e);
		 * 
		 * try { throw e; } catch(Exception e1) { System.out.println("rethrown
		 * exception"+e1); } }
		 **/
	}
}
