package factory.impl;



public class ConsolerLoggerMethod implements LoggerMethod{

	@Override
	public void logMethod(String message) {
		// TODO Auto-generated method stub
		System.out.println("Console Logging Method is :- " + message);
	}

}
