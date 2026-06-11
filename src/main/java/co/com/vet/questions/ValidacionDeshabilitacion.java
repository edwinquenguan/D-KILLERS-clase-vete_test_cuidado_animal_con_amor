package co.com.vet.questions;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ValidacionDeshabilitacion implements Question<Boolean> {

    private String nombre;

    public ValidacionDeshabilitacion(String nombre) {
        this.nombre = nombre;
    }

    public static ValidacionDeshabilitacion paraElNombre(String nombre) {
        return Instrumented.instanceOf(ValidacionDeshabilitacion.class).withProperties(nombre);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        Target badgeActivo = Target.the("badge Activo del propietario " + nombre)
            .located(By.xpath(
                "//tbody[@data-testid='lista-duenos']" +
                "//tr[td[contains(normalize-space(.), '" + nombre + "')]]" +
                "//span[normalize-space(.)='Activo']"
            ));
        try {
            return badgeActivo.resolveFor(actor).isCurrentlyVisible();
        } catch (Exception e) {
            return false;
        }
    }
}
