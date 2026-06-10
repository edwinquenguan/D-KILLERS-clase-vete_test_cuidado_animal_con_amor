package co.com.vet.tasks;

import co.com.vet.models.CredencialesLogin;
import co.com.vet.utils.hooks.SesionVariable;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.Arrays;
import java.util.List;

import static co.com.vet.userinterfaces.PaginaLogin.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class Autenticarse implements Task {

    private List<CredencialesLogin> credenciales;

    public Autenticarse(List<CredencialesLogin> credenciales) {
        this.credenciales = credenciales;
    }

    public static Autenticarse conCredenciales(List<CredencialesLogin> credenciales) {
        return Instrumented.instanceOf(Autenticarse.class).withProperties(credenciales);
    }

    public static Autenticarse conCredencialesDefault() {
        CredencialesLogin creds = new CredencialesLogin();
        creds.setEmail("admin@cuidadoanimal.com");
        creds.setPassword("admin123");
        return Instrumented.instanceOf(Autenticarse.class).withProperties(Arrays.asList(creds));
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(INPUT_EMAIL),
            Enter.theValue(credenciales.get(0).getEmail()).into(INPUT_EMAIL),
            Click.on(INPUT_PASSWORD),
            Enter.theValue(credenciales.get(0).getPassword()).into(INPUT_PASSWORD),
            Click.on(BTN_ENTRAR)
        );
        theActorInTheSpotlight().remember(SesionVariable.email.toString(),
            credenciales.get(0).getEmail());
    }
}
