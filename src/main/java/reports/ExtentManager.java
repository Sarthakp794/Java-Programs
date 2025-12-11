package reports;

import java.io.File;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extentReports;

    public synchronized static ExtentReports createExtentReports() {
        if (extentReports == null) {
            String reportPath = System.getProperty("user.dir") + "/AdminLTE.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(new File(reportPath));
            
            reporter.config().setReportName("Admin LTE Web Automation Report");
            reporter.config().setDocumentTitle("Automation Execution Report");
            reporter.config().setTheme(Theme.STANDARD);

            extentReports = new ExtentReports();
            extentReports.attachReporter(reporter);
            extentReports.setSystemInfo("Branch Name", "Production");
            extentReports.setSystemInfo("Author", "Test");
            extentReports.setSystemInfo("Platform", "Windows10");
        }
        return extentReports;
    }
}