import edu.princeton.cs.algs4.*;
public class Stats {
    public static void main(String[] args) {
        int count = 0;
        double sum = 0.0;
        double sum_sqs = 0.0;
        double min = 0.0;
        double max = 0.0;
        while (!StdIn.isEmpty()) {
            double x = StdIn.readDouble();
            if(count==0) {
                min = x;
                max = x;
            }
            if(x<min) {
                min = x;
            }
            if(x>max) {
                max = x;
            }
            sum += x;
            sum_sqs += x*x;
            count++;
        }
        double average = sum/count;
        double variance = (sum_sqs-sum*sum/count)/count;
        double std_dev = Math.sqrt(variance);
        StdOut.printf("%10s %10s %10s %10s %10s\n",
                      "N", "min", "max", "mean", "std. dev");
        StdOut.println("------------------------------------------------------");
        StdOut.printf("%10d %10.3f %10.3f %10.3f %10.3f\n",
                      count, min, max, average, std_dev);
    }}
