package co.com.vet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class PaginaCitas extends PageObject {
    public static final Target TABLA_CITAS =
        Target.the("tabla de citas").located(By.cssSelector("[data-testid='lista-citas-admin']"));
}
