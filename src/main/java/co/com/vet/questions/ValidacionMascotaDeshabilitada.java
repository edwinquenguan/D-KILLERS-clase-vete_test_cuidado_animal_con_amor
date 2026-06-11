package co.com.vet.questions;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ValidacionMascotaDeshabilitada implements Question<Boolean> {

    private String nombre;

    public ValidacionMascotaDeshabilitada(String nombre) {
        this.nombre = nombre;
    }

    public static ValidacionMascotaDeshabilitada paraElNombre(String nombre) {
        return Instrumented.instanceOf(ValidacionMascotaDeshabilitada.class).withProperties(nombre);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        Target badgeInactivo = Target.the("badge Inactivo de mascota " + nombre)
            .located(By.xpath(
                "//tbody[@data-testid='lista-mascotas']" +
                "//tr[td[normalize-space(.)='" + nombre + "']]" +
                "//span[normalize-space(.)='Inactivo']"
            ));
        try {
            return badgeInactivo.resolveFor(actor).isCurrentlyVisible();
        } catch (Exception e) {
            return false;
        }
    }
}
