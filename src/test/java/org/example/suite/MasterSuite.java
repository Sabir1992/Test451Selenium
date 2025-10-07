package org.example.suite;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        TestSuite.class,
        TestSuite2.class,

})
public class MasterSuite {
}
