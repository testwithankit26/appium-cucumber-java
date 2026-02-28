package stepDefinition;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.remote.MobileCapabilityType;

public class Base {

	public static  AndroidDriver<AndroidElement> openApp() throws IOException{
		File file = new File("C:\\Users\\ajit\\IdeaProjects\\WASFAT\\APK\\wasfat-1.3.0-internal-dev.apk");
		DesiredCapabilities cap = new DesiredCapabilities();
		cap.setCapability(MobileCapabilityType.DEVICE_NAME, "emulator-5554");
		System.out.println(file.getAbsolutePath());
		cap.setCapability(MobileCapabilityType.APP, file.getAbsolutePath());
		cap.setCapability(MobileCapabilityType.AUTOMATION_NAME, "uiautomator2");

		cap.setCapability("appPackage", "com.wasfat");
	   cap.setCapability("appActivity", "com.wasfat.*");
		cap.setCapability("autoGrantPermissions", true);
		cap.setCapability("appWaitDuration", 30000);
		cap.setCapability("appWaitActivity", "*.SplashActivity");
		URL url = new URL("http://127.0.1.1:4723/wd/hub");
		AndroidDriver<AndroidElement> driver = new AndroidDriver<AndroidElement>(url, cap);
		System.out.println("driver Status: "+driver.getStatus());
		driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
		return driver;
	}
}
