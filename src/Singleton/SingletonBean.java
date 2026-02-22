package Singleton;

public class SingletonBean {

	//Lazy Initialization at 1st call...................
	//private static SingletonBean singletonBean;
	
	
	//Eger Initialse and return same .................
	private static SingletonBean singletonBean = new SingletonBean();
	
	// private Constructor to avoid initialize from outside class..........
	private SingletonBean() {
		System.out.println("Singlton Bean Created");
	}
	
	//Only getter method to Return Singleton Object should be static....
	public static SingletonBean getSingletonBean() {
		
		if(singletonBean == null) {
			System.out.println("Creating New Bean....");
			singletonBean =  new SingletonBean();
		}
		
		return singletonBean;
	}
	
}
