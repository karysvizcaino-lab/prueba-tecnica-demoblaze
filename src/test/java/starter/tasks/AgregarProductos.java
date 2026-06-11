package starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import starter.userinterface.CatalogoPage;
import java.time.Duration;
import java.util.List;

public class AgregarProductos implements Task {

    private final List<String> productos;

    public AgregarProductos(List<String> productos) {
        this.productos = productos;
    }

    public static AgregarProductos alCarrito(List<String> productos) {
        return Tasks.instrumented(AgregarProductos.class, productos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        org.openqa.selenium.WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        for (String producto : productos) {
            actor.attemptsTo(
                    Click.on(CatalogoPage.PRODUCTO_POR_NOMBRE.of(producto)),
                    Click.on(CatalogoPage.BOTON_AGREGAR_AL_CARRITO)
            );

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.accept();

            actor.attemptsTo(
                    Click.on(CatalogoPage.LINK_HOME)
            );
        }
    }
}
