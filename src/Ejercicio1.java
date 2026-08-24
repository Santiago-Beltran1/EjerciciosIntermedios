import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class Ejercicio1 {
    public static void main(String[] args){
        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(10));

        try{
            dr.get("https://www.selenium.dev/selenium/web/web-form.html");
            dr.manage().window().maximize();

            WebElement text = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("my-text-id")));
            WebElement contra = wt.until(ExpectedConditions.visibilityOfElementLocated(By.name("my-password")));
            WebElement mensaje = wt.until(ExpectedConditions.visibilityOfElementLocated(By.name("my-textarea")));
            WebElement listad = wt.until(ExpectedConditions.visibilityOfElementLocated(By.name("my-select")));
            WebElement casillas = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("my-check-1")));
            WebElement btn = wt.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));

            text.sendKeys("Santiago");
            contra.sendKeys("1234");
            mensaje.sendKeys("El mas callado es el que menos habla");

            Select select = new Select(listad);
            select.selectByVisibleText("One");
            String opcion = select.getFirstSelectedOption().getText();
            System.out.println("El valor seleccionado de la lista es: " + opcion);

            WebElement c1 = casillas.get(0)


        }finally {

        }
    }
}

