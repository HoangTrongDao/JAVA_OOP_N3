package maytinhtay;

public class maytinhjava {
    public double tinhToan(double so1, double so2, String phepTinh) {
        switch (phepTinh) {
            case "+":
                return so1 + so2;
            case "-":
                return so1 - so2;
            case "*":
                return so1 * so2;
            case "/":
                if (so2 == 0) {
                    throw new ArithmeticException("Không thể chia cho 0");
                }
                return so1 / so2;
            default:
                return so2;
        }
    }
}
