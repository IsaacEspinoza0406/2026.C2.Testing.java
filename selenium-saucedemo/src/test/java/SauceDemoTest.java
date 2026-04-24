import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import java.time.Duration;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class SauceDemoTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        // Espera implícita para que los elementos carguen sin fallar
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        try {
            System.out.println("Iniciando prueba en SauceDemo...");
            driver.get("https://www.saucedemo.com");

            System.out.println("Ingresando credenciales...");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            System.out.println("Agregando 4 articulos al carrito...");
            String[] itemsToAdd = {
                    "add-to-cart-sauce-labs-backpack",
                    "add-to-cart-sauce-labs-bike-light",
                    "add-to-cart-sauce-labs-bolt-t-shirt",
                    "add-to-cart-sauce-labs-fleece-jacket"
            };

            for (String itemId : itemsToAdd) {
                driver.findElement(By.id(itemId)).click();
            }

            System.out.println("Verificando la cantidad en el carrito...");
            WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
            String itemsInCart = cartBadge.getText();

            if (itemsInCart.equals("4")) {
                System.out.println("Verificacion exitosa: Hay 4 articulos en el carrito.");
            } else {
                System.out.println("Advertencia: Se esperaban 4 articulos, pero hay " + itemsInCart);
            }

            // --- NUEVO FLUJO DE COMPRA ---
            System.out.println("Procediendo al Checkout...");
            // Clic en el carrito
            driver.findElement(By.className("shopping_cart_link")).click();
            // Clic en el botón de checkout
            driver.findElement(By.id("checkout")).click();

            System.out.println("Llenando formulario de envio...");
            driver.findElement(By.id("first-name")).sendKeys("QA");
            driver.findElement(By.id("last-name")).sendKeys("Automation");
            driver.findElement(By.id("postal-code")).sendKeys("12345");
            driver.findElement(By.id("continue")).click();

            System.out.println("Finalizando la orden...");
            driver.findElement(By.id("finish")).click();

            // --- NUEVO: TOMA DE CAPTURA DE PANTALLA ---
            System.out.println("Tomando captura de pantalla de la compra exitosa...");
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File("evidencia_compra_saucedemo.png");
            Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Captura guardada en tu carpeta como: evidencia_compra_saucedemo.png");

            System.out.println("RESULTADO: EXITO - El flujo de compra se completo correctamente.");

        } catch (Exception e) {
            System.out.println("RESULTADO: FRACASO - Ocurrio un error durante la ejecucion: " + e.getMessage());
        } finally {
            System.out.println("Cerrando el navegador en 3 segundos...");
            try {
                // Pausa pequeña de 3 segundos para que alcances a ver el "Thank you for your order!"
                Thread.sleep(3000);
            } catch(Exception ignore) {}
            driver.quit();
        }
    }
}