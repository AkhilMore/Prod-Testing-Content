package StepDefprod;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GivenData {
WebDriver driver;

String Prodlink="https://access.sodexonet.com/#/auth?debugNew=true";
String sup_id="Superadmin";
String sup_pw="Mobilise@accessapac";

public void browser() {

	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get(Prodlink);
	
}
	
	
	public static void main(String[] args) {
		GivenData gd=new GivenData();
gd.browser();

	}

}
