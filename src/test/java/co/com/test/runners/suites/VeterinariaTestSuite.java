package co.com.test.runners.suites;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    GestionDuenosTestSuite.class,
    GestionMascotasTestSuite.class,
    GestionCitasTestSuite.class
})
public class VeterinariaTestSuite {
}
