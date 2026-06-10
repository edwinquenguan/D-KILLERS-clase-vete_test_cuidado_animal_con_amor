package co.com.vet.questions;

import co.com.vet.userinterfaces.PaginaDuenos;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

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
        String texto = PaginaDuenos.TABLA_DUENOS.resolveFor(actor).getText();
        return texto.contains(nombre);
    }
}
