import java.util.*;

public class AsciiArt {
    public static void printArray(String[][] array) {
        System.out.println();
        for (String[] row : array) {
            for (String column : row) {
                System.out.print(column);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String[][] cat = {
                // row 1
                { " ", "/", "\\", "_", "/", "\\"},
                // row 2
                { "(", " ", "O", ".", "O", " ", ")" },
                // row 3
                { " ", ">", " ", "^", " ", "<"}
        };

        String[][] rabbit = {
                // row 1
                { " ", " ", "/", "/" },
                // row 2
                { " ", "(", "'", ">" },
                // row 3
                { " ", "/", "r", "r"},
                // row 4
                { "*", "\\", ")", ")", "_" }
        };

        String[][] shark = {
            // row 1
            {" "," "," "," "," "," ","."},
            // row 2
            {"\\","_","_","_","_","_",")","\\","_","_","_","_","_"},
            // row 3
            {"/","-","-","v","_","_","_","_"," ","_","_","'","<"},
            // row 4
            {" "," "," "," "," "," "," "," ",")","/"},
            // row 5
            {" "," "," "," "," "," "," "," ","'"}
        };

        System.out.println("Welcome to ASCII Art");
        System.out.println("Select an image to display:\n[1] cat\n[2] rabbit\n[3] shark");
        int selection = scan.nextInt();

        if (selection == 1)
            printArray(cat);
        else if (selection == 2)
            printArray(rabbit);
        else if (selection == 3)
            printArray(shark);
    }
}
