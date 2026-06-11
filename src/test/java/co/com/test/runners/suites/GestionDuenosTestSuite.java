package co.com.test.runners.suites;

import co.com.test.runners.LoginRunner;
import co.com.test.runners.CrearDuenoRunner;
import co.com.test.runners.EditarDuenoRunner;
import co.com.test.runners.DeshabilitarDuenoRunner;
import co.com.test.runners.HabilitarDuenoRunner;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    LoginRunner.class,
    CrearDuenoRunner.class,
    EditarDuenoRunner.class,
    DeshabilitarDuenoRunner.class,
    HabilitarDuenoRunner.class
})
public class GestionDuenosTestSuite {
}
