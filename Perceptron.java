public class Perceptron {

    // Instance variable.
    private double[] perceptron;

    // Creates a perceptron with n inputs. It should create an array
    // of n weights and initialize them all to 0.
    public Perceptron(int n) {
        perceptron = new double[n];
    }

    // Returns the number of inputs n.
    public int numberOfInputs() {
        return perceptron.length;
    }

    // Returns the weighted sum of the weight vector and x.
    public double weightedSum(double[] x) {
        double sum = 0.0;
        for (int i = 0; i < x.length; i++) {
            sum += x[i] * perceptron[i];
        }
        return sum;
    }

    // Predicts the label (+1 or -1) of input x. It returns +1
    // if the weighted sum is positive and -1 if it is negative (or zero).
    public int predict(double[] x) {
        if (weightedSum(x) > 0.0) return 1;
        else return -1;
    }

    // Trains this perceptron on the labeled (+1 or -1) input x.
    // The weights vector is updated accordingly.
    public void train(double[] x, int label) {
        int result = predict(x);
        if (result > label) {
            for (int i = 0; i < x.length; i++) {
                perceptron[i] -= x[i];
            }
        }
        else if (result < label) {
            for (int i = 0; i < x.length; i++) {
                perceptron[i] += x[i];
            }
        }
    }

    // Returns a String representation of the weight vector, with the
    // individual weights separated by commas and enclosed in parentheses.
    // Example: (2.0, 1.0, -1.0, 5.0, 3.0)
    public String toString() {
        String result = "(";
        for (int i = 0; i < perceptron.length; i++) {
            if (i == perceptron.length - 1) {
                result = result.concat(perceptron[i] + "");
            }
            else result = result.concat(perceptron[i] + ", ");
        }
        return result.concat(")");
    }

    // Tests this class by directly calling all instance methods.
    public static void main(String[] args) {
        Perceptron test = new Perceptron(3);
        StdOut.println("original perceptron: " + test);
        StdOut.println("number of inputs: " + test.numberOfInputs());
        double[] arr = { 3.0, 4.0, 5.0 };
        StdOut.println("weighted sum: " + test.weightedSum(arr));
        StdOut.println("prediction: " + test.predict(arr));
        StdOut.println("expected: +1");
        test.train(arr, 1);
        StdOut.println("new perceptron: " + test);
    }
}
