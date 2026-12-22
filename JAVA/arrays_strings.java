
import java.util.Arrays;

public class arrays_strings {

    public static void main(String[] args) {

        
        int[] arr = {10, 20, 30, 40, 50};

       
        System.out.println("First element: " + arr[0]);
        System.out.println("Last element: " + arr[arr.length - 1]);

       
        System.out.println("\nUsing for loop:");

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        
        System.out.println("\nUsing enhanced for loop:");

        for (int num : arr) {
            System.out.println(num);
        }

        // Updating an element
        arr[0] = 100;

        
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        double average = (double) sum / arr.length;

        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);

        
        
        

        //  Sorting
        Arrays.sort(arr);

        System.out.println("\nSorted array:");
        System.out.println(Arrays.toString(arr));

        

       

       
        //  Two-dimensional array
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("\n2D Array:");

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }


        //strings: 
         // 1. String declaration
        String s = "Hello Java";

        // 2. String length
        System.out.println("Length: " + s.length());

        // 3. Accessing characters
        System.out.println("Character at index 0: " +
                s.charAt(0));

        // 4. Substring
        System.out.println("Substring: " +
                s.substring(0, 5));

        // 5. Uppercase and lowercase
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());

        // 6. Finding a character or substring
        System.out.println(s.indexOf('J'));
        System.out.println(s.indexOf("Java"));

        // 7. Checking content
        System.out.println(s.contains("Java"));
        System.out.println(s.startsWith("Hello"));
        System.out.println(s.endsWith("Java"));

        // 8. Comparing strings
        String a = "Java";
        String b = "Java";

        System.out.println(a.equals(b));
        System.out.println(a.equalsIgnoreCase("JAVA"));

        // 9. Removing spaces
        String str = "  Hello World  ";

        System.out.println(str.trim());

        // 10. Replacing characters
        System.out.println(s.replace("Java", "World"));

        // 11. Splitting strings
        String sentence = "Java,Python,C++";

        String[] languages = sentence.split(",");

        for (String language : languages) {
            System.out.println(language);
        }

        // 12. Concatenation
        String first = "Hello";
        String second = "World";

        System.out.println(first + " " + second);

        // 13. Converting other data types to String
        int num = 100;

        String number = String.valueOf(num);

        System.out.println(number);

        // 14. Converting String to integer
        String value = "123";

        int converted = Integer.parseInt(value);

        System.out.println(converted + 10);

        // 15. Empty and blank checks
        String empty = "";
        String spaces = "   ";

        System.out.println(empty.isEmpty());
        System.out.println(spaces.isBlank());

        // 16. StringBuilder
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" Java");
        sb.insert(5, " World");
        sb.reverse();

        System.out.println(sb);

    }
}




