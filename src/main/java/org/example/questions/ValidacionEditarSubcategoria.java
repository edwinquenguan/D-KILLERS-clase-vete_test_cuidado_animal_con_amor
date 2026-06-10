package org.example.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.userinterfaces.PaginaProductos;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import static org.example.userinterfaces.editarSubcategoria.MENSAJE_DE_CONFIRMACION;

public class ValidacionEditarSubcategoria implements Question<Boolean>{

    private static final Logger logger =
            LoggerFactory.getLogger(ValidacionEditarSubcategoria.class);

    private static final String MENSAJE_ESPERADO = "Subcategoria editada con éxito!";

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            actor.attemptsTo(
                    WaitUntil.the(MENSAJE_DE_CONFIRMACION, isVisible())
                            .forNoMoreThan(3).seconds()
            );
            WaitUntil.the(PaginaProductos.MENSAJE_DE_CONFIRMACION, isVisible())
                    .forNoMoreThan(2).seconds();
            String texto = Text.of(MENSAJE_DE_CONFIRMACION).viewedBy(actor).asString().trim();
            logger.info("Texto obtenido: {}", texto);
            return MENSAJE_ESPERADO.equalsIgnoreCase(texto);
        } catch (Exception e) {
            logger.error("Elemento no encontrado: {}", e.getMessage());
            return false;
        }
    }
}
