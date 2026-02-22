package factory.impl;


public class DBLoggerMethod implements LoggerMethod {

	@Override
	public void logMethod(String message) {
		// TODO Auto-generated method stub
		System.out.println("DB Logging Method is :- " + message);
	}

}
