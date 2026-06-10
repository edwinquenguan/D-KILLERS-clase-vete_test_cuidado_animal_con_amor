package co.com.vet.questions;

import co.com.vet.userinterfaces.PaginaMascotas;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidacionMascota implements Question<Boolean> {

    private String nombre;

    public ValidacionMascota(String nombre) {
        this.nombre = nombre;
    }

    public static ValidacionMascota apareceEnLaLista(String nombre) {
        return Instrumented.instanceOf(ValidacionMascota.class).withProperties(nombre);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String texto = PaginaMascotas.TABLA_MASCOTAS.resolveFor(actor).getText();
        return texto.contains(nombre);
    }
}
