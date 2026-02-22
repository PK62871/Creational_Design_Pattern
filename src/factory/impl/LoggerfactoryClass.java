package factory.impl;

//That Class is responsible to create Obj
public class LoggerfactoryClass {

	public static LoggerMethod getLogger(String message) {
		
		switch (message) {
		case "dbLogger":
			return new DBLoggerMethod();
			
		case "consoleLogger":
			return new ConsolerLoggerMethod();

		case "fileLogger":
			return new FileLoggerMethod();

		default:
			throw new IllegalArgumentException("POutSide Scope..........");
		}
	}
}
