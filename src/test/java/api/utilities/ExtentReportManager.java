package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * A combined ExtentReports manager + TestNG listener.
 * Attach this class as a listener in testng.xml or with @Listeners.
 */
public class ExtentReportManager implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    /** Create and configure the ExtentReports instance */
    private static ExtentReports createInstance() {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String reportName = "ExtentReport_" + timeStamp + ".html";
        String reportPath = System.getProperty("user.dir") + "/Reports/" + reportName;

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("API Automation Suite");
        spark.config().setTheme(Theme.STANDARD);

        ExtentReports ext = new ExtentReports();
        ext.attachReporter(spark);
        ext.setSystemInfo("Environment", "QA");
        ext.setSystemInfo("Tester", "Your Name");
        return ext;
    }

    /** Singleton getter */
    public static ExtentReports getExtent() {
        if (extent == null) {
            extent = createInstance();
        }
        return extent;
    }

    // ------------------ ITestListener methods ------------------ //

    @Override
    public void onStart(ITestContext context) {
        getExtent(); // ensure report is created
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush(); //
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = getExtent().createTest(result.getMethod().getMethodName());
        testThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testThread.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        testThread.get().log(Status.FAIL, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // not used
    }
}
