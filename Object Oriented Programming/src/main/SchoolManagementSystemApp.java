
package main;


import java.time.LocalDate;
//import school.Student;
import school.GraduateStudent;
import school.UnderGraduateStudent;
import java.util.Scanner;

public class SchoolManagementSystemApp {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter 1: For Graduate Student");
        System.out.println("Enter 2: For Under Graduate Student");
        System.out.println("Enter 3: To pay school fees");

        
        System.out.print("Enter your choice: ");
        int choice = scan.nextInt();
        
        switch(choice){
            case 1:{
                System.out.print("Enter your student ID: ");
                int studentID = scan.nextInt();
                
                System.out.print("Enter First Name: ");
                String firstName = scan.nextLine();
                
                System.out.print("Enter Last Name: ");
                String lastName = scan.nextLine();
                
                System.out.print("Enter Gender: ");
                char gender = scan.next().charAt(0);
                
                System.out.print("Enter Date of Birth(YYYY-MM-dd): ");
                String dateOfBirth = scan.nextLine();
                
                System.out.print("Enter Phone Number: ");
                String phoneNumber = scan.nextLine();
                
                System.out.print("Enter Final Year Project: ");
                String finalYearProject = scan.nextLine();
                
                GraduateStudent gstudent = new GraduateStudent(studentID, 
                        firstName, lastName, gender, 
                        LocalDate.parse(dateOfBirth) ,
                        phoneNumber, finalYearProject);
                gstudent.displayStudentInfo();
             break;
            }
            case 2:{
                System.out.print("Enter your student ID: ");
                int studentID = scan.nextInt();
                
                System.out.print("Enter First Name: ");
                String firstName = scan.nextLine();
                
                System.out.print("Enter Last Name: ");
                String lastName = scan.nextLine();
                
                System.out.print("Enter Gender: ");
                char gender = scan.next().charAt(0);
                
                System.out.print("Enter Date of Birth(YYYY-MM-dd): ");
                String dateOfBirth = scan.nextLine();
                
                System.out.print("Enter Phone Number: ");
                String phoneNumber = scan.nextLine();
                
                System.out.print("Enter Level: ");
                int level = scan.nextInt();
                
                UnderGraduateStudent ugstudent = 
                        new UnderGraduateStudent(studentID, firstName, 
                                lastName, gender, 
                                LocalDate.parse(dateOfBirth) ,
                                phoneNumber, level);
                ugstudent.displayStudentInfo();
            break;
            }
            case 3:{
                System.out.println("Choose the following options:");
                System.out.println("Enter 1: Amount Only");
                System.out.println("Enter Amount and full name only");
                System.out.println("Enter amount, full name and payment method");
                
                System.out.print("Enter your option: ");
                int myOption = scan.nextInt();
                
                switch(myOption){
                    case 1:{
                        System.out.print("Enter Student ID: ");
                        int studentID = scan.nextInt();
                        
                        System.out.print("Enter First Name: ");
                        String firstName = scan.nextLine();
                        
                        System.out.print("Enter Last Name: ");
                        String lastName = scan.nextLine();
                        
                        System.out.print("Enter Gender: ");
                        char gender = scan.next().charAt(0);
                        
                        System.out.print("Enter Date of Birth: ");
                        String birthDate = scan.nextLine();
                        
                        System.out.print("Enter PhoneNumber: ");
                        String phoneNumber = scan.nextLine();
                        
                        
                        
                        
                        Student s1 = new Student(studentID, firstName, lastName, gender, dateOfBirth);
                        System.out.print("Enter the amount being paid: ");
                    }
                    case 2:{
                        System.out.println("Enter the amount paid: ");
                        System.out.println("");
                    }
                    case 3:{
                    }
                    default:
                        System.out.println("Invalid input");
                }
                break;
            }
            default:
                System.out.println("Invalid input");
        }
        
    }
}
