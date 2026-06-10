package co.com.test.stepsdefinitions;

import co.com.vet.models.DuenoDatos;
import co.com.vet.questions.ValidacionDeshabilitacion;
import co.com.vet.tasks.CrearDueno;
import co.com.vet.tasks.DeshabilitarDueno;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;
import cucumber.api.java.es.Y;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class DeshabilitarDuenoStepsDefinitions {

    @Y("existe un propietario para deshabilitar")
    public void existeUnPropietarioParaDeshabilitar(List<DuenoDatos> datos) {
        theActorInTheSpotlight().wasAbleTo(CrearDueno.conDatos(datos));
        String nombreCompleto = datos.get(0).getNombre() + " " + datos.get(0).getPrimerApellido();
        theActorInTheSpotlight().remember("duenoDeshabilitar", nombreCompleto);
    }

    @Cuando("el usuario deshabilita al propietario recién creado")
    public void elUsuarioDeshabilitaAlPropietario() {
        String nombreCompleto = theActorInTheSpotlight().recall("duenoDeshabilitar");
        theActorInTheSpotlight().wasAbleTo(DeshabilitarDueno.conNombre(nombreCompleto));
    }

    @Entonces("el propietario no debería estar en la lista activa")
    public void elPropietarioNoDeberiaEstarEnLaLista() {
        String nombreCompleto = theActorInTheSpotlight().recall("duenoDeshabilitar");
        theActorInTheSpotlight()
            .should(seeThat(ValidacionDeshabilitacion.paraElNombre(nombreCompleto), is(false)));
    }
}
