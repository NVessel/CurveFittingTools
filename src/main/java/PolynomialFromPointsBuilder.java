import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.fitting.PolynomialCurveFitter;
import org.apache.commons.math3.fitting.WeightedObservedPoints;

public class PolynomialFromPointsBuilder {

    public void buildPolynomial() {
        Double[] times = {0d, 0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9};
        // Collect data.
        WeightedObservedPoints obs;

// Instantiate a third-degree polynomial fitter.
        final PolynomialCurveFitter fitter = PolynomialCurveFitter.create(3);

        String data = "0,31\t0,34\t0,38\t0,435\t0,515\t0,605\t0,7234\t0,8123\t0,857\t0,9";
        data = data.replace(",", ".");
        String[] sliced = data.split("\t");

        obs = new WeightedObservedPoints();
        for (int i = 0; i < sliced.length; i++) {
            obs.add(times[i], Double.parseDouble(sliced[i]));
        }

        double[] coeffs3 = fitter.fit(obs.toList());
        PolynomialFunction polynomialFunction = new PolynomialFunction(coeffs3);
        System.out.println(polynomialFunction);
    }
}
