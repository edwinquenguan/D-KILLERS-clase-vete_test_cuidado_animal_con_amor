package co.com.vet.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DeshabilitarMascota implements Task {

    private String nombreMascota;

    public DeshabilitarMascota(String nombreMascota) {
        this.nombreMascota = nombreMascota;
    }

    public static DeshabilitarMascota conNombre(String nombreMascota) {
        return Instrumented.instanceOf(DeshabilitarMascota.class).withProperties(nombreMascota);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target btnDeshabilitar = Target.the("botón deshabilitar mascota " + nombreMascota)
                .located(By.xpath(
                    "(//tbody[@data-testid='lista-mascotas']" +
                    "//tr[td[contains(normalize-space(.), '" + nombreMascota + "')]]" +
                    "//button[contains(@class,'btn-danger')])[1]"
                ));
        Target btnConfirmar = Target.the("botón confirmar diálogo")
                .located(By.xpath("//button[normalize-space(.)='Confirmar']"));
        Target badgeInactivo = Target.the("badge Inactivo de mascota " + nombreMascota)
                .located(By.xpath(
                    "//tbody[@data-testid='lista-mascotas']" +
                    "//tr[td[contains(normalize-space(.), '" + nombreMascota + "')]]" +
                    "//span[normalize-space(.)='Inactivo']"
                ));
        actor.attemptsTo(
            Click.on(btnDeshabilitar),
            Click.on(btnConfirmar),
            WaitUntil.the(badgeInactivo, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
