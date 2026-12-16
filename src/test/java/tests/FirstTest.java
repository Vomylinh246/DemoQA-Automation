
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {

    @Test
    public void verifyTestNG() {

        String actual = "Hello Automation";
        String expected = "Hello Automation";

        Assert.assertEquals(actual, expected);

        System.out.println("TestNG is working!");

    }
}
