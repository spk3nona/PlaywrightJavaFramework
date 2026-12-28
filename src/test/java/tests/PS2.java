package tests;

public class PS2 extends PS3{
    int a; // class variable
// default constructor
    public PS2(int a) {// instant variable
        super(a); // parent class constructor is invoked
        this.a = a; // this. - current class variable
    }
    public int increment() {
        a = a + 1;
        return a;
    }
    public int decrement() {
        a = a - 1;
        return a;
    }

}
