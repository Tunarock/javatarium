package operations;

public class ExpressionType {

    public static void main(String[] args) {
        byte b = 1;
        short s = 1;
        int i = 1;
        long l = 1;

        float f = 1.0F;
        double d = 1.0;

        char c = 1;

//        byte intExpressionType = b + b; COMPILATION ERROR: can't assign to byte, int required
        int intExpressionType = b + b;
        int intExpressionType2 = s + s;
        int intExpressionType3 = b + i + c;

//        int longExpressionType = i + l; COMPILATION ERROR: can't assign to int, long required
        long longExpressionType = i + l;

//        long floatExpressionType = l + f; COMPILATION ERROR: can't assign to int, long required
        float floatExpressionType = l + f;

//        float doubleExpressionType = f + d; COMPILATION ERROR: can't assign to float, double required
        double doubleExpressionType = f + d;

        System.out.println(10 / 3); // 3
        System.out.println(10.0 / 3); // 3.3333333333333335

        System.out.println("Hello " + 1); // Hello 1
        System.out.println("Hello " + null); // Hello null

    }

}