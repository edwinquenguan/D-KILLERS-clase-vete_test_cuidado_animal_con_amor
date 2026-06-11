package co.com.test.runners.suites;

import co.com.test.runners.CrearMascotaRunner;
import co.com.test.runners.EditarMascotaRunner;
import co.com.test.runners.DeshabilitarMascotaRunner;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    CrearMascotaRunner.class,
    EditarMascotaRunner.class,
    DeshabilitarMascotaRunner.class
})
public class GestionMascotasTestSuite {
}
