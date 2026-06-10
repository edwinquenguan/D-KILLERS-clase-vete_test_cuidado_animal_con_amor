package co.com.vet.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPagina implements Task {

    public static AbrirPagina laPaginaDeLogin() {
        return Instrumented.instanceOf(AbrirPagina.class).withProperties();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url("http://localhost/login"));
    }
}
