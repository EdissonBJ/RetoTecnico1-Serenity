package co.com.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class DatepickerPage extends PageObject {

    @FindBy(css = ".demo-frame")
    WebElement iframeDemo;

    @FindBy(id = "datepicker")
    WebElement campoFecha;

    @FindBy(css = ".ui-datepicker-next")
    WebElement botonSiguienteMes;

    public void abrirPagina() {
        getDriver().get("https://jqueryui.com/datepicker/");
    }

    public void cambiarAlIframe() {
        getDriver().switchTo().frame(iframeDemo);
    }

    public void abrirCalendario() {
        campoFecha.click();
    }

    public void seleccionarDia(String dia) {
        getDriver().findElement(
                By.xpath("//div[@id='ui-datepicker-div']//a[@data-date='" + dia + "']")
        ).click();
    }

    public void navegarAlProximoMes() {
        botonSiguienteMes.click();
    }

    public String obtenerFechaSeleccionada() {
        return campoFecha.getAttribute("value");
    }

    public void intentarEscribirFecha(String fecha) {
        campoFecha.clear();
        campoFecha.sendKeys(fecha);
    }
}
