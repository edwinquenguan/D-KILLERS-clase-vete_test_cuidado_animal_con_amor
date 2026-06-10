package co.com.vet.questions;

import co.com.vet.userinterfaces.PaginaDuenos;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidacionDueno implements Question<Boolean> {

    private String nombre;

    public ValidacionDueno(String nombre) {
        this.nombre = nombre;
    }

    public static ValidacionDueno apareceEnLaLista(String nombre) {
        return Instrumented.instanceOf(ValidacionDueno.class).withProperties(nombre);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String texto = PaginaDuenos.TABLA_DUENOS.resolveFor(actor).getText();
        return texto.contains(nombre);
    }
}
