import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class CalculateFunctionOfPolynomialCoefficients {
    public void calculateFunction() {
        double[] times = {0d, 0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9};
        double[] coefficientsOfPolynomial = {0.34, -0.7, 0.8, -0.32, 0.256, -0.5, 0.3};
        PolynomialFunction polynomialFunction = new PolynomialFunction(coefficientsOfPolynomial);
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.GERMANY);
        for (double time : times) {
            System.out.println(numberFormat.format(polynomialFunction.value(time)));
        }
    }
}
