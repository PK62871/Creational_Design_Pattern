package factory.impl;

public class GetAllObject {

	public static void main(String[] args) {
		
		LoggerMethod logger = LoggerfactoryClass.getLogger("dbLogger");
		logger.logMethod("dbLogger");
		
		LoggerMethod logger2 = LoggerfactoryClass.getLogger("fileLogger");
		logger2.logMethod("fileLogger");
		
		LoggerMethod logger3 = LoggerfactoryClass.getLogger("consoleLogger");
		logger3.logMethod("Console Logger");
	}
}
