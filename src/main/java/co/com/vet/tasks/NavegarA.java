package co.com.vet.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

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
        Target enlaceNav = Target.the("enlace de navegación " + ruta)
                .located(By.cssSelector("a[href='/dashboard" + ruta + "']"));
        Target contenido = Target.the("contenido de página " + ruta)
                .located(By.cssSelector(selectorDePagina(ruta)));
        actor.attemptsTo(
            Click.on(enlaceNav),
            WaitUntil.the(contenido, isVisible()).forNoMoreThan(20).seconds()
        );
    }

    private static String selectorDePagina(String ruta) {
        if (ruta.contains("duenos"))   return "[data-testid='lista-duenos']";
        if (ruta.contains("mascotas")) return "[data-testid='lista-mascotas']";
        if (ruta.contains("citas"))    return "[data-testid='lista-citas-admin']";
        return "[data-testid^='lista-']";
    }
}
