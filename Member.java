
public class Member {
    

    private int id;
    private String name;
    private int borrowedCount;      
    private int numBorrows;          
    private int numReturns;          
    private double sessionFees;     

   
    public static double TotalRevenue = 0.0;
    public static int TotalViewBorrowed = 0;
    public static int TotalBorrows = 0;
    public static int TotalReturns = 0;


    public Member(int id, String name, int borrowedCount) {
        this.id = id;
        this.name = name;
        this.borrowedCount = borrowedCount;
        
    }

    
    // Checks if member has less than 5 books
    private boolean canBorrow() {
        return this.borrowedCount < 5;
    }

    // Checks if member has at least 1 book to return
    private boolean canReturn() {
        return this.borrowedCount > 0;
    }


    // 1. View Borrowed Count
    public void viewBorrowedCount() {
        TotalViewBorrowed++;
        
        System.out.println("You have currently borrowed " + this.borrowedCount + " books.");
        System.out.println();
    }

    // 2. Borrow One Book
    public boolean borrowOne() {
        if (canBorrow()) {
            // Update Logic
            this.borrowedCount++;
            this.numBorrows++;
            this.sessionFees += 0.50;
            
            // Update Globals
            TotalBorrows++;
            TotalRevenue += 0.50;
            
            System.out.println("You Borrowed a Book. You can Borrow " + (5 - this.borrowedCount) + " more.");
            System.out.println();
            return true;
        } else {
            System.out.println("You Have Reached The Maximum Number of Books Borrowed (5). You can't Borrow any More.");
            System.out.println();
            return false;
        }
    }

    // 3. Return One Book
    public boolean returnOne() {
        if (canReturn()) {
            // Update Logic
            this.borrowedCount--;
            this.numReturns++;
            
            // Update Globals
            TotalReturns++;
            
            System.out.println("You Returned a Book. You currently have " + this.borrowedCount + " books.");
            System.out.println();
            return true;
        } else {
            System.out.println("You have to borrow a book first to return it.");
            System.out.println();
            return false;
        }
    }

    // 4. Display Statistics (Session Summary)
    public void displayStatistics() {
        System.out.println("--- Session Statistics for " + this.name + " ---");
        System.out.println("Borrow operations used: " + this.numBorrows);
        System.out.println("Return operations used: " + this.numReturns);
        System.out.printf("Total Session Fees: %.2f\n", this.sessionFees);
        System.out.println();
    }

    // 5. Reset (Resets session statistics to zero, keeps borrowedCount)
    public void reset() {
        this.numBorrows = 0;
        this.numReturns = 0;
        this.sessionFees = 0.0;
    }

   
    public String getName() {
        return name;
    }
    
    public int getId() {
        return id;
    }

}