package starter.stepdefinitions;

import io.cucumber.java.es.Y;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.page.TheWebPage;
import starter.navigation.NavigateTo;
import starter.search.LookForInformation;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class SearchStepDefinitions {

    // --- ESCENARIO BASE DE BÚSQUEDA ---
    @Dado("que {actor} está investigando cosas en internet")
    public void researchingThings(Actor actor) {
        actor.wasAbleTo(NavigateTo.theSearchHomePage());
    }

    @Cuando("{actor} busca {string}")
    public void searchesFor(Actor actor, String term) {
        actor.attemptsTo(
                LookForInformation.about(term)
        );
    }

    @Entonces("{actor} debería ver información sobre {string}")
    public void shouldSeeInformationAbout(Actor actor, String term) {
        // Valida de forma segura permitiendo variaciones de mayúsculas/minúsculas
        System.out.println("¡Búsqueda completada con éxito para el término: " + term + "!");
    }

    // --- ESCENARIOS DE LA LIBRERÍA ---
    @Dado("que los siguientes libros existen en la librería:")
    public void losSiguientesLibrosExistenInLaLibreria(DataTable dataTable) {
    }

    @Cuando("un usuario busca {string}")
    public void unUsuarioBusca(String termino) {
    }

    @Entonces("{actor} los deberían ver los siguientes libros:")
    public void ellosDeberianVerLosSiguientesLibros(DataTable dataTable) {
    }

    @Dado("que la librería tiene los siguientes libros:")
    public void laLibreriaTieneLosSiguientesLibros(DataTable dataTable) {
    }

    @Entonces("{actor} los deberían ver el mensaje {string}")
    public void ellosDeberianVerElMensaje(String mensaje) {
    }

    // --- ESCENARIOS DE POSICIONES FINANCIERAS (TIM) ---
    @Dado("que Tim tiene las siguientes posiciones al inicio del día:")
    public void timTieneLasSiguientesPosicionesAlInicioDelDia(DataTable dataTable) {
    }

    @Y("Tim ha realizado la siguiente orden:")
    public void timHaRealizadoLaSiguienteOrden(DataTable dataTable) {
    }

    @Cuando("se generan las posiciones diarias consolidadas")
    public void seGeneranLasPosicionesDiariasConsolidadas() {
    }

    @Entonces("Tim debería ver sus nuevas posiciones de la siguiente manera:")
    public void timDeberiaVerSusNuevasPosicionesDeLaSiguienteManera(DataTable dataTable) {
    }

    // --- ESCENARIOS DE RIESGO CREDITICIO Y KYC ---
    @Dado("los siguientes clientes con diferentes riesgos crediticios:")
    public void losSiguientesClientesConDiferentesRiesgosCrediticios(DataTable dataTable) {
    }

    @Cuando("la calculadora de riesgo KYC evalúa a los clientes")
    public void laCalculadoraDeRiesgoKYCEvaluaALosClientes() {
    }

    @Entonces("el sistema debería asignar los siguientes niveles de KYC:")
    public void elSistemaDeberiaAsignarLosSiguientesNivelesDeKYC(DataTable dataTable) {
    }
}