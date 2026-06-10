package co.com.test.stepsdefinitions;

import co.com.vet.tasks.AbrirPagina;
import co.com.vet.tasks.Autenticarse;
import co.com.vet.tasks.NavegarA;
import cucumber.api.java.es.Dado;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CommonStepsDefinitions {

    @Dado("que el usuario está autenticado en el sistema")
    public void queElUsuarioEstaAutenticado() {
        theActorInTheSpotlight().wasAbleTo(
            AbrirPagina.laPaginaDeLogin(),
            Autenticarse.conCredencialesDefault()
        );
    }

    @Dado("que el usuario está en la página de propietarios")
    public void queElUsuarioEstaEnPaginaDePropietarios() {
        theActorInTheSpotlight().wasAbleTo(NavegarA.laPagina("/duenos"));
    }

    @Dado("que el usuario está en la página de mascotas")
    public void queElUsuarioEstaEnPaginaDeMascotas() {
        theActorInTheSpotlight().wasAbleTo(NavegarA.laPagina("/mascotas"));
    }

    @Dado("que el usuario está en la página de citas")
    public void queElUsuarioEstaEnPaginaDeCitas() {
        theActorInTheSpotlight().wasAbleTo(NavegarA.laPagina("/citas"));
    }

    @Dado("que el usuario está en la página de consultas")
    public void queElUsuarioEstaEnPaginaDeConsultas() {
        theActorInTheSpotlight().wasAbleTo(NavegarA.laPagina("/consultas"));
    }
}
