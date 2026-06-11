package starter.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {
    public static final Target BOTON_REALIZAR_PEDIDO = Target.the("botón Place Order")
            .locatedBy("//button[contains(text(),'Place Order')]");

    public static final Target CAMPO_NOMBRE = Target.the("campo Nombre").located(By.id("name"));
    public static final Target CAMPO_PAIS = Target.the("campo País").located(By.id("country"));
    public static final Target CAMPO_CIUDAD = Target.the("campo Ciudad").located(By.id("city"));
    public static final Target CAMPO_TARJETA = Target.the("campo Tarjeta de Crédito").located(By.id("card"));
    public static final Target CAMPO_MES = Target.the("campo Mes").located(By.id("month"));
    public static final Target CAMPO_ANO = Target.the("campo Año").located(By.id("year"));

    public static final Target BOTON_COMPRAR = Target.the("botón Purchase")
            .locatedBy("//button[contains(text(),'Purchase')]");

    // Elementos de la ventana de éxito final para la validación
    public static final Target MENSAJE_EXITO = Target.the("mensaje de éxito")
            .locatedBy("//h2[contains(text(),'Thank you for your purchase!')]");
}
