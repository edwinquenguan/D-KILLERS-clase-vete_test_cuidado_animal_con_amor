package co.com.vet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class PaginaMascotas extends PageObject {
    public static final Target INPUT_NOMBRE =
        Target.the("campo nombre mascota").located(By.cssSelector("[data-testid='nombre']"));
    public static final Target SELECT_OWNER =
        Target.the("selector propietario").located(By.cssSelector("[data-testid='owner']"));
    public static final Target SELECT_ESPECIE =
        Target.the("selector especie").located(By.xpath("//label[contains(.,'Especie')]//select"));
    public static final Target SELECT_RAZA =
        Target.the("selector raza").located(By.xpath("//label[contains(.,'Raza')]//select"));
    public static final Target BTN_GUARDAR =
        Target.the("botón guardar mascota").located(By.cssSelector("[data-testid='guardar']"));
    public static final Target TABLA_MASCOTAS =
        Target.the("tabla de mascotas").located(By.cssSelector("[data-testid='lista-mascotas']"));
}
