package co.com.vet.questions;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class ValidacionConsultas implements Question<Boolean> {

    public static ValidacionConsultas paginaCargada() {
        return Instrumented.instanceOf(ValidacionConsultas.class).withProperties();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String url = BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
        return url.contains("/consultas");
    }
}
