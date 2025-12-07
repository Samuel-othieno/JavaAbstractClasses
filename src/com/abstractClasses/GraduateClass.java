package com.abstractClasses;

import java.util.Scanner;

abstract class StudentDetails {
    //Student Grading Scale------------------------------------------
    final float firstClass = 4.40f;
    final float secondClassUpperDivision = 3.60f;
    final float secondClassLowerDivision = 2.80f;
    final float pass = 2.00f;

    // tuition ---
    String tuitionStatement1 = "Please clear your tuition balance of ";
    String tuitionStatement2 = " to 0 inorder to graduate";

    Scanner scanner = new Scanner(System.in);

    String firstName;
    String lastName;
    String program;
    int tuitionBalance;
    float cgpa;

    abstract void cgpaStatus();

    abstract void tuitionBalanceStatus();
}

class StudentStatus extends StudentDetails {

    public void getStudentDetails() {

        while (true) {
            try {
                System.out.print("Enter first name: ");
                firstName = scanner.nextLine().toLowerCase();

                if (firstName.isBlank() || firstName.isEmpty() || firstName.matches("\\d+")) {
                    System.out.print("Enter a valid name please!");
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("Something went wrong");
            }
            break;
        }

        while (true) {
            try {
                System.out.println("Enter last name: ");
                lastName = scanner.nextLine().toLowerCase();

                if (lastName.isBlank() || lastName.isEmpty() || lastName.matches("\\d+")) {
                    System.out.print("Enter a valid name please!");
                }
                break;
            } catch (Exception e) {
                throw new IllegalArgumentException("Something went wrong");
            }

        }

        while (true) {
            try {
                System.out.print("Enter program name: ");
                program = scanner.nextLine().toUpperCase();

                if (program.isBlank() || program.isEmpty() || program.matches("\\d+")) {
                    System.out.println("Enter a valid program please!");
                }
                break;

            } catch (Exception e) {
                throw new IllegalArgumentException("Something went wrong");
            }
        }
    }

    @Override
    void cgpaStatus() {
        System.out.print("Enter your CGPA: ");
        cgpa = scanner.nextFloat();
        scanner.nextLine();

        while (true) {
            try {
                if (cgpa < pass) {
                    System.out.println("FAIL");
                } else if (cgpa < secondClassLowerDivision) {
                    System.out.println("You have graduated with a pass degree in " + program);
                } else if (cgpa < secondClassUpperDivision) {
                    System.out.println("You have graduated with a second class Honors - Lower Division in" + program);
                } else if (cgpa < firstClass) {
                    System.out.println("Congratulations, you have graduated with a Second class Honors - Upper division in" + program);
                } else {
                    System.out.println("Congratulations, you have graduated with a First class Honors in" + program);
                }
            } catch (Exception e) {
                throw new IllegalArgumentException(e);
            }
        }
    }

    @Override
    void tuitionBalanceStatus() {
        System.out.print("Enter Tuition Balance: ");
        tuitionBalance = scanner.nextInt();
        scanner.nextLine();
        while (true) {
            try {
                if (tuitionBalance > 0) {
                    System.out.println(tuitionStatement1 + tuitionBalance + tuitionStatement2);
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("Please enter valid value");
            }
        }
    }
}