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

public class EditarMascota implements Task {

    private List<MascotaDatos> datos;

    public EditarMascota(List<MascotaDatos> datos) {
        this.datos = datos;
    }

    public static EditarMascota conDatos(List<MascotaDatos> datos) {
        return Instrumented.instanceOf(EditarMascota.class).withProperties(datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target btnEditar = Target.the("primer botón editar mascota")
                .located(By.cssSelector(
                    "tbody[data-testid='lista-mascotas'] tr:first-child .btn-edit"));

        actor.attemptsTo(
            Click.on(btnEditar),
            Enter.theValue(datos.get(0).getNombre()).into(INPUT_NOMBRE)
        );

        String especie = datos.get(0).getEspecie();
        String raza = datos.get(0).getRaza();

        if (especie != null && !especie.isEmpty()) {
            actor.attemptsTo(
                SelectFromOptions.byVisibleText(especie).from(SELECT_ESPECIE)
            );
        }

        if (raza != null && !raza.isEmpty()) {
            Target opcionRaza = Target.the("opción raza: " + raza)
                    .located(By.xpath(
                        "//label[contains(.,'Raza')]//select/option[normalize-space(.)='" + raza + "']"));
            actor.attemptsTo(
                WaitUntil.the(opcionRaza, isVisible()).forNoMoreThan(15).seconds(),
                SelectFromOptions.byVisibleText(raza).from(SELECT_RAZA)
            );
        }

        actor.attemptsTo(Click.on(BTN_GUARDAR));
    }
}
