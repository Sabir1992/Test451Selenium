package org.example.suite;


import org.example.runners.TestRunner;
import org.example.runners.TestRunner2;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        TestRunner2.class,
        TestRunner.class,

})
public class TestSuite2 {
}
