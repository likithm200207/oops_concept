class Parent {
    void message() {
        System.out.println("This is the message from the Parent class");
    }
}

class Child extends Parent {

    @Override
    void message() {
        System.out.println("This is the overridden message from the Child class");
    }
}
