class Grandfather {
    void grandfather() {
        System.out.println("I am the Grandfather.");
    }
}

class Father extends Grandfather {
    void father() {
        System.out.println("I am the Father.");
    }
}

class Son extends Father {
    void son() {
        System.out.println("I am the Son.");
    }
}