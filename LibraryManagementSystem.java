import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LibraryManagementSystem {

    
    private static final int FINE_RATE = 50; // Fine rate per day overdue
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin123";

    
    private static final int MAX_BOOKS = 100;
    private static String[][] books = new String[MAX_BOOKS][5]; 
    private static int bookCount = 0;

    private static final int MAX_MEMBERS = 100;
    private static String[][] members = new String[MAX_MEMBERS][4]; 
    private static int memberCount = 0;


    //private static final int MAX_ISSUED_BOOKS = 100;
    //private static String[][] issuedBooks = new String[MAX_ISSUED_BOOKS][3]; 
   // private static int issuedBookCount = 0;



    private double calculateOverdueFine1(String dueDate) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    LocalDate due = LocalDate.parse(dueDate, formatter);
    LocalDate today = LocalDate.now();

    if (today.isAfter(due)) {
        long daysOverdue = ChronoUnit.DAYS.between(due, today);
        double fine = daysOverdue * 50; // 50 LKR per day
        return fine;
    }
    return 0;
}
private final static void clearConsole() {
    final String os = System.getProperty("os.name");
    try {
    if (os.contains("Linux")) {
    System.out.print("\033\143");
    } else if (os.contains("Windows")) {
    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
    }
    System.out.print("\033[H\033[2J");
    System.out.flush();
    } catch (final Exception e) {
    // Handle the exception
    System.err.println(e.getMessage());
    }
    }
    
    public static void main(String[] args) {
        LibraryManagementSystem system = new LibraryManagementSystem();

        // Attempt login
        if (system.login()) {
            system.showMainMenu();
        } else {
            System.out.println("Too many failed attempts. Exiting system.");
        }
    }

    public boolean login() {
        Scanner scanner = new Scanner(System.in);
    
      
        while (true) {
            clearConsole();
            System.out.println("\n--- Login Page ---");
            System.out.print("\033[31mEnter Username:\033[0m");
            String username = scanner.nextLine();
    
            System.out.print("\033[36mEnter Password:\033[0m");
            String password = scanner.nextLine();
    
           
            if (USERNAME.equals(username) && PASSWORD.equals(password)) {
                System.out.println("\nLogin successful!\n");
                return true;
            } else {
                System.out.println("Invalid credentials. Please try again.\n");
            }
        }
    }
    // Main menu method
    public void showMainMenu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            clearConsole();
            // Display main menu
            System.out.println("\033[1;34m--- Main Menu ---\033[0m");
            System.out.println("\033[32m1. Manage Books\033[0m");
            System.out.println("\033[32m2. Manage Members\033[0m");
            System.out.println("\033[32m3. Issue Books\033[0m");
            System.out.println("\033[32m4. Return Books\033[0m");
            System.out.println("\033[32m5. View Reports\033[0m");
            System.out.println("\033[32m6. Exit System\033[0m");
            System.out.print("\033[31mEnter your choice:\033[0m");

            String input = scanner.nextLine();
            if (isValidInteger(input)) {
                int choice = Integer.parseInt(input);

                
                switch (choice) {
                    case 1:
                        manageBooks();
                        break;
                    case 2:
                        manageMembers1();
                        break;
                    case 3:
                        issueBook();
                        break;
                    case 4:
                        returnBook();
                        break;
                    case 5:
                        viewReports();
                        break;
                    case 6:
                        clearConsole();
                        System.out.println("Exiting the system. Goodbye!");
                        return; 
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    // Manage Books menu
    private void manageBooks() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            clearConsole();
            System.out.println("\n--- Manage Books ---");
            System.out.println("\033[32m1. Add Book\033[0m");
            System.out.println("\033[32m2. View Books\033[0m");
            System.out.println("\033[32m3. Update Book\033[0m");
            System.out.println("\033[32m4. Delete Book\033[0m");
            System.out.println("\033[32m5. Search Book\033[0m");
            System.out.println("\033[32m6. Go Back to Main Menu\033[0m");
            System.out.print("\033[31m1Enter your choice:\033[0m");

            String input = scanner.nextLine();
            if (isValidInteger(input)) {
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        viewBooks();
                        break;
                    case 3:
                        updateBook();
                        break;
                    case 4:
                        deleteBook();
                        break;
                    case 5:
                        searchBook();
                        break;
                    case 6:
                        return; 
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    // Add Book functionality
    private void addBook() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            clearConsole();
            System.out.println("\n--- Add Book ---");
            System.out.print("Enter Book ID: ");
            String bookID = scanner.nextLine();
    
            // Check if the Book ID already exists
            for (int i = 0; i < bookCount; i++) {
                if (books[i][0].equals(bookID)) {
                    System.out.println("Book ID already exists. Please enter a unique Book ID.");
                    return;
                }
            }
    
            System.out.print("Enter Title: ");
            String title = scanner.nextLine();
    
            System.out.print("Enter Author: ");
            String author = scanner.nextLine();
    
            System.out.print("Enter Genre: ");
            String genre = scanner.nextLine();
    
            System.out.print("Enter Quantity: ");
            String quantityInput = scanner.nextLine();
    
            // Validate Quantity
            if (isValidInteger(quantityInput)) {
                int quantity = Integer.parseInt(quantityInput);
                if (quantity <= 0) {
                    System.out.println("Quantity must be a positive integer.");
                    return;
                }
    
                
                if (bookCount < books.length) {
                    books[bookCount][0] = bookID;
                    books[bookCount][1] = title;
                    books[bookCount][2] = author;
                    books[bookCount][3] = genre;
                    books[bookCount][4] = String.valueOf(quantity);
                    bookCount++;
    
                    System.out.println("Book added successfully!");
                } else {
                    System.out.println("Library is full. Cannot add more books.");
                    return;
                }
            } else {
                System.out.println("Invalid input. Quantity must be a positive integer.");
            }
    
            
            System.out.print("Do you want to add another book? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; // Exit the loop and return to the menu
            }
        }
    }
    

    // View Books functionality
    private void viewBooks() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            clearConsole();
            System.out.println("\n--- View Books ---");
            if (bookCount == 0) {
                System.out.println("No books available.");
            } else {
                System.out.printf("%-10s %-20s %-20s %-15s %-10s\n", "Book ID", "Title", "Author", "Genre", "Quantity");
                System.out.println("-------------------------------------------------------------------------------------");
                for (int i = 0; i < bookCount; i++) {
                    System.out.printf("%-10s %-20s %-20s %-15s %-10s\n", books[i][0], books[i][1], books[i][2], books[i][3], books[i][4]);
                }
            }
    
            
            System.out.print("Do you want to view the book list again? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; // Exit the loop and return to the menu
            }
        }
    }
    

    // Update Book functionality
    private void updateBook() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            clearConsole();
            System.out.println("\n--- Update Book ---");
            System.out.print("Enter Book ID to update: ");
            String bookID = scanner.nextLine();
    
            boolean bookFound = false;
            for (int i = 0; i < bookCount; i++) {
                if (books[i][0].equals(bookID)) {
                    bookFound = true;
    
                    System.out.println("Current Details - Title: " + books[i][1] + ", Author: " + books[i][2] + ", Genre: " + books[i][3] + ", Quantity: " + books[i][4]);
    
                    System.out.print("Enter new Title: ");
                    books[i][1] = scanner.nextLine();
    
                    System.out.print("Enter new Author: ");
                    books[i][2] = scanner.nextLine();
    
                    System.out.print("Enter new Genre: ");
                    books[i][3] = scanner.nextLine();
    
                    System.out.print("Enter new Quantity: ");
                    String quantityInput = scanner.nextLine();
                    if (isValidInteger(quantityInput)) {
                        int quantity = Integer.parseInt(quantityInput);
                        if (quantity > 0) {
                            books[i][4] = String.valueOf(quantity);
                            System.out.println("Book details updated successfully!");
                        } else {
                            System.out.println("Quantity must be a positive integer.");
                        }
                    } else {
                        System.out.println("Invalid input. Quantity must be a positive integer.");
                    }
                    break; 
                }
            }
    
            if (!bookFound) {
                System.out.println("Book ID not found.");
            }
    
            
            System.out.print("Do you want to update another book? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; 
            }
        }
    }

    // Delete Book functionality
    private void deleteBook() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            System.out.println("\n--- Delete Book ---");
            System.out.print("Enter Book ID to delete: ");
            String bookID = scanner.nextLine();
    
            boolean bookFound = false;
    
            for (int i = 0; i < bookCount; i++) {
                if (books[i][0].equals(bookID)) {
                    bookFound = true;
    
                    
                    for (int j = i; j < bookCount - 1; j++) {
                        books[j] = books[j + 1];
                    }
    
                    books[bookCount - 1] = null; 
                    bookCount--;
    
                    System.out.println("Book deleted successfully!");
                    break; 
                }
            }
    
            if (!bookFound) {
                System.out.println("Book ID not found.");
            }
    
            
            System.out.print("Do you want to delete another book? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; 
            }
        }
    }
    

    // Search Book functionality
    private void searchBook() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            clearConsole();
            System.out.println("\n--- Search Book ---");
            System.out.print("Enter Book ID to search: ");
            String bookID = scanner.nextLine();
    
            boolean bookFound = false;
    
            for (int i = 0; i < bookCount; i++) {
                if (books[i][0].equals(bookID)) {
                    bookFound = true;
                    System.out.println("Book found!");
                    System.out.println("Book ID: " + books[i][0]);
                    System.out.println("Title: " + books[i][1]);
                    System.out.println("Author: " + books[i][2]);
                    System.out.println("Genre: " + books[i][3]);
                    System.out.println("Quantity: " + books[i][4]);
                    break; 
                }
            }
    
            if (!bookFound) {
                System.out.println("Book ID not found.");
            }
    
            
            System.out.print("Do you want to search for another book? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; 
            }
        }
    }
    

    private boolean isValidInteger(String input) {
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isDigit(input.charAt(i))) {
                return false;
            }
        }
        return !input.isEmpty();
    }
    private void manageMembers1() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            System.out.println("\n--- Manage Members ---");
            System.out.println("1. Add Member");
            System.out.println("2. Update Member");
            System.out.println("3. Delete Member");
            System.out.println("4. Search Member");
            System.out.println("5. Go Back to Main Menu");
            System.out.print("Enter your choice: ");
    
            String input = scanner.nextLine();
            if (isValidInteger(input)) {
                int choice = Integer.parseInt(input);
    
                switch (choice) {
                    case 1:
                        addMember();
                        break;
                    case 2:
                        updateMember();
                        break;
                    case 3:
                        deleteMember();
                        break;
                    case 4:
                        searchMember1();
                        break;
                    case 5:
                        return; 
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    private void addMember() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            System.out.println("\n--- Add Member ---");
            System.out.print("Enter Member ID: ");
            String memberID = scanner.nextLine();
    
            // Check if Member ID is unique
            for (int i = 0; i < memberCount; i++) {
                if (members[i][0].equals(memberID)) {
                    System.out.println("Member ID already exists. Please enter a unique Member ID.");
                    return;
                }
            }
    
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
    
            System.out.print("Enter Contact Number: ");
            String contact = scanner.nextLine();
            if (!contact.matches("\\d{10}")) { // Validate contact number (10 digits)
                System.out.println("Invalid contact number. Please enter a valid 10-digit phone number.");
                return;
            }
    
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            if (!email.matches("[^@]+@[^@]+\\.[^@]+")) { // Validate email format
                System.out.println("Invalid email format.");
                return;
            }
    
            // Add member to the array
            if (memberCount < members.length) {
                members[memberCount][0] = memberID;
                members[memberCount][1] = name;
                members[memberCount][2] = contact;
                members[memberCount][3] = email;
                memberCount++;
                System.out.println("Member added successfully!");
            } else {
                System.out.println("Maximum number of members reached. Cannot add more.");
                return;
            }
    
            
            System.out.print("Do you want to add another member? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; 
            }
        }
    }
    
    private void deleteMember() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            System.out.println("\n--- Delete Member ---");
            System.out.print("Enter Member ID to delete: ");
            String memberID = scanner.nextLine();
    
            boolean memberFound = false;
    
            for (int i = 0; i < memberCount; i++) {
                if (members[i][0].equals(memberID)) {
                    memberFound = true;
    
                    
                    for (int j = i; j < memberCount - 1; j++) {
                        members[j] = members[j + 1];
                    }
    
                    members[memberCount - 1] = null;
                    memberCount--;
    
                    System.out.println("Member deleted successfully!");
                    break; 
                }
            }
    
            if (!memberFound) {
                System.out.println("Member ID not found.");
            }
    
            
            System.out.print("Do you want to delete another member? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; // Exit the loop and return to the menu
            }
        }
    }
          
    private void updateMember() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            System.out.println("\n--- Update Member ---");
            System.out.print("Enter Member ID to update: ");
            String memberID = scanner.nextLine();
    
            boolean memberFound = false;
    
            for (int i = 0; i < memberCount; i++) {
                if (members[i][0].equals(memberID)) {
                    memberFound = true;
    
                    // Display current details of the member
                    System.out.println("Current Details - Name: " + members[i][1] + ", Contact: " + members[i][2] + ", Email: " + members[i][3]);
    
                    // Prompt for new details
                    System.out.print("Enter new Name: ");
                    members[i][1] = scanner.nextLine();
    
                    System.out.print("Enter new Contact Number: ");
                    String newContact = scanner.nextLine();
                    if (!newContact.matches("\\d{10}")) { // Validate contact number (10 digits)
                        System.out.println("Invalid contact number. Please enter a valid 10-digit phone number.");
                        return;
                    }
                    members[i][2] = newContact;
    
                    System.out.print("Enter new Email: ");
                    String newEmail = scanner.nextLine();
                    if (!newEmail.matches("[^@]+@[^@]+\\.[^@]+")) { // Validate email format
                        System.out.println("Invalid email format.");
                        return;
                    }
                    members[i][3] = newEmail;
    
                    System.out.println("Member details updated successfully!");
                    break; 
                }
            }
    
            if (!memberFound) {
                System.out.println("Member ID not found.");
            }
    
            
            System.out.print("Do you want to update another member? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; 
            }
        }
    }
    
    private void searchMember() {
        Scanner scanner = new Scanner(System.in);
    
        System.out.println("\n--- Search Member ---");
        System.out.print("Enter Member ID to search: ");
        String memberID = scanner.nextLine();
    
        for (int i = 0; i < memberCount; i++) {
            if (members[i][0].equals(memberID)) {
                System.out.println("Member found!");
                System.out.println("Member ID: " + members[i][0]);
                System.out.println("Name: " + members[i][1]);
                System.out.println("Contact: " + members[i][2]);
                System.out.println("Email: " + members[i][3]);
                return;
            }
        }
    
        System.out.println("Member ID not found.");
    }
    private void searchMember1() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            System.out.println("\n--- Search Member ---");
            System.out.print("Enter Member ID to search: ");
            String memberID = scanner.nextLine();
    
            boolean memberFound = false;
    
            
            for (int i = 0; i < memberCount; i++) {
                if (members[i][0].equals(memberID)) {
                    memberFound = true;
                    System.out.println("Member found!");
                    System.out.println("Member ID: " + members[i][0]);
                    System.out.println("Name: " + members[i][1]);
                    System.out.println("Contact: " + members[i][2]);
                    System.out.println("Email: " + members[i][3]);
                    break; 
                }
            }
    
            if (!memberFound) {
                System.out.println("Member ID not found.");
            }
    
            
            System.out.print("Do you want to search for another member? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();
            if (!choice.equals("yes")) {
                break; 
            }
        }
    }
    
    
    
    
    private void viewAllMembers() {
        System.out.println("\n--- View All Members ---");
    
        if (memberCount == 0) {
            System.out.println("No members are registered in the system.");
        } else {
            System.out.printf("%-10s %-20s %-15s %-30s\n", "Member ID", "Name", "Contact Number", "Email");
            System.out.println("---------------------------------------------------------------------------------------------");
    
            for (int i = 0; i < memberCount; i++) {
                System.out.printf("%-10s %-20s %-15s %-30s\n", members[i][0], members[i][1], members[i][2], members[i][3]);
            }
        }
    }
    private static final int MAX_ISSUED_BOOKS = 100;
    private static String[][] issuedBooks = new String[MAX_ISSUED_BOOKS][3]; // Each record has: Book ID, Member ID, Due Date
    private static int issuedBookCount = 0;

