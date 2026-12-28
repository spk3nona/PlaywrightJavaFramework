package tests;

import org.testng.annotations.Test;
public class PS1 extends PS {
    @Test
    public void testRun() {
        PS2 ps2 = new PS2(3); // constructor
        int a = 3;
        doThis(); // parent class
        System.out.println(ps2.increment());
        System.out.println(ps2.decrement());
       // tests.PS3 ps3 = new tests.PS3(3);
        System.out.println(ps2.multiplyTwo());
        System.out.println(ps2.multiplyThree());

    }
}
