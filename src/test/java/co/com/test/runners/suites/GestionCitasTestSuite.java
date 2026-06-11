package co.com.test.runners.suites;

import co.com.test.runners.VerCitasRunner;
import co.com.test.runners.VerConsultasRunner;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    VerCitasRunner.class,
    VerConsultasRunner.class
})
public class GestionCitasTestSuite {
}
