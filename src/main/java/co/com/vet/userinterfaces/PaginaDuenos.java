package co.com.vet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class PaginaDuenos extends PageObject {
    public static final Target INPUT_NOMBRE =
        Target.the("campo nombre propietario").located(By.cssSelector("[data-testid='nombre']"));
    public static final Target INPUT_PRIMER_APELLIDO =
        Target.the("campo primer apellido").located(By.cssSelector("[data-testid='first_surname']"));
    public static final Target BTN_GUARDAR =
        Target.the("botón guardar propietario").located(By.cssSelector("[data-testid='guardar']"));
    public static final Target TABLA_DUENOS =
        Target.the("tabla de propietarios").located(By.cssSelector("[data-testid='lista-duenos']"));
}
