import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Formatter;
import java.util.Locale;

class TaylorLn {
    public static BigDecimal compLn(BigDecimal x, int k) {
        BigDecimal epsilon = BigDecimal.ONE.scaleByPowerOfTen(-k);
        BigDecimal sum = BigDecimal.ZERO;
        BigDecimal t = x.subtract(BigDecimal.ONE);
        BigInteger n = BigInteger.ONE;
        MathContext mc = new MathContext(k + 5, RoundingMode.HALF_UP);
        while (t.abs().compareTo(epsilon) >= 0) {
            sum = sum.add(t, mc);
            n = n.add(BigInteger.ONE);
            BigDecimal factor = x.subtract(BigDecimal.ONE, mc)
                    .multiply(new BigDecimal(n.subtract(BigInteger.ONE)), mc)
                    .divide(new BigDecimal(n), mc)
                    .negate();
            t = t.multiply(factor, mc);
        }
        return sum;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        BigDecimal x;
        int k;

        while (true) {
            System.out.print("Введите x (0 < x < 2): ");
            try {
                x = new BigDecimal(br.readLine().trim());
                if (x.compareTo(BigDecimal.ZERO) > 0 && x.compareTo(new BigDecimal("2")) < 0) {
                    break;
                }
            } catch (NumberFormatException e) {}
            System.out.println("Ошибка: x должно быть действительным числом в диапазоне (0; 2).");
        }

        while (true) {
            System.out.print("Введите k (натуральное число): ");
            try {
                k = Integer.parseInt(br.readLine().trim());
                if (k > 0) {
                    break;
                }
            } catch (NumberFormatException e) {}
            System.out.println("Ошибка: k должно быть натуральным числом (>0).");
        }

        BigDecimal priblizhennoe = TaylorLn.compLn(x, k);
        double tochnoeDouble = Math.log(x.doubleValue());
        BigDecimal tochnoe = new BigDecimal(tochnoeDouble, new MathContext(k + 5, RoundingMode.HALF_UP));
        BigDecimal raznost = priblizhennoe.subtract(tochnoe).abs();

        int width = 12;
        int d = k + 1;

        Formatter fmt = new Formatter(Locale.US);
        String str = "%0+#" + width + "." + d + "f%n";
        fmt.format("Приближенное значение ln(x): " +str, priblizhennoe);
        fmt.format("Точное значение ln(x): "      +str, tochnoe);
        fmt.format("Разница: "                   +str, raznost);

        int rounded = priblizhennoe.setScale(0, RoundingMode.HALF_UP).intValue();
        fmt.format("Округлённое ln(x):           %+d%n", rounded);

        String sign = (rounded < 0 ? "-" : "+");
        int mag = Math.abs(rounded);

        fmt.format("В восьмеричном виде:         %s%#o%n", sign, mag);
            fmt.format("В шестнадцатеричном виде:    %s%#x%n", sign, mag);

        System.out.println(fmt);

        fmt.close();
    }
}
