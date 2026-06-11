package starter;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PruebaDemoblaze {

    public static Target LINK_PRODUCTO(String nombreProducto) {
        return Target.the("Producto: " + nombreProducto)
                .located(By.linkText(nombreProducto));
    }

    public static final Target BOTON_AGREGAR = Target.the("Boton añadir al carrito")
            .located(By.cssSelector("a.btn-success"));

    public static final Target LINK_CARRITO = Target.the("Menu de Carrito")
            .located(By.id("cartur"));

    public static final Target LINK_HOME = Target.the("Menu de Inicio")
            .located(By.partialLinkText("Home"));

    public static final Target BOTON_PLACE_ORDER = Target.the("Boton Place Order")
            .located(By.cssSelector("button[data-target='#orderModal']"));

    public static final Target CAMPO_NOMBRE = Target.the("Campo Nombre").located(By.id("name"));
    public static final Target CAMPO_PAIS = Target.the("Campo Pais").located(By.id("country"));
    public static final Target CAMPO_CIUDAD = Target.the("Campo Ciudad").located(By.id("city"));
    public static final Target CAMPO_TARJETA = Target.the("Campo Tarjeta").located(By.id("card"));
    public static final Target CAMPO_MES = Target.the("Campo Mes").located(By.id("month"));
    public static final Target CAMPO_ANO = Target.the("Campo Ano").located(By.id("year"));

    public static final Target BOTON_PURCHASE = Target.the("Boton Purchase")
            .located(By.xpath("//button[text()='Purchase']"));

    public static final Target MENSAJE_EXITO = Target.the("Mensaje de exito")
            .located(By.cssSelector(".sweet-alert h2"));
}
