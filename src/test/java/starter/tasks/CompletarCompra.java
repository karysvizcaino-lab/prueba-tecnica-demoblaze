package starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import starter.userinterface.CarritoPage;
import java.util.Map;

public class CompletarCompra implements Task {

    private final Map<String, String> datosEnvio;

    public CompletarCompra(Map<String, String> datosEnvio) {
        this.datosEnvio = datosEnvio;
    }

    public static CompletarCompra conDatos(Map<String, String> datosEnvio) {
        return Tasks.instrumented(CompletarCompra.class, datosEnvio);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CarritoPage.BOTON_REALIZAR_PEDIDO),

                // Usamos Enter.theValue() asegurando que las llaves vayan en minúsculas idénticas a tu feature
                Enter.theValue(datosEnvio.get("nombre")).into(CarritoPage.CAMPO_NOMBRE),
                Enter.theValue(datosEnvio.get("pais")).into(CarritoPage.CAMPO_PAIS),
                Enter.theValue(datosEnvio.get("ciudad")).into(CarritoPage.CAMPO_CIUDAD),
                Enter.theValue(datosEnvio.get("tarjeta")).into(CarritoPage.CAMPO_TARJETA),
                Enter.theValue(datosEnvio.get("mes")).into(CarritoPage.CAMPO_MES),
                Enter.theValue(datosEnvio.get("ano")).into(CarritoPage.CAMPO_ANO),

                Click.on(CarritoPage.BOTON_COMPRAR)
        );
    }
}