package org.example.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class editarSubcategoria extends PageObject {


    public static final Target BTN_SUBCATEGORIA =
            Target.the("Botón  subcategoría")
                    .located(By.id("subcategories-desktop-aside-button"));


    public static final Target BTN_EDITAR_SUBCATEGORIA =
            Target.the("Botón editar subcategoría")
                    .located(By.id("edit-subcategory-1-button"));

    public static final Target SELECT_CATEGORIA =
            Target.the("Selector categoría")
                    .located(By.id("categories-menu"));

    public static final Target OPCION_SELECT_CATEGORIA =
            Target.the("Selector categoría")
                    .located(By.id("subcategories-menu-3-option"));

    public static final Target INPUT_NOMBRE =
            Target.the("Campo nombre")
                    .located(By.id("name"));

    public static final Target BTN_CREAR =
            Target.the("Botón crear")
                    .located(By.id("confirm-button "));

    public static final Target MENSAJE_DE_CONFIRMACION =
            Target.the("Mensaje de confirmación")
                    .located(By.id("confirm-title"));
}
