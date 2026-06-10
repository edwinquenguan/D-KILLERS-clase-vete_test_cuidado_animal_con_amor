package co.com.vet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class PaginaConsultas extends PageObject {
    public static final Target CONTENEDOR_CONSULTAS =
        Target.the("contenedor de consultas").located(By.xpath(
            "//*[@data-testid='lista-consultas'] | //h1 | //h2"
        ));
}
