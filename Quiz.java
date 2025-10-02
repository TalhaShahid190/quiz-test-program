import java.util.*;

public class Quiz {
    public static void main(String[] args) {
        System.out.println(
                "In which 5 MCQS with 4 option. you will enter 1 when the first option is correct. \n if the secend option correct than enter 2 okay.  ");
        System.out.println("Are you ready for sole the Quiz......");
        System.out.print("Enter yes or not: ");
        Scanner input = new Scanner(System.in);
        int total = 5;
        int option;
        int obtain = 0;
        String agree = input.next();
        if (agree.equalsIgnoreCase("yes")) {
            System.out.println("Qno 1:   Which of the following is used to take input from the user in Java?\n" + //
                    "1) System.out.println()\n" + //
                    "2) Scanner class\n" + //
                    "3) print()\n" + //
                    "4) cin");
            System.out.print("Enter your Answer: ");
            option = input.nextInt();
            if (option == 2) {
                obtain = obtain;
            }
            System.out.println("Qno 2:  Which keyword is used to define a class in Java?\n" + //
                    "1) define\n" + //
                    "2) struct\n" + //
                    "3) class\n" + //
                    "4) object");
            System.out.print("Enter your Answer: ");
            option = input.nextInt();
            if (option == 3) {
                obtain = obtain + 1;
            }
            System.out.println("Qno 3: Which operator is used to find the remainder in Java?\n" + //
                    "1) *\n" + //
                    "2) /\n" + //
                    "3) %\n" + //
                    "4) &");
            System.out.print("Enter your Answer: ");
            option = input.nextInt();
            if (option == 3) {
                obtain = obtain + 1;
            }
            System.out.println("Qno 4:  What is the default value of an int variable in Java?\n" + //
                    "1) 1\n" + //
                    "2) 0\n" + //
                    "3) null\n" + //
                    "4) undefined");
            System.out.print("Enter your Answer: ");
            option = input.nextInt();
            if (option == 2) {
                obtain = obtain + 1;
            }
            System.out.println("Qno 5:  Which method is the entry point of a Java program?\n" + //
                    "1) start()\n" + //
                    "2) run()\n" + //
                    "3) init()\n" + //
                    "4) main()");
            System.out.print("Enter your Answer: ");
            option = input.nextInt();
            if (option == 4) {
                obtain = obtain + 1;
            }
            int wrong = total-obtain;
            System.out.println("Quiz Finished");
            System.out.println("Your scored " + obtain + " out of " + total);
            System.out.println("your "+wrong+" wrong Answer.");
            System.out.println("Ans 1 : Scanner class");
            System.out.println("Ans 2 : class");
            System.out.println("Ans 3 : %");
            System.out.println("Ans 4 : 0");
            System.out.println("Ans 5 : main()");
            System.out.println("Thanks for playing the quiz");

        }

    }
}
