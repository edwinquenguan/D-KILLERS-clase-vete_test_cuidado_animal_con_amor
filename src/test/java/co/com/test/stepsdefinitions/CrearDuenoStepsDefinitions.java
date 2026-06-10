package co.com.test.stepsdefinitions;

import co.com.vet.models.DuenoDatos;
import co.com.vet.questions.ValidacionDueno;
import co.com.vet.tasks.CrearDueno;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class CrearDuenoStepsDefinitions {

    @Cuando("registra un nuevo propietario con datos válidos")
    public void registraUnNuevoPropietario(List<DuenoDatos> datos) {
        theActorInTheSpotlight().wasAbleTo(CrearDueno.conDatos(datos));
        String nombreCompleto = datos.get(0).getNombre() + " " + datos.get(0).getPrimerApellido();
        theActorInTheSpotlight().remember("nombreDuenoCreado", nombreCompleto);
    }

    @Entonces("el propietario debería aparecer en la lista")
    public void elPropietarioDeberiaAparecerEnLaLista() {
        String nombre = theActorInTheSpotlight().recall("nombreDuenoCreado");
        theActorInTheSpotlight()
            .should(seeThat(ValidacionDueno.apareceEnLaLista(nombre), is(true)));
    }
}
