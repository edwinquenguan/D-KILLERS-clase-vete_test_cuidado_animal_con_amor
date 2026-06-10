package co.com.test.runners;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/editarSubcategoria.feature",
        glue = {
                "co.com.test.stepsdefinitions",
                "org.example.utils.hooks",
                "net.serenitybdd.cucumber.actors"
        },
        plugin = {"pretty", "html:target/cucumber-reports"},
        snippets = SnippetType.CAMELCASE
)

public class editarSubcategoria {
}
