package q4;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import q2.TriangleTest;
import q3.RETest;

@RunWith(Suite.class)
@SuiteClasses({TriangleTest.class,RETest.class})
public class suiteRunner {

}
