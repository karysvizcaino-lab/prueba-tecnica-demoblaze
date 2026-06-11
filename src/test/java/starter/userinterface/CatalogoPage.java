package starter.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CatalogoPage {
    public static final Target PRODUCTO_POR_NOMBRE = Target.the("producto {0}")
            .locatedBy("//a[contains(text(),'{0}')]");

    public static final Target BOTON_AGREGAR_AL_CARRITO = Target.the("botón agregar al carrito")
            .located(By.linkText("Add to cart"));

    public static final Target LINK_HOME = Target.the("enlace a la página principal")
            .located(By.id("nava"));

    public static final Target LINK_CARRITO = Target.the("enlace al carrito de compras")
            .located(By.id("cartur"));
}
