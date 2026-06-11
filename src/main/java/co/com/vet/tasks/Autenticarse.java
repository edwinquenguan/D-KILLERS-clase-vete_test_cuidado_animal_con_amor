package co.com.vet.tasks;

import co.com.vet.models.CredencialesLogin;
import co.com.vet.utils.hooks.SesionVariable;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

import static co.com.vet.userinterfaces.PaginaLogin.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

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
        Target dashboardCargado = Target.the("tabla mascotas del dashboard")
                .located(By.cssSelector("[data-testid='lista-mascotas']"));

        actor.attemptsTo(
            Click.on(INPUT_EMAIL),
            Enter.theValue(credenciales.get(0).getEmail()).into(INPUT_EMAIL),
            Click.on(INPUT_PASSWORD),
            Enter.theValue(credenciales.get(0).getPassword()).into(INPUT_PASSWORD),
            Click.on(BTN_ENTRAR)
        );

        // Give the API time to respond, then check for rate-limit error (HTTP 429)
        try { Thread.sleep(3000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver.getCurrentUrl().contains("/login")) {
            List<WebElement> errores = driver.findElements(By.cssSelector("[data-testid='error']"));
            if (!errores.isEmpty()) {
                // Rate-limited: wait for the limiter window to reset, then retry
                try { Thread.sleep(35000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                actor.attemptsTo(Click.on(BTN_ENTRAR));
            }
        }

        actor.attemptsTo(
            WaitUntil.the(dashboardCargado, isVisible()).forNoMoreThan(40).seconds()
        );
        theActorInTheSpotlight().remember(SesionVariable.email.toString(),
            credenciales.get(0).getEmail());
    }
}
