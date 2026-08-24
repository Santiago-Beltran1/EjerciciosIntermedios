import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Ejercicio3 {
    public static void main(String[] args) {
        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(10));

        String busqueda = "jeans";

        try {
            dr.get("https://www.automationexercise.com/products");
            dr.manage().window().maximize();

            WebElement searchInput = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));

            searchInput.sendKeys(busqueda);

            WebElement searchButton = dr.findElement(By.id("submit_search"));
            searchButton.click();

            wt.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector(".title.text-center"), "SEARCHED PRODUCTS"));

            List<WebElement> productos = dr.findElements(By.cssSelector(".features_items .single-products .productinfo p"));

            int cantidad = productos.size();
            System.out.println("Cantidad de productos encontrados: " + cantidad);

            System.out.println("\nNombres de los productos:");
            for (WebElement prod : productos) {
                System.out.println("- " + prod.getText());
            }

            boolean coincidenTodos = true;

            if (cantidad > 0) {
                for (WebElement prod : productos) {
                    String nombreProducto = prod.getText().toLowerCase();
                    if (!nombreProducto.contains(busqueda.toLowerCase())) {
                        coincidenTodos = false;
                        break;
                    }
                }

                if (coincidenTodos) {
                    System.out.println("\nPrueba exitosa");
                } else {
                    System.out.println("\nPrueba fallida: Un producto no coincide con el término '" + busqueda + "'");
                }

            } else {
                System.out.println("\nPrueba fallida: No se encontraron resultados");
            }

        } finally {
            dr.quit();
        }
    }
}