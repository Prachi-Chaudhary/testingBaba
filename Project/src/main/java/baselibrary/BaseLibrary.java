package baselibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverMnager;

public class BaseLibrary {
	
	@Test
	public void launch()
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	}
	
}
