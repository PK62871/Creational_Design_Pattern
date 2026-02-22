package factory.impl;


public class FileLoggerMethod implements LoggerMethod {

	@Override
	public void logMethod(String message) {

		System.out.println("File Logger Method is :- " + message);
	}

}
