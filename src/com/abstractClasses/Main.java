package com.abstractClasses;

public class Main {

    public static void main(String[] args) {
        StudentStatus studentStatus = new StudentStatus();

        studentStatus.getStudentDetails();

        System.out.print("Would you like to run another Query? (Yes/No): ");
        String newQueryResponse = studentStatus.scanner.nextLine();

        while (true) {
            if (newQueryResponse.equals("yes")) {
                studentStatus.cgpaStatus();
                studentStatus.scanner.nextLine();
            } else
                break;

        }
        studentStatus.scanner.close();
    }
}
