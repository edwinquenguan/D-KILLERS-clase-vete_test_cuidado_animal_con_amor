package co.com.test.stepsdefinitions;

import co.com.vet.questions.ValidacionConsultas;
import cucumber.api.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class VerConsultasStepsDefinitions {

    @Entonces("la página de consultas debería mostrar el título correctamente")
    public void laPaginaDeConsultasDeberiaCargar() {
        theActorInTheSpotlight()
            .should(seeThat(ValidacionConsultas.paginaCargada(), is(true)));
    }
}
