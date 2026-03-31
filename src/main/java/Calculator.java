
public class Calculator {
    private Adder adder;

    public Calculator(Adder adder) {
        this.adder = adder;
    }

    public int add(int a, int b) {
        return adder.add(a, b);
    }

    public int subtract(int a, int b) {
        return adder.add(a, -b);
    }

    public int multiply(int a, int b) {
        int result = 0;
        if (b < 0) {
            b = -b;
            a = -a;
        }
        for (int i = 0; i < b; i = adder.add(i, 1)) {
            result = adder.add(result, a);
        }
        return result;
    }

    public int divide(int a, int b) {
        int result = 0;

        // 결과가 양수일지 음수일지
        int flag = 0;
        if (a < 0) {
            flag++;
            a = -a;
        }
        if (b < 0){
            flag++;
            b = -b;
        }

        // 나누기
        while (a > 0) {
            a = adder.add(a, -b);
            result++;
        }

        if (flag % 2 == 1) result = -result; // 마지막에
        return result;
    }
}