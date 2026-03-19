
import java.util.Scanner;

public class LibrarySimulator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Instantiate Members
        Member member1 = new Member(101, "Nawaf", 0);
        Member member2 = new Member(102, "Ali", 0);
        Member member3 = new Member(103, "Karen", 0);

        boolean mainLoop = true;

        System.out.println("Welcome to the Library Simulation");

        while (mainLoop) {
            System.out.println("Select a user number:");
            System.out.println("1 for " + member1.getName() +" "+  member1.getId()  );
            System.out.println("2 for " + member2.getName() +" "+  member2.getId() );
            System.out.println("3 for " + member3.getName() +" "+  member3.getId() );
            System.out.println("4 for Login as Administrator");
            System.out.println("5 for Exit the program");

            int selection = input.nextInt();

            Member currentMember = null;

            switch (selection) {
                case 1:
                    currentMember = member1;
                    break;
                case 2:
                    currentMember = member2;
                    break;
                case 3:
                    currentMember = member3;
                    break;
                case 4:
                    // Administrator Logic
                    boolean adminLoop = true;
                    System.out.println("Welcome Administrator");
                    while (adminLoop) {
                        System.out.println("1 for View Total Revenue");
                        System.out.println("2 for Most Frequent Operation");
                        System.out.println("3 for Exit to Main Menu");
                        
                        int adminInput = input.nextInt();
                        
                        switch (adminInput) {
                            case 1:
                                System.out.printf("The Total Revenue is %.2f\n\n", Member.TotalRevenue);
                                break;
                            case 2:
                                
                                if (Member.TotalBorrows > Member.TotalReturns) {
                                    System.out.println("The Most Frequent Operation is Borrowing.\n");
                                } else if (Member.TotalBorrows < Member.TotalReturns) {
                                    System.out.println("The Most Frequent Operation is Returning.\n");
                                } else {
                                    System.out.println("Borrowing and Returning are equal.\n");
                                }
                                break;
                            case 3:
                                adminLoop = false;
                                break;
                            default:
                                System.out.println("Invalid Option.");
                        }
                    }
                    break; // Break from case 4
                    
                case 5:
                    mainLoop = false;
                    System.out.println("Exiting Program. Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid User Selection.");
            }

         
            if (currentMember != null) {
                System.out.println("Welcome " + currentMember.getName());
                
               
                currentMember.reset();
                
                boolean sessionLoop = true;
                
                while (sessionLoop) {
                    System.out.println("1 for View Borrowed Books number");
                    System.out.println("2 for Borrow a book (0.50 fee)");
                    System.out.println("3 for Return Books");
                    System.out.println("4 for View Session Summary");
                    System.out.println("5 for Exit to Main Menu");
                    
                    int userChoice = input.nextInt();
                    
                    switch (userChoice) {
                        case 1:
                            currentMember.viewBorrowedCount();
                            break;
                        case 2:
                            currentMember.borrowOne();
                            break;
                        case 3:
                            currentMember.returnOne();
                            break;
                        case 4:
                            currentMember.displayStatistics();
                            break;
                        case 5:
                            sessionLoop = false;
                            break;
                        default:
                            System.out.println("Invalid option.");
                    }
                }
            }
        }
        input.close();
    }
}

