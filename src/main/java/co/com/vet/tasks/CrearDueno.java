package co.com.vet.tasks;

import co.com.vet.models.DuenoDatos;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.List;

import static co.com.vet.userinterfaces.PaginaDuenos.*;

public class CrearDueno implements Task {

    private List<DuenoDatos> datos;

    public CrearDueno(List<DuenoDatos> datos) {
        this.datos = datos;
    }

    public static CrearDueno conDatos(List<DuenoDatos> datos) {
        return Instrumented.instanceOf(CrearDueno.class).withProperties(datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(INPUT_NOMBRE),
            Enter.theValue(datos.get(0).getNombre()).into(INPUT_NOMBRE),
            Click.on(INPUT_PRIMER_APELLIDO),
            Enter.theValue(datos.get(0).getPrimerApellido()).into(INPUT_PRIMER_APELLIDO),
            Click.on(BTN_GUARDAR)
        );
    }
}
