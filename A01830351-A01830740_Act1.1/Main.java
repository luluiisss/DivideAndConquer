import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        // Read numbers from input
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        double[] arr = new double[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Double.parseDouble(br.readLine().trim());
        }

        // Sort using MergeSort (descending order)
        MergeSort.mergeSort(arr, 0, arr.length - 1);

        // Print result
        for (double val : arr) {
            System.out.println(val);
        }
    }
}
