package co.com.test.stepsdefinitions;

import co.com.vet.models.DuenoDatos;
import co.com.vet.questions.ValidacionDueno;
import co.com.vet.tasks.EditarDueno;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class EditarDuenoStepsDefinitions {

    @Cuando("edita el primer propietario de la lista con nuevos datos")
    public void editaElPrimerPropietario(List<DuenoDatos> datos) {
        theActorInTheSpotlight().wasAbleTo(EditarDueno.conDatos(datos));
        String nombreCompleto = datos.get(0).getNombre() + " " + datos.get(0).getPrimerApellido();
        theActorInTheSpotlight().remember("nombreDuenoEditado", nombreCompleto);
    }

    @Entonces("el propietario editado debería aparecer en la lista")
    public void elPropietarioEditadoDeberiaAparecerEnLaLista() {
        String nombre = theActorInTheSpotlight().recall("nombreDuenoEditado");
        theActorInTheSpotlight()
            .should(seeThat(ValidacionDueno.apareceEnLaLista(nombre), is(true)));
    }
}
