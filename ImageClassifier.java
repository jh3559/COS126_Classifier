import java.awt.Color;

public class ImageClassifier {

    // Creates a feature vector (1D array) from the given picture.
    public static double[] extractFeatures(Picture picture) {

        int width = picture.width();
        int height = picture.height();
        double[] features = new double[width * height];

        for (int row = 0; row < height; ++row) {
            for (int col = 0; col < width; ++col) {
                Color color = picture.get(col, row);
                features[row * width + col] = color.getRed();
            }
        }
        return features;
    }

    // See below.
    public static void main(String[] args) {
        In training = new In(args[0]);
        int m = training.readInt();
        int w = training.readInt();
        int h = training.readInt();
        MultiPerceptron multiPerceptron = new MultiPerceptron(m, w * h);
        while (!training.isEmpty()) {
            Picture picture = new Picture(training.readString());
            multiPerceptron.trainMulti(extractFeatures(picture), training.readInt());
        }
        In testing = new In(args[1]);
        testing.readInt();
        testing.readInt();
        testing.readInt();
        int wrong = 0;
        int total = 0;
        while (!testing.isEmpty()) {
            total += 1;
            String name = testing.readString();
            Picture picture = new Picture(name);
            int result = testing.readInt();
            int prediction = multiPerceptron.predictMulti(extractFeatures(picture));
            if (prediction != result) {
                StdOut.println(name + ", label = " + result + ", predict = " +
                                       prediction);
                wrong += 1;
            }
        }
        StdOut.println("test error rate = " + wrong / (total * 1.0));
    }
}
