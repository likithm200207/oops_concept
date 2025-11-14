public class ParametrizedConstructor {
    int num1;
    int num2;

    ParametrizedConstructor(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public void sum() {
        int sum = num1 + num2;
        System.out.println("The sum of num1 and num2 is: " + sum);
    }
}
