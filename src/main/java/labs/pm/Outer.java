package labs.pm;

public class Outer {

    public static Inner inner(){
        return new Inner();
    }
    private static int data = 10;

    private static class Inner {
        public void show(){
            System.out.println(data);
        }
    }

    public static void main(String[] args) {
        Outer.Inner inner = new Outer.Inner();
        inner.show();
    }

}

