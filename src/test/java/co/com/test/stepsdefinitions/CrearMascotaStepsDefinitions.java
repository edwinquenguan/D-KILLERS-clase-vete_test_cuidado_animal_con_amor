package co.com.test.stepsdefinitions;

import co.com.vet.models.MascotaDatos;
import co.com.vet.questions.ValidacionMascota;
import co.com.vet.tasks.CrearMascota;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class CrearMascotaStepsDefinitions {

    @Cuando("registra una nueva mascota con datos válidos")
    public void registraUnaNuevaMascota(List<MascotaDatos> datos) {
        theActorInTheSpotlight().wasAbleTo(CrearMascota.conDatos(datos));
        theActorInTheSpotlight().remember("nombreMascotaCreada", datos.get(0).getNombre());
    }

    @Entonces("la mascota debería aparecer en la lista")
    public void laMascotaDeberiaAparecerEnLaLista() {
        String nombre = theActorInTheSpotlight().recall("nombreMascotaCreada");
        theActorInTheSpotlight()
            .should(seeThat(ValidacionMascota.apareceEnLaLista(nombre), is(true)));
    }
}
