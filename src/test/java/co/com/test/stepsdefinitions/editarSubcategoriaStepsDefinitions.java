package co.com.test.stepsdefinitions;


import org.example.tasks.EditarSubcategoria;
import org.example.models.CredencialesEditarSubcategoria;

import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;
import java.util.List;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;


public class editarSubcategoriaStepsDefinitions {



    @Cuando("^se modifican los datos de la subcategoria$")
    public void seModificanLosDatosDeLaSubcategoria(
            List<CredencialesEditarSubcategoria>credenciales) {
        theActorInTheSpotlight()
                .attemptsTo(EditarSubcategoria.editarSubcategoria(credenciales));

    }

    @Entonces("^el sistema confirma que la subcategoria fue editada correctamente$")
    public void elSistemaConfirmaQueLaSubcategoriaFueEditadaCorrectamente() {
        // Write code here that turns the phrase above into concrete actions

   }
}
