package application;
import java.io.*;
import java.util.*;

public final class TwoDimRaggedArrayUtility {

    private TwoDimRaggedArrayUtility() {}

    //get the average of all elements in the 2D array
    public static double getAverage(double[][] data) {
        double total = 0;
        int count = 0;
        for (double[] row : data) {
            for (double val : row) {
                total += val;
                count++;
            }
        }
        return count == 0 ? 0 : total / count;
    }

    //get total in a column
    public static double getColumnTotal(double[][] data, int col) {
        double total = 0;
        for (double[] row : data) {
            if (col < row.length) {
                total += row[col];
            }
        }
        return total;
    }

    //get highest value in the whole array
    public static double getHighestInArray(double[][] data) {
        double max = Double.NEGATIVE_INFINITY;
        for (double[] row : data) {
            for (double val : row) {
                if (val > max) max = val;
            }
        }
        return max;
    }

    //get highest value in a col
    public static double getHighestInColumn(double[][] data, int col) {
        double max = Double.NEGATIVE_INFINITY;
        for (double[] row : data) {
            if (col < row.length && row[col] > max) {
                max = row[col];
            }
        }
        return max;
    }

    //get the index of the highest valuein a col
    public static int getHighestInColumnIndex(double[][] data, int col) {
        double max = Double.NEGATIVE_INFINITY;
        int index = -1;
        for (int i = 0; i < data.length; i++) {
            if (col < data[i].length && data[i][col] > max) {
                max = data[i][col];
                index = i;
            }
        }
        return index;
    }

    //get highest value in a row
    public static double getHighestInRow(double[][] data, int row) {
        double max = Double.NEGATIVE_INFINITY;
        for (double val : data[row]) {
            if (val > max) max = val;
        }
        return max;
    }

    //get the index of the highest value in a row
    public static int getHighestInRowIndex(double[][] data, int row) {
        double max = Double.NEGATIVE_INFINITY;
        int index = -1;
        for (int i = 0; i < data[row].length; i++) {
            if (data[row][i] > max) {
                max = data[row][i];
                index = i;
            }
        }
        return index;
    }

    //get the lowest value in the whole array
    public static double getLowestInArray(double[][] data) {
        double min = Double.POSITIVE_INFINITY;
        for (double[] row : data) {
            for (double val : row) {
                if (val < min) min = val;
            }
        }
        return min;
    }

    //get the lowest value in a col
    public static double getLowestInColumn(double[][] data, int col) {
        double min = Double.POSITIVE_INFINITY;
        for (double[] row : data) {
            if (col < row.length && row[col] < min) {
                min = row[col];
            }
        }
        return min;
    }

    //get the index of the lowest value in a col
    public static int getLowestInColumnIndex(double[][] data, int col) {
        double min = Double.POSITIVE_INFINITY;
        int index = -1;
        for (int i = 0; i < data.length; i++) {
            if (col < data[i].length && data[i][col] < min) {
                min = data[i][col];
                index = i;
            }
        }
        return index;
    }
    
	//get the lowest value in a row
    public static double getLowestInRow(double[][] data, int row) {
        double min = Double.POSITIVE_INFINITY;
        for (double val : data[row]) {
            if (val < min) min = val;
        }
        return min;
    }

    //get the index of the lowest value in a row
    public static int getLowestInRowIndex(double[][] data, int row) {
        double min = Double.POSITIVE_INFINITY;
        int index = -1;
        for (int i = 0; i < data[row].length; i++) {
            if (data[row][i] < min) {
                min = data[row][i];
                index = i;
            }
        }
        return index;
    }

    //get total in a row
    public static double getRowTotal(double[][] data, int row) {
        double total = 0;
        for (double val : data[row]) {
            total += val;
        }
        return total;
    }

    //get total of all elements in the 2D array
    public static double getTotal(double[][] data) {
        double total = 0;
        for (double[] row : data) {
            for (double val : row) {
                total += val;
            }
        }
        return total;
    }

    //read thru the file and store values in the array
    public static double[][] readFile(File file) {
        String[][] temp = new String[10][10];
        int rowCount = 0;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine() && rowCount < 10) {
                String[] tokens = scanner.nextLine().trim().split("\\s+");
                for (int i = 0; i < Math.min(tokens.length, 10); i++) {
                    temp[rowCount][i] = tokens[i];
                }
                rowCount++;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return null;
        }

        if (rowCount == 0) return null;

        double[][] result = new double[rowCount][];
        for (int i = 0; i < rowCount; i++) {
            int colCount = 0;
            for (int j = 0; j < 10; j++) {
                if (temp[i][j] != null) colCount++;
            }
            result[i] = new double[colCount];
            for (int j = 0; j < colCount; j++) {
                result[i][j] = Double.parseDouble(temp[i][j]);
            }
        }

        return result;
    }

    //write the array to the file
    public static void writeToFile(double[][] data, File outputFile) {
        try (PrintWriter writer = new PrintWriter(outputFile)) {
            for (double[] row : data) {
                for (int i = 0; i < row.length; i++) {
                    writer.print(row[i]);
                    if (i < row.length - 1) writer.print(" ");
                }
                writer.println();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}