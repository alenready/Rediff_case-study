

		import java.time.Duration;

		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.Select;

public class Page {

	public static void main(String[] args) {
		
	  WebDriver driver;
		    public Page(WebDriver driver) {
		        this.driver=driver;
		    }

		    public void setUsername(String uname) {
		        WebElement name=driver.findElement(By.cssSelector("input[name^='name']"));
		        name.clear();
		        name.sendKeys(uname);
		    }
		    public void setEmail(String email) {
		        WebElement em=driver.findElement(By.cssSelector("input[placeholder='Enter Rediffmail ID']"));
		        em.clear();
		        em.sendKeys(email);
		    }
		    public void setPassword(String passw) {
		        WebElement pass=driver.findElement(By.cssSelector("input[placeholder='Enter password']"));
		        pass.clear();
		        pass.sendKeys(passw);
		    }
		    public void setRe_Password(String repassw) {
		        WebElement repass=driver.findElement(By.cssSelector("input[placeholder='Retype password']"));
		        repass.clear();
		        repass.sendKeys(repassw);
		    }
	
	}

	public void setUsername(String string) {
		// TODO Auto-generated method stub
		
	}
		
		
		
}