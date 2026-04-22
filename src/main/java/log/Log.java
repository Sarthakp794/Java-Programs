package log;

import org.apache.logging.log4j.LogManager;
import com.aventstack.extentreports.Status;

import reports.ExtentTestManager;

public class Log {
	
	private static final org.apache.logging.log4j.Logger Log= LogManager.getLogger(Log.class.getName());
	 public static void info(String message) {
		 log.Log.info(message);
		 extentLog(message);
	 }
	 
	 public static String InfoMessage(String Message) {
		 Log.info(Message);
		 extentLog(Message);
		 return Message;
	 }
	 
	 public static void warn(String Message) {
		 Log.warn(Message);
		 extentLog(Message);
	 }
	 
	 private static void extentLog(String Message) {
		 if(ExtentTestManager.getTest() != null) {
			 ExtentTestManager.getTest().log(Status.INFO, Message);
			 
		 }
		 
		 
	 }
	 

}
