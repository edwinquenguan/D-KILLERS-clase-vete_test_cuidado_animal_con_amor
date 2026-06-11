package co.com.test.stepsdefinitions;

import co.com.vet.models.DuenoDatos;
import co.com.vet.questions.ValidacionDeshabilitacion;
import co.com.vet.tasks.CrearDueno;
import co.com.vet.tasks.DeshabilitarDueno;
import co.com.vet.tasks.HabilitarDueno;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;
import cucumber.api.java.es.Y;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class HabilitarDuenoStepsDefinitions {

    @Y("existe un propietario deshabilitado previamente")
    public void existeUnPropietarioDeshabilitadoPreviamente(List<DuenoDatos> datos) {
        theActorInTheSpotlight().wasAbleTo(CrearDueno.conDatos(datos));
        String nombreCompleto = datos.get(0).getNombre() + " " + datos.get(0).getPrimerApellido();
        theActorInTheSpotlight().wasAbleTo(DeshabilitarDueno.conNombre(nombreCompleto));
        theActorInTheSpotlight().remember("duenoHabilitar", nombreCompleto);
    }

    @Cuando("el usuario habilita al propietario previamente deshabilitado")
    public void elUsuarioHabilitaAlPropietario() {
        String nombre = theActorInTheSpotlight().recall("duenoHabilitar");
        theActorInTheSpotlight().wasAbleTo(HabilitarDueno.conNombre(nombre));
    }

    @Entonces("el propietario debería volver a estar activo en la lista")
    public void elPropietarioDeberiaVolverAEstarActivoEnLaLista() {
        String nombre = theActorInTheSpotlight().recall("duenoHabilitar");
        theActorInTheSpotlight()
            .should(seeThat(ValidacionDeshabilitacion.paraElNombre(nombre), is(true)));
    }
}
