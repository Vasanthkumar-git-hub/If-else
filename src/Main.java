class Main{
    public static void main(String[] args) {
        // if Statement

        int age = 20;
        if (age <= 50) {
            System.out.println("Age is less than equal to 50");
        }
        if (age <= 20) {
            System.out.println("Age is less than equal to 20");
        }

        // if else Statement

        if (age <= 20) {
            System.out.println("Age is less than equal to 20");
        }
        else {
            System.out.println("Age is above 20");
        }

        // if else if else

        if (age <= 10){
            System.out.println("Age is less than 10");
        }
        else if (age <= 20){
            System.out.println("Age is less than 20");
        }
        else {
            System.out.println("Age is above 20");
        }

        //Nested if

        if (age >= 18) {
            if (age <=18){
                System.out.println("You Apply Voter Id");
            }
            else {
                System.out.println("You have already Voter Id");
            }
        }
        else {
            System.out.println("Not Eligible for voting");
        }

        // else if ladder

        if (age <= 10) {
            System.out.println("Age is less than or equal to 10");
        }
        else if (age <= 15) {
            System.out.println("Age is less than or equal to 15");
        }
        else if (age <= 20){
            System.out.println("Age is less than or equal to 20");
        }
        else {
            System.out.println("Age is above 20");
        }


    }
}