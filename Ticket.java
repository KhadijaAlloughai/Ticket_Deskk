import java.util.Scanner;

public class Ticket {





        public static void main(String[] args) throws InterruptedException{

            Scanner inpt = new Scanner(System.in);



            int maxFeedbackNumber = 5;

            // Creat an Array
            String [] ticket= new String[maxFeedbackNumber];

            // input
            for(int currentFeedbackNumber = 0; currentFeedbackNumber < maxFeedbackNumber; currentFeedbackNumber++){

                System.out.printf("%d Please Enter your feedback:  ", currentFeedbackNumber);
                ticket[currentFeedbackNumber] = inpt.nextLine();

            }

            // Update
            ticket [1] = "This is the 2st Ticket after *Modified*";
            System.out.println(ticket[1]);

            ticket [4] = "This is the 4th Ticket after *Modified*";
            System.out.println(ticket[4]);

            // Delete
            ticket [3] = " "; // is empty
            System.out.println(ticket[3]);
            System.out.println("Index 3 is Deleted ");

            System.out.println("After  All Changes: ");
            for (int i = 0; i < maxFeedbackNumber; i++) {

                System.out.printf("%d =  %s%n", i, ticket[i]);
            }



        }


    }



