
public class loop_control {

    public static void main(String[] args) {

        // =================================
        // 1. if-else
        // =================================

        int age = 21;

        if (age >= 18) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }


        // =================================
        // 2. if-else if-else
        // =================================

        int marks = 85;

        if (marks >= 90) {
            System.out.println("Grade A");
        }
        else if (marks >= 75) {
            System.out.println("Grade B");
        }
        else if (marks >= 60) {
            System.out.println("Grade C");
        }
        else {
            System.out.println("Grade D");
        }


        // =================================
        // 3. nested
        // =================================

        int age2 = 21;
        boolean hasLicense = true;

        if (age2 >= 18) {

            if (hasLicense) {
                System.out.println("Can drive");
            } else {
                System.out.println("Need a driving license");
            }

        } else {
            System.out.println("Too young to drive");
        }


        // =================================
        // 4. SWITCH CASE
        // =================================

        int day = 3;

        switch (day) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            default:
                System.out.println("Invalid day");
        }


        // =================================
        // 5. for
        // =================================

        System.out.println("For Loop:");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }


        // =================================
        // 6. while loop
        // =================================

        System.out.println("While Loop:");

        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }


        // =================================
        // 7. do while loop
        // =================================

        System.out.println("Do While Loop:");

        int j = 1;

        do {
            System.out.println(j);
            j++;

        } while (j <= 5);


        // ========
        // 8. BREAK STATEMENT
        // =================

        System.out.println("Break Example:");

        for (int k = 1; k <= 10; k++) {

            if (k == 5) {
                break;
            }

            System.out.println(k);
        }


        // =================================
        // 9. continue
        // =================================

        System.out.println("Continue Example:");

        for (int k = 1; k <= 5; k++) {

            if (k == 3) {
                continue;
            }

            System.out.println(k);
        }


        // =================================
        // 10. NESTED LOOPS
        // =================================

        System.out.println("Nested Loop:");

        for (int a = 1; a <= 3; a++) {

            for (int b = 1; b <= 2; b++) {

                System.out.println("a = " + a + ", b = " + b);
            }
        }


        // =================================
        // 11. new for loop
        // =================================

        System.out.println("Enhanced For Loop:");

        int[] numbers = {10, 20, 30, 40, 50};

        for (int num : numbers) {
            System.out.println(num);
        }



    }
}
