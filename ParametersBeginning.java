public class ParametersBeginning {
    public static void main(String[] args) {
        //someName(42,1.0)
        someName(42/8, 1.0*4/3+7);
        someName(2, 45);
        System.out.println(anotherOne(anotherOne(42, 1.0), anotherOne(5, 2.0)));
    }

    //First use of parameters
    //Sorta like variables
    public static void someName(int paramOne, double paramSize) {
        //local variables
        String hello;
        hello = "Hello!@";
        System.out.println(hello + " paramOne is " + paramOne + " and paramSize is " + paramSize);
    }

    //Another method
    public static int anotherOne(int size, double howMany) {
        return (int) (size * howMany);
    }
}

