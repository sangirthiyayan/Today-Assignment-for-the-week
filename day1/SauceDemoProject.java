package week5.day1;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SauceDemoProject {

	public static void main(String[] args) throws IOException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");

		ChromeDriver driver = new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		WebElement element = driver.findElement(By.className("inventory_item_name"));
		String text = element.getText();
		System.out.println(text);
		WebElement element2 = driver.findElement(By.className("inventory_item_price"));
		String text2 = element2.getText();
		System.out.println(text2);
		driver.findElement(By.xpath("//button[@class='btn_primary btn_inventory']")).click();
		driver.findElement(By.xpath("//span[@class='fa-layers-counter shopping_cart_badge']")).click();
		driver.findElement(By.linkText("CHECKOUT")).click();
		driver.findElement(By.id("first-name")).sendKeys("sangirthiyayan");
		driver.findElement(By.id("last-name")).sendKeys("c");
		driver.findElement(By.id("postal-code")).sendKeys("620001");
		driver.findElement(By.xpath("//input[@class='btn_primary cart_button']")).click();
		driver.findElement(By.linkText("FINISH")).click();
		File source = driver.getScreenshotAs(OutputType.FILE);

		File destination = new File("./projectsnap/saucedemo.png");

		FileUtils.copyFile(source, destination);

	}

}