// Issue Book Method
private void issueBook() {
    Scanner scanner = new Scanner(System.in);

    while (true) {
        clearConsole();
        System.out.println("\n--- Issue Book ---");

        // Input Member ID
        System.out.print("Enter Member ID: ");
        String memberID = scanner.nextLine();

        // Validate Member ID
        if (!isValidMember(memberID)) {
            System.out.println("Member ID does not exist in the system. Please try again.");
            continue; // Restart the loop
        }

        // Input Book ID
        System.out.print("Enter Book ID: ");
        String bookID = scanner.nextLine();

        // Validate Book ID and availability
        int bookIndex = findBookIndex(bookID);
        if (bookIndex == -1) {
            System.out.println("Book ID does not exist in the system. Please try again.");
            continue; // Restart the loop
        }

        if (Integer.parseInt(books[bookIndex][4]) <= 0) {
            System.out.println("The book is currently unavailable for borrowing.");
            continue; // Restart the loop
        }

        // Input Due Date
        System.out.print("Enter Due Date (YYYY-MM-DD): ");
        String dueDate = scanner.nextLine();

        // Record the transaction
        issuedBooks[issuedBookCount][0] = bookID;
        issuedBooks[issuedBookCount][1] = memberID;
        issuedBooks[issuedBookCount][2] = dueDate;
        issuedBookCount++;

        // Reduce book quantity
        int currentQuantity = Integer.parseInt(books[bookIndex][4]);
        books[bookIndex][4] = String.valueOf(currentQuantity - 1);

        System.out.println("Book issued successfully!");

        // Ask if another book should be issued
        System.out.print("Do you want to issue another book? (yes/no): ");
        String choice = scanner.nextLine().toLowerCase();
        if (!choice.equals("yes")) {
            break;
        }
    }
}

