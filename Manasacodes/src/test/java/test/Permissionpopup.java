package test;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Permissionpopup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // Step 1: Create ChromeOptions object
        ChromeOptions options = new ChromeOptions();

        // Step 2: Create preferences map
        Map<String, Object> prefs = new HashMap<>();

        // Step 3: Set permissions
        //prefs.put("profile.default_content_setting_values.notifications", 2);  // Block Notifications
        prefs.put("profile.default_content_setting_values.geolocation", 2);    // Block Location
        //prefs.put("profile.default_content_setting_values.media_stream_camera", 2); // Block Camera
        //prefs.put("profile.default_content_setting_values.media_stream_mic", 2); */   // Block Microphone

        // Step 4: Add preferences to ChromeOptions
        options.setExperimentalOption("prefs", prefs);

        // Step 5: Launch browser with options
        WebDriver driver = new ChromeDriver(options);

        // Step 6: Open website
        driver.get("https://whatmylocation.com/");
        driver.manage().window().maximize();

	
		

	}

}
