package sept29;

class A {
    int x = 10;

    A() {
        show();
    }

    void show() {
        System.out.println("A " + x);
    }
}

class B extends A {
    int x = 20;

    B() {
        System.out.println("B Constructor");
    }

    void show() {
        System.out.println("B " + x);
    }
}

class Test {
    public static void main(String[] args) {
        B obj = new B();
        System.out.println(obj.x);
    }
}
