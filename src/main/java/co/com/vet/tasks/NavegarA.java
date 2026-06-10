package co.com.vet.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class NavegarA implements Task {

    private String ruta;

    public NavegarA(String ruta) {
        this.ruta = ruta;
    }

    public static NavegarA laPagina(String ruta) {
        return Instrumented.instanceOf(NavegarA.class).withProperties(ruta);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target enlace = Target.the("enlace de navegación a " + ruta)
                .located(By.cssSelector("a[href='" + ruta + "']"));
        actor.attemptsTo(Click.on(enlace));
    }
}
