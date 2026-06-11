package co.com.vet.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HabilitarDueno implements Task {

    private String nombreCompleto;

    public HabilitarDueno(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public static HabilitarDueno conNombre(String nombreCompleto) {
        return Instrumented.instanceOf(HabilitarDueno.class).withProperties(nombreCompleto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target btnHabilitar = Target.the("botón habilitar de " + nombreCompleto)
                .located(By.xpath(
                    "(//tbody[@data-testid='lista-duenos']" +
                    "//tr[td[contains(normalize-space(.), '" + nombreCompleto + "')]]" +
                    "//button[contains(normalize-space(.), 'Habilitar')])[1]"
                ));
        Target btnConfirmar = Target.the("botón confirmar diálogo")
                .located(By.xpath("//button[normalize-space(.)='Confirmar']"));
        actor.attemptsTo(
            Click.on(btnHabilitar),
            Click.on(btnConfirmar)
        );
    }
}
