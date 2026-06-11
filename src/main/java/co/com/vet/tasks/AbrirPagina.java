package co.com.vet.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirPagina implements Task {

    public static AbrirPagina laPaginaDeLogin() {
        return Instrumented.instanceOf(AbrirPagina.class).withProperties();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target inputEmail = Target.the("campo email de login")
                .located(By.cssSelector("[data-testid='email']"));
        actor.attemptsTo(
            Open.url("http://localhost/login"),
            WaitUntil.the(inputEmail, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}
