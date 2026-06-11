package co.com.vet.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DeshabilitarDueno implements Task {

    private String nombreCompleto;

    public DeshabilitarDueno(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public static DeshabilitarDueno conNombre(String nombreCompleto) {
        return Instrumented.instanceOf(DeshabilitarDueno.class).withProperties(nombreCompleto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target btnDeshabilitar = Target.the("botón deshabilitar de " + nombreCompleto)
                .located(By.xpath(
                    "(//tbody[@data-testid='lista-duenos']" +
                    "//tr[td[contains(normalize-space(.), '" + nombreCompleto + "')]]" +
                    "//button[contains(@class,'btn-danger')])[1]"
                ));
        Target btnConfirmar = Target.the("botón confirmar diálogo")
                .located(By.xpath("//button[normalize-space(.)='Confirmar']"));
        actor.attemptsTo(
            Click.on(btnDeshabilitar),
            Click.on(btnConfirmar)
        );
    }
}
