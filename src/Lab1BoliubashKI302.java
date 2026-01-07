import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

/**
 * The Lab1BoliubashKI302 class implements a program that creates a square
 * character matrix and outputs it to the console and a file.
 */
public class Lab1BoliubashKI302 {

    static void fillArray(char arr[][], int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                arr[i][j] = ' ';
            }
        }
    }

    static void MakeArr(char arr[][], int size) {
        for (int i = 0; i < size; i++) {
            arr[i] = new char[size];
        }
    }

    static void drawTriangle(char arr[][], int size, char filler) {
        int topRow = size / 2;   
        int center = size / 2;   
        for (int i = topRow; i < size; i++) {
            int dist = i - topRow;
            int left = center - dist;
            int right = center + dist;
            for (int j = left; j <= right && j < size; j++) {
                if (j >= 0 && j < size) arr[i][j] = filler;
            }
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        int nRows = 0;           
        char arr[][];            
        String filler;           
        Scanner in = new Scanner(System.in);
        
        // This creates the file in your project folder
        File dataFile = new File("MyFile.txt");
        PrintWriter fout = new PrintWriter(dataFile);

        System.out.println("Enter size of square matrix: ");
        nRows = in.nextInt();
        arr = new char[nRows][];

        MakeArr(arr, nRows);
        fillArray(arr, nRows);

        System.out.println("Enter symbol-filler: ");
        in.nextLine(); // clear buffer
        filler = in.nextLine();

        if (filler.length() == 1) {
            char symbol = filler.charAt(0);
            drawTriangle(arr, nRows, symbol);

            System.out.println("Your matrix with size " + nRows + " and made of character '" + symbol + "'");

            for (int i = 0; i < nRows; i++) {
                for (int j = 0; j < nRows; j++) {
                    System.out.print(arr[i][j]);
                    fout.print(arr[i][j]);
                }
                System.out.println();
                fout.print("\n");
            }
        }
        else if (filler.length() == 0) {
            System.out.println("You didn't enter a filler character");
        }
        else {
            System.out.println("Too many characters entered for filler");
        }

        fout.close();
        in.close();
    }
}