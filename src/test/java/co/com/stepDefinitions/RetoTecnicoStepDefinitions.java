package co.com.stepDefinitions;

import co.com.pages.DatepickerPage;
import io.cucumber.java.en.*;
import net.thucydides.core.annotations.Steps;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public class RetoTecnicoStepDefinitions     {

    @Steps
    DatepickerPage datepicker;

    @Given("que abro la página principal de JQuery Datepicker")
    public void abrirPagina() {
        datepicker.abrirPagina();
    }

    @And("cambio al iframe del calendario")
    public void cambiarIframe() {
        datepicker.cambiarAlIframe();
    }

    @When("hago clic en el campo de selección de fecha")
    public void abrirCalendario() {
        datepicker.abrirCalendario();
    }

    @And("selecciono el día {int} del mes actual")
    public void seleccionoDiaMesActual(int dia) {
        datepicker.seleccionarDia(String.valueOf(dia));
    }

    @Then("la fecha {string} del mes actual debe aparecer en el campo de texto")
    public void validarFechaMesActual(String dia) {
        String actual = datepicker.obtenerFechaSeleccionada();
        assertThat(actual.contains(dia), is(true));
    }

    @And("navego al próximo mes")
    public void navegarProximoMes() {
        datepicker.navegarAlProximoMes();
    }

    @And("selecciono el día {int} del próximo mes")
    public void seleccionoDiaProximoMes(int dia) {
        datepicker.seleccionarDia(String.valueOf(dia));
    }

    @Then("la fecha {string} del próximo mes debe aparecer en el campo de texto")
    public void validarFechaProximoMes(String dia) {
        String actual = datepicker.obtenerFechaSeleccionada();
        assertThat(actual.contains(dia), is(true));
    }

    @When("intento ingresar manualmente una fecha en el campo de texto")
    public void ingresarFechaManual() {
        datepicker.intentarEscribirFecha("20/12/2025");
    }

    @Then("no debería permitirse la edición manual")
    public void validarCampoBloqueado() {
        assertThat(datepicker.obtenerFechaSeleccionada().isEmpty(), is(true));
    }

    @And("solo debería ser posible seleccionar una fecha desde el calendario")
    public void validarSeleccionCalendario() {
        datepicker.abrirCalendario();
        datepicker.seleccionarDia("15");
        String actual = datepicker.obtenerFechaSeleccionada();
        assertThat(actual.contains("15"), is(true));
    }
}

