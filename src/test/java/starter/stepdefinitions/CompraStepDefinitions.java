package starter.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;

public class CompraStepDefinitions {

    @Managed
    WebDriver driver;

    @Before
    public void prepararEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el usuario ingresa a la página de Demoblaze")
    public void elUsuarioIngresaALaPaginaDeDemoblaze() {
        OnStage.theActorCalled("Usuario")
                .whoCan(BrowseTheWeb.with(driver))
                .attemptsTo(
                        Open.url("https://www.demoblaze.com/")
                );
    }

    @Cuando("agrega los siguientes productos al carrito:")
    public void agregaLosSiguientesProductosAlCarrito(io.cucumber.datatable.DataTable dataTable) {
        // Extraemos la lista de productos omitiendo la cabecera de la tabla
        java.util.List<String> listaProductos = dataTable.asList(String.class).subList(1, dataTable.height());

        net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight().attemptsTo(
                starter.tasks.AgregarProductos.alCarrito(listaProductos)
        );
    }

    @Cuando("visualiza el carrito de compras")
    public void visualizaElCarritoDeCompras() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.actions.Click.on(starter.userinterface.CatalogoPage.LINK_CARRITO)
        );
    }

    @Cuando("completa el formulario de compra con los datos requeridos:")
    public void completaElFormularioDeCompraConLosDatosRequeridos(io.cucumber.datatable.DataTable dataTable) {
        // Transformamos la tabla horizontal en un Map llave-valor (ej: nombre -> Abigail)
        java.util.Map<String, String> datos = dataTable.asMaps(String.class, String.class).get(0);
        OnStage.theActorInTheSpotlight().attemptsTo(
                starter.tasks.CompletarCompra.conDatos(datos)
        );
    }

    @Entonces("la compra debe finalizarse con éxito mostrando un mensaje de confirmación")
    public void laCompraDebeFinalizarseConExitoMostrandoUnMensajeDeConfirmacion() {
        // Validación formal de Screenplay (Assert/Question)
        OnStage.theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.ensure.Ensure.that(starter.userinterface.CarritoPage.MENSAJE_EXITO).isDisplayed()
        );
    }
}