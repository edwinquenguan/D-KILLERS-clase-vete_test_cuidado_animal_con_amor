package co.com.test.stepsdefinitions;

import co.com.vet.models.DuenoDatos;
import co.com.vet.tasks.AbrirPagina;
import co.com.vet.tasks.Autenticarse;
import co.com.vet.tasks.CrearDueno;
import co.com.vet.tasks.NavegarA;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Y;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import java.util.List;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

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
        theActorInTheSpotlight().wasAbleTo(NavegarA.laPagina("/citas"));
    }

    @Y("existe un propietario registrado para la mascota")
    public void existeUnPropietarioRegistradoParaLaMascota(List<DuenoDatos> datos) {
        String nombreCompleto = datos.get(0).getNombre() + " " + datos.get(0).getPrimerApellido();
        Target filaDueno = Target.the("fila del dueño " + nombreCompleto)
                .located(By.xpath(
                    "//tbody[@data-testid='lista-duenos']//td[contains(normalize-space(.), '" + nombreCompleto + "')]"
                ));
        theActorInTheSpotlight().wasAbleTo(
            CrearDueno.conDatos(datos),
            WaitUntil.the(filaDueno, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
