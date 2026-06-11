package co.com.test.stepsdefinitions;

import co.com.vet.models.MascotaDatos;
import co.com.vet.questions.ValidacionMascotaDeshabilitada;
import co.com.vet.tasks.CrearMascota;
import co.com.vet.tasks.DeshabilitarMascota;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;
import cucumber.api.java.es.Y;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class DeshabilitarMascotaStepsDefinitions {

    @Y("existe una mascota para deshabilitar")
    public void existeUnaMascotaParaDeshabilitar(List<MascotaDatos> datos) {
        theActorInTheSpotlight().wasAbleTo(CrearMascota.conDatos(datos));
        theActorInTheSpotlight().remember("mascotaDeshabilitar", datos.get(0).getNombre());
    }

    @Cuando("el usuario deshabilita la mascota recién creada")
    public void elUsuarioDeshabilitaLaMascota() {
        String nombre = theActorInTheSpotlight().recall("mascotaDeshabilitar");
        theActorInTheSpotlight().wasAbleTo(DeshabilitarMascota.conNombre(nombre));
    }

    @Entonces("la mascota debería aparecer como inactiva en la lista")
    public void laMascotaDeberiaAparecerComoInactivaEnLaLista() {
        String nombre = theActorInTheSpotlight().recall("mascotaDeshabilitar");
        theActorInTheSpotlight()
            .should(seeThat(ValidacionMascotaDeshabilitada.paraElNombre(nombre), is(true)));
    }
}