// Helper Method to Validate Member
private boolean isValidMember(String memberID) {
    // This should check if the member exists in the system
    // Placeholder logic for now
    // Replace with actual member validation logic when the member module is implemented
    return true; // Assume all members are valid
}

// Helper Method to Find Book Index
private int findBookIndex(String bookID) {
    for (int i = 0; i < bookCount; i++) {
        if (books[i][0].equals(bookID)) {
            return i; // Return the index of the book
        }
    }
    return -1; // Return -1 if the book is not found
}






private void returnBook() {
    Scanner scanner = new Scanner(System.in);

    while (true) {
        clearConsole();
        System.out.println("\n--- Return Book ---");

        // Step 1: Enter Member ID
        System.out.print("Enter Member ID: ");
        String memberID = scanner.nextLine();

        // Validate Member ID
        boolean memberExists = false;
        for (int i = 0; i < memberCount; i++) {
            if (members[i][0].equals(memberID)) {
                memberExists = true;
                break;
            }
        }

        if (!memberExists) {
            System.out.println("Invalid Member ID.");
            System.out.print("Do you want to try again? (yes/no): ");
            if (!scanner.nextLine().equalsIgnoreCase("yes")) {
                break;
            }
            continue;
        }

        // Step 2: Enter Book ID
        System.out.print("Enter Book ID: ");
        String bookID = scanner.nextLine();

        // Check if the book was issued to the member
        int issuedIndex = -1;
        for (int i = 0; i < issuedBookCount; i++) {
            if (issuedBooks[i][0].equals(bookID) && issuedBooks[i][1].equals(memberID)) {
                issuedIndex = i;
                break;
            }
        }

        if (issuedIndex == -1) {
            System.out.println("No record found for the given Member ID and Book ID.");
            System.out.print("Do you want to try again? (yes/no): ");
            if (!scanner.nextLine().equalsIgnoreCase("yes")) {
                break;
            }
            continue;
        }

        // Step 3: Calculate Overdue Fine
        String dueDateString = issuedBooks[issuedIndex][2];
        LocalDate dueDate = LocalDate.parse(dueDateString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate currentDate = LocalDate.now();
        long overdueDays = ChronoUnit.DAYS.between(dueDate, currentDate);

        int fine = 0;
        if (overdueDays > 0) {
            fine = (int) (overdueDays * FINE_RATE);
            System.out.println("The book is overdue by " + overdueDays + " days. Fine: " + fine + " LKR");
        } else {
            System.out.println("The book is returned on time. No fine.");
        }

        // Step 4: Update Book Quantity
        int bookIndex = -1;
        for (int i = 0; i < bookCount; i++) {
            if (books[i][0].equals(bookID)) {
                bookIndex = i;
                break;
            }
        }

        if (bookIndex != -1) {
            int currentQuantity = Integer.parseInt(books[bookIndex][4]);
            books[bookIndex][4] = String.valueOf(currentQuantity + 1);
        }

        // Step 5: Remove Issued Record
        for (int i = issuedIndex; i < issuedBookCount - 1; i++) {
            issuedBooks[i] = issuedBooks[i + 1];
        }
        issuedBooks[issuedBookCount - 1] = null;
        issuedBookCount--;

        // Step 6: Confirmation
        System.out.println("Book returned successfully!");
        if (fine > 0) {
            System.out.println("Fine Amount: " + fine + " LKR");
        }

        // Step 7: Prompt for another return
        System.out.print("Do you want to return another book? (yes/no): ");
        if (!scanner.nextLine().equalsIgnoreCase("yes")) {
            break;
        }
    }
}

    

private void viewReports() {
    Scanner scanner = new Scanner(System.in);

    while (true) {
        clearConsole();
        System.out.println("\n--- View Reports ---");
        System.out.println("1. Overdue Books");
        System.out.println("2. Books Issued Per Member");
        System.out.println("3. Go Back");
        System.out.print("Enter your choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                viewOverdueBooks();
                break;

            case "2":
                viewBooksIssuedPerMember();
                break;

            case "3":
                return;

            default:
                System.out.println("Invalid choice. Please try again.");
        }

        System.out.print("\nDo you want to view another report? (yes/no): ");
        if (!scanner.nextLine().equalsIgnoreCase("yes")) {
            break;
        }
    }
}

private void viewOverdueBooks() {
    clearConsole();
    System.out.println("\n--- Overdue Books Report ---");
    System.out.printf("%-15s %-15s %-15s %-15s %-15s\n", "Book ID", "Member ID", "Due Date", "Days Overdue", "Fine Amount");

    LocalDate currentDate = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    boolean hasOverdueBooks = false;

    for (int i = 0; i < issuedBookCount; i++) {
        LocalDate dueDate = LocalDate.parse(issuedBooks[i][2], formatter);

        if (currentDate.isAfter(dueDate)) {
            hasOverdueBooks = true;
            long overdueDays = ChronoUnit.DAYS.between(dueDate, currentDate);
            double fine = overdueDays * 0.50; // Fine rate: $0.50 per day

            System.out.printf("%-15s %-15s %-15s %-15d %-15.2f\n",
                issuedBooks[i][0], // Book ID
                issuedBooks[i][1], // Member ID
                issuedBooks[i][2], // Due Date
                overdueDays,
                fine);
        }
    }

    if (!hasOverdueBooks) {
        System.out.println("No overdue books found.");
    }
}

private void viewBooksIssuedPerMember() {
    clearConsole();
    System.out.println("\n--- Books Issued Per Member Report ---");
    System.out.printf("%-15s %-15s\n", "Member ID", "Total Books Issued");

    HashMap<String, Integer> memberBooksCount = new HashMap<>();

    // Count books issued to each member
    for (int i = 0; i < issuedBookCount; i++) {
        String memberID = issuedBooks[i][1];
        memberBooksCount.put(memberID, memberBooksCount.getOrDefault(memberID, 0) + 1);
    }

    if (memberBooksCount.isEmpty()) {
        System.out.println("No books are currently issued.");
    } else {
        for (Map.Entry<String, Integer> entry : memberBooksCount.entrySet()) {
            System.out.printf("%-15s %-15d\n", entry.getKey(), entry.getValue());
        }
    }
}
}