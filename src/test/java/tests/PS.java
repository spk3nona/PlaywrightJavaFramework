package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
public class PS {
    @BeforeMethod
    public void beforeRun()
    {        System.out.println("I am at your place.");
    }
    @AfterMethod
    public void afterRun(){
        System.out.println("Run at the end.");
    }
    public void doThis()
    {
        System.out.println("Please open the door !");
    }
}
