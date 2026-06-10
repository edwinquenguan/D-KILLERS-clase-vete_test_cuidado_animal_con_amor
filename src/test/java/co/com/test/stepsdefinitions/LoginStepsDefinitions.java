package co.com.test.stepsdefinitions;

import co.com.vet.models.CredencialesLogin;
import co.com.vet.questions.ValidacionLogin;
import co.com.vet.tasks.AbrirPagina;
import co.com.vet.tasks.Autenticarse;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class LoginStepsDefinitions {

    @Dado("que el usuario está en la página de inicio de sesión")
    public void queElUsuarioEstaEnPaginaDeLogin() {
        theActorInTheSpotlight().wasAbleTo(AbrirPagina.laPaginaDeLogin());
    }

    @Cuando("el usuario ingresa credenciales válidas")
    public void elUsuarioIngresaCredencialesValidas(List<CredencialesLogin> credenciales) {
        theActorInTheSpotlight().wasAbleTo(Autenticarse.conCredenciales(credenciales));
    }

    @Entonces("el usuario debería estar en la página de mascotas")
    public void elUsuarioDeberiaEstarEnPaginaDeMascotas() {
        theActorInTheSpotlight()
            .should(seeThat(ValidacionLogin.estaEnPaginaMascotas(), is(true)));
    }
}
