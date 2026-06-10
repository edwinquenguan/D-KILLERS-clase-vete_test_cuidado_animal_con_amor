package co.com.test.stepsdefinitions;

import co.com.vet.questions.ValidacionCitas;
import cucumber.api.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class VerCitasStepsDefinitions {

    @Entonces("la página de citas debería mostrar la tabla de citas agendadas")
    public void laPaginaDeCitasDeberiaCargar() {
        theActorInTheSpotlight()
            .should(seeThat(ValidacionCitas.paginaCargada(), is(true)));
    }
}
