package co.com.vet.tasks;

import co.com.vet.models.MascotaDatos;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import java.util.List;

import static co.com.vet.userinterfaces.PaginaMascotas.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CrearMascota implements Task {

    private List<MascotaDatos> datos;

    public CrearMascota(List<MascotaDatos> datos) {
        this.datos = datos;
    }

    public static CrearMascota conDatos(List<MascotaDatos> datos) {
        return Instrumented.instanceOf(CrearMascota.class).withProperties(datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String nombre = datos.get(0).getNombre();
        String propietario = datos.get(0).getPropietario();
        String especie = datos.get(0).getEspecie();
        String raza = datos.get(0).getRaza();

        Target opcionOwner = Target.the("opción propietario: " + propietario)
                .located(By.xpath(
                    "//select[@data-testid='dueno']/option[normalize-space(.)='" + propietario + "']"));
        Target opcionRaza = Target.the("opción raza: " + raza)
                .located(By.xpath(
                    "//label[contains(.,'Raza')]//select/option[normalize-space(.)='" + raza + "']"));
        Target mascotaEnLista = Target.the("mascota " + nombre + " en lista")
                .located(By.xpath(
                    "//tbody[@data-testid='lista-mascotas']//td[contains(normalize-space(.), '" + nombre + "')]"
                ));

        actor.attemptsTo(
            Click.on(INPUT_NOMBRE),
            Enter.theValue(nombre).into(INPUT_NOMBRE),
            WaitUntil.the(opcionOwner, isVisible()).forNoMoreThan(15).seconds(),
            SelectFromOptions.byVisibleText(propietario).from(SELECT_OWNER),
            SelectFromOptions.byVisibleText(especie).from(SELECT_ESPECIE),
            WaitUntil.the(opcionRaza, isVisible()).forNoMoreThan(15).seconds(),
            SelectFromOptions.byVisibleText(raza).from(SELECT_RAZA),
            Enter.theValue("2020-01-01").into(INPUT_BIRTHDATE),
            SelectFromOptions.byVisibleText("Macho").from(SELECT_SEXO),
            Enter.theValue("Negro").into(INPUT_COLOR),
            Enter.theValue("5.0").into(INPUT_PESO),
            Click.on(BTN_GUARDAR),
            WaitUntil.the(mascotaEnLista, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
