public class Main {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.name = "Likith";
        p1.age = 23;

        System.out.println("Name: " + p1.name);
        System.out.println("Age: " + p1.age);

        p1.display();
        DefaultConstructor defaultConstructor = new DefaultConstructor();

        ParametrizedConstructor parametrizedConstructor = new ParametrizedConstructor(10, 10);
        parametrizedConstructor.sum();

        Car car1 = new Car("Toyota");
        Car car2 = new Car();

        System.out.println(car1.toString());
        System.out.println(car2.toString());

        Dog dog = new Dog();
        dog.bark();
        dog.eat();

        Son son = new Son();

        son.grandfather();
        son.father();
        son.son();

        Parent parent = new Parent();
        parent.message();

        Child child = new Child();
        child.message();

        AddOverloading addOverloading = new AddOverloading();
        addOverloading.add(10, 10);
        addOverloading.add(10, 10, 10);
    }
}
