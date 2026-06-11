package co.com.vet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class PaginaDuenos extends PageObject {
    public static final Target INPUT_NOMBRE =
        Target.the("campo nombre propietario").located(By.cssSelector("[data-testid='nombre']"));
    public static final Target INPUT_PRIMER_APELLIDO =
        Target.the("campo primer apellido").located(By.cssSelector("[data-testid='first_surname']"));
    public static final Target INPUT_TELEFONO =
        Target.the("campo teléfono propietario").located(By.cssSelector("[data-testid='telefono']"));
    public static final Target INPUT_EMAIL =
        Target.the("campo email propietario").located(By.cssSelector("[data-testid='email-dueno']"));
    public static final Target SELECT_CIUDAD =
        Target.the("selector ciudad propietario").located(By.cssSelector("[data-testid='ciudad']"));
    public static final Target INPUT_DIRECCION =
        Target.the("campo dirección propietario").located(By.cssSelector("[data-testid='direccion']"));
    public static final Target BTN_GUARDAR =
        Target.the("botón guardar propietario").located(By.cssSelector("[data-testid='guardar']"));
    public static final Target TABLA_DUENOS =
        Target.the("tabla de propietarios").located(By.cssSelector("[data-testid='lista-duenos']"));
}
