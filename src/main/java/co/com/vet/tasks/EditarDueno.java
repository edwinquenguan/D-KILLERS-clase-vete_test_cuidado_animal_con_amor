package co.com.vet.tasks;

import co.com.vet.models.DuenoDatos;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.Keys;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import java.util.List;

import static co.com.vet.userinterfaces.PaginaDuenos.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EditarDueno implements Task {

    private List<DuenoDatos> datos;

    public EditarDueno(List<DuenoDatos> datos) {
        this.datos = datos;
    }

    public static EditarDueno conDatos(List<DuenoDatos> datos) {
        return Instrumented.instanceOf(EditarDueno.class).withProperties(datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target btnEditar = Target.the("primer botón editar propietario")
                .located(By.cssSelector(
                    "tbody[data-testid='lista-duenos'] tr:first-child .btn-edit"));
        actor.attemptsTo(
            Click.on(btnEditar),
            WaitUntil.the(INPUT_NOMBRE, isVisible()).forNoMoreThan(10).seconds(),
            Enter.theValue(Keys.chord(Keys.CONTROL, "a") + datos.get(0).getNombre()).into(INPUT_NOMBRE),
            Enter.theValue(Keys.chord(Keys.CONTROL, "a") + datos.get(0).getPrimerApellido()).into(INPUT_PRIMER_APELLIDO),
            Click.on(BTN_GUARDAR)
        );
    }
}
