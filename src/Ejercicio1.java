import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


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
            WebElement btn = wt.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));

            text.sendKeys("Santiago");
            contra.sendKeys("1234");
            mensaje.sendKeys("El mas callado es el que menos habla");

            Select select = new Select(listad);
            select.selectByVisibleText("One");
            String opcion = select.getFirstSelectedOption().getText();
            System.out.println("El valor seleccionado de la lista es: " + opcion);

            wt.until(ExpectedConditions.visibilityOfElementLocated(By.name("my-check")));
            List<WebElement> Casilla = dr.findElements(By.name("my-check"));
            WebElement C1 = Casilla.get(0);
            WebElement C2 = Casilla.get(1);
            if (!C1.isSelected()){
                C1.click();
            }
            if (!C2.isSelected()){
                C2.click();
            }


            btn.click();

            WebElement mens = wt.until(ExpectedConditions.elementToBeClickable(By.id("message")));

            String r = mens.getText();

            if (r.equals("Received!")){
                System.out.println("La prueba fue exitosa");
            }else{
                System.out.println("La prueba fallo");
            }

        }finally {
            dr.quit();
        }
    }
}

