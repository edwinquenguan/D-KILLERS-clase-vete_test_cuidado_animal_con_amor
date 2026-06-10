package co.com.vet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class PaginaLogin extends PageObject {
    public static final Target INPUT_EMAIL =
        Target.the("campo email").located(By.cssSelector("[data-testid='email']"));
    public static final Target INPUT_PASSWORD =
        Target.the("campo contraseña").located(By.cssSelector("[data-testid='password']"));
    public static final Target BTN_ENTRAR =
        Target.the("botón entrar").located(By.cssSelector("[data-testid='entrar']"));
}
