import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Ejercicio2 {
    public static void main(String[] args){
        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(5));

        try {
            dr.get("https://bstackdemo.com/");
            dr.manage().window().maximize();

            // 1-4. Esperar y obtener productos iniciales
            wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".shelf-item")));
            List<WebElement> piniciales = dr.findElements(By.cssSelector(".shelf-item"));
            int canti = piniciales.size();
            System.out.println("La cantidad inicial de los productos mostrados es: " + canti);

            WebElement samsungLabel = dr.findElement(
                    By.xpath("//label[span[text()='Samsung']]"));
            samsungLabel.click();

            WebElement samsungInput = dr.findElement(By.xpath("//input[@value='Samsung']"));
            if (samsungInput.isSelected()) {
                System.out.println("Samsung en este momento se encuentra seleccionado");
            } else {
                System.out.println("Samsung no está seleccionado.");
            }

            wt.until(driver -> {
                List<WebElement> productosActualizados = dr.findElements(By.cssSelector(".shelf-item"));
                return productosActualizados.size() < canti;
            });

            List<WebElement> productosFinales = dr.findElements(By.cssSelector(".shelf-item"));
            int cantF = productosFinales.size();
            System.out.println("Cantidad final: " + cantF);

            System.out.println("\nProductos encontrados:");
            for (WebElement producto : productosFinales) {
                String nombre = producto.findElement(By.cssSelector(".shelf-item__title")).getText();
                System.out.println(nombre);
            }

            if (cantF < canti) {
                System.out.println("\nPrueba exitosa");
                System.out.println("La cantidad final de productos al cambiar a samsung es menor que la inicial");
            } else {
                System.out.println("\nPrueba fallida");
                System.out.println("La cantidad al poner samsung no es menor a cuando no esta seleccionado");
            }

        } finally {
            dr.quit();
        }
    }
}