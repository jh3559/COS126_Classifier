public class MultiPerceptron {

    // Instance variable.
    private Perceptron[] multiperceptron;

    // Creates a multi-perceptron object with m classes and n inputs.
    // It creates an array of m perceptrons, each with n inputs.
    public MultiPerceptron(int m, int n) {
        multiperceptron = new Perceptron[m];
        for (int i = 0; i < m; i++) {
            multiperceptron[i] = new Perceptron(n);
        }
    }

    // Returns the number of classes m.
    public int numberOfClasses() {
        return multiperceptron.length;
    }

    // Returns the number of inputs n (length of the feature vector).
    public int numberOfInputs() {
        return multiperceptron[0].numberOfInputs();
    }

    // Returns the predicted label (between 0 and m-1) for the given input.
    public int predictMulti(double[] x) {
        double result = Double.NEGATIVE_INFINITY;
        int index = 0;
        for (int i = 0; i < multiperceptron.length; i++) {
            double comparison = multiperceptron[i].weightedSum(x);
            if (comparison > result) {
                result = comparison;
                index = i;
            }
        }
        return index;
    }

    // Trains this multi-perceptron on the labeled (between 0 and m-1) input.
    public void trainMulti(double[] x, int label) {
        multiperceptron[label].train(x, 1);
        for (int i = 0; i < multiperceptron.length; i++) {
            if (i != label) multiperceptron[i].train(x, -1);
        }
    }

    // Returns a String representation of this MultiPerceptron, with
    // the string representations of the perceptrons separated by commas
    // and enclosed in parentheses.
    // Example with m = 2 and n = 3: ((2.0, 0.0, -2.0), (3.0, 4.0, 5.0))
    public String toString() {
        String result = "(";
        for (int i = 0; i < multiperceptron.length; i++) {
            if (i == multiperceptron.length - 1) {
                result = result.concat(multiperceptron[i].toString()
                                               + "");
            }
            else result = result.concat(multiperceptron[i].toString()
                                                + ", ");
        }
        return result.concat(")");
    }

    // Tests this class by directly calling all instance methods.
    public static void main(String[] args) {
        int m = 2;
        int n = 3;

        double[] training1 = { 3.0, 4.0, 5.0 };  // class 1
        double[] training2 = { 2.0, 0.0, -2.0 };  // class 0
        double[] training3 = { -2.0, 0.0, 2.0 };  // class 1
        double[] training4 = { 5.0, 4.0, 3.0 };  // class 0

        MultiPerceptron perceptron = new MultiPerceptron(m, n);
        StdOut.println(perceptron.numberOfClasses());
        StdOut.println(perceptron.numberOfInputs());
        StdOut.println(perceptron);
        perceptron.trainMulti(training1, 1);
        StdOut.println(perceptron);
        perceptron.trainMulti(training2, 0);
        StdOut.println(perceptron);
        perceptron.trainMulti(training3, 1);
        StdOut.println(perceptron);
        perceptron.trainMulti(training4, 0);
        StdOut.println(perceptron);
        StdOut.println(perceptron.predictMulti(training3));
    }
}
