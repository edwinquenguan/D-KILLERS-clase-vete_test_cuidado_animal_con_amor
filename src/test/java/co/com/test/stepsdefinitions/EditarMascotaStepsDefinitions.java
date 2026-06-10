package co.com.test.stepsdefinitions;

import co.com.vet.models.MascotaDatos;
import co.com.vet.questions.ValidacionMascota;
import co.com.vet.tasks.EditarMascota;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class EditarMascotaStepsDefinitions {

    @Cuando("edita la primera mascota de la lista con nuevos datos")
    public void editaLaPrimeraMascota(List<MascotaDatos> datos) {
        theActorInTheSpotlight().wasAbleTo(EditarMascota.conDatos(datos));
        theActorInTheSpotlight().remember("nombreMascotaEditada", datos.get(0).getNombre());
    }

    @Entonces("la mascota editada debería aparecer en la lista")
    public void laMascotaEditadaDeberiaAparecerEnLaLista() {
        String nombre = theActorInTheSpotlight().recall("nombreMascotaEditada");
        theActorInTheSpotlight()
            .should(seeThat(ValidacionMascota.apareceEnLaLista(nombre), is(true)));
    }
}
