package co.com.vet.questions;

import co.com.vet.userinterfaces.PaginaCitas;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidacionCitas implements Question<Boolean> {

    public static ValidacionCitas paginaCargada() {
        return Instrumented.instanceOf(ValidacionCitas.class).withProperties();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return PaginaCitas.TABLA_CITAS.resolveFor(actor).isCurrentlyVisible();
    }
}
