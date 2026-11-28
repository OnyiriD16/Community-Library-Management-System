import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final List<Book> books = new ArrayList<>();
    private static final List<Member> members = new ArrayList<>();
    private static final List<Loan> loans = new ArrayList<>();
    private static int nextBookId = 13;
    private static int nextMemberId = 9;
    private static int nextLoanId = 1;
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd MMM yyyy");

    public static void main(String[] args) {
        seedData();
        banner();
        while (true) {
            menu();
            String choice = read("Choose an option: ");
            switch (choice) {
                case "1": listBooks(); break;
                case "2": addBook(); break;
                case "3": searchBooks(); break;
                case "4": registerMember(); break;
                case "5": listMembers(); break;
                case "6": borrowBook(); break;
                case "7": returnBook(); break;
                case "8": listLoans(); break;
                case "9": showReport(); break;
                case "0":
                    System.out.println();
                    System.out.println("Thanks for visiting the Community Library!");
                    return;
                default: System.out.println("Choose a number from 0 to 9.");
            }
            System.out.println();
        }
    }

    private static void banner() {
        System.out.println("+----------------------------------------------------+");
        System.out.println("|          COMMUNITY LIBRARY MANAGEMENT SYSTEM       |");
        System.out.println("+----------------------------------------------------+");
    }

    private static void menu() {
        System.out.println("+----------------------+----------------------+");
        System.out.println("|       MAIN MENU      |       OPTIONS        |");
        System.out.println("+----------------------+----------------------+");
        System.out.println("| 1. View books        | 2. Add a book        |");
        System.out.println("| 3. Search books      | 4. Register member   |");
        System.out.println("| 5. View members      | 6. Borrow a book     |");
        System.out.println("| 7. Return a book     | 8. Active loans      |");
        System.out.println("| 9. Library report    | 0. Exit              |");
        System.out.println("+----------------------+----------------------+");
    }

    private static void seedData() {
        books.add(new Book(1, "Things Fall Apart", "Chinua Achebe", "Fiction", 3));
        books.add(new Book(2, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 4));
        books.add(new Book(3, "1984", "George Orwell", "Fiction", 2));
        books.add(new Book(4, "The Alchemist", "Paulo Coelho", "Fiction", 3));
        books.add(new Book(5, "Pride and Prejudice", "Jane Austen", "Classic", 2));
        books.add(new Book(6, "The Great Gatsby", "F. Scott Fitzgerald", "Classic", 2));
        books.add(new Book(7, "Silent Spring", "Rachel Carson", "Science", 2));
        books.add(new Book(8, "The Little Prince", "Antoine de Saint-Exupery", "Fable", 3));
        books.add(new Book(9, "Educated", "Tara Westover", "Memoir", 2));
        books.add(new Book(10, "The Kite Runner", "Khaled Hosseini", "Fiction", 2));
        books.add(new Book(11, "Sapiens", "Yuval Noah Harari", "History", 2));
        books.add(new Book(12, "A Brief History of Time", "Stephen Hawking", "Science", 2));

        members.add(new Member(1, "Alex Morgan", "alex@example.com"));
        members.add(new Member(2, "Sam Taylor", "sam@example.com"));
        members.add(new Member(3, "Jordan Lee", "jordan@example.com"));
        members.add(new Member(4, "Casey Patel", "casey@example.com"));
        members.add(new Member(5, "Riley Chen", "riley@example.com"));
        members.add(new Member(6, "Avery Khan", "avery@example.com"));
        members.add(new Member(7, "Jamie Wilson", "jamie@example.com"));
        members.add(new Member(8, "Morgan Reed", "morgan@example.com"));
    }

    private static String read(String prompt) {
        System.out.print(prompt);
        return input.hasNextLine() ? input.nextLine().trim() : "0";
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            try {
                int value = Integer.parseInt(read(prompt));
                if (value > 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a positive whole number.");
        }
    }

    private static void listBooks() {
        System.out.println("BOOK CATALOGUE");
        System.out.println("+----+------------------------+--------------------+---------+");
        System.out.printf("| %-2s | %-22s | %-18s | %-7s |%n", "ID", "BOOK TITLE", "AUTHOR", "STOCK");
        System.out.println("+----+------------------------+--------------------+---------+");
        for (Book b : books) printBookRow(b);
        System.out.println("+----+------------------------+--------------------+---------+");
    }

    private static void printBookRow(Book b) {
        System.out.printf("| %-2d | %-22.22s | %-18.18s | %-7s |%n",
                b.id, b.title, b.author, b.available + "/" + b.copies);
    }

    private static void addBook() {
        String title = read("Title: ");
        String author = read("Author: ");
        String category = read("Category: ");
        int copies = readPositiveInt("Copies: ");
        books.add(new Book(nextBookId++, title, author, category, copies));
        System.out.println("Book added.");
    }

    private static void searchBooks() {
        String query = read("Search title, author, or type: ").toLowerCase();
        System.out.println("+----+------------------------+--------------------+---------+");
        System.out.printf("| %-2s | %-22s | %-18s | %-7s |%n", "ID", "BOOK TITLE", "AUTHOR", "STOCK");
        System.out.println("+----+------------------------+--------------------+---------+");
        boolean found = false;
        for (Book b : books) {
            if (b.title.toLowerCase().contains(query) || b.author.toLowerCase().contains(query)
                    || b.category.toLowerCase().contains(query)) {
                printBookRow(b);
                found = true;
            }
        }
        System.out.println("+----+------------------------+--------------------+---------+");
        if (!found) System.out.println("No matching books found.");
    }

    private static void registerMember() {
        String name = read("Member name: ");
        String email = read("Email: ");
        if (name.isEmpty() || email.isEmpty()) {
            System.out.println("Name and email are required.");
            return;
        }
        members.add(new Member(nextMemberId++, name, email));
        System.out.println("Member registered.");
    }

    private static void listMembers() {
        System.out.println("MEMBER DIRECTORY");
        System.out.println("+----+-----------------+------------------------+");
        System.out.printf("| %-2s | %-15s | %-22s |%n", "ID", "NAME", "EMAIL");
        System.out.println("+----+-----------------+------------------------+");
        for (Member m : members)
            System.out.printf("| %-2d | %-15.15s | %-22.22s |%n", m.id, m.name, m.email);
        System.out.println("+----+-----------------+------------------------+");
    }

    private static void borrowBook() {
        listMembers();
        int memberId = readPositiveInt("Member ID: ");
        Member member = findMember(memberId);
        if (member == null) { System.out.println("Member not found."); return; }
        listBooks();
        int bookId = readPositiveInt("Book ID: ");
        Book book = findBook(bookId);
        if (book == null) { System.out.println("Book not found."); return; }
        if (book.available == 0) { System.out.println("No copies available."); return; }
        book.available--;
        LocalDate today = LocalDate.now();
        LocalDate due = today.plusDays(14);
        loans.add(new Loan(nextLoanId++, bookId, memberId, today, due));
        System.out.println("Borrowed successfully. Due " + due.format(DATE) + ".");
    }

    private static void returnBook() {
        List<Loan> active = activeLoans();
        if (active.isEmpty()) { System.out.println("No active loans."); return; }
        printLoans(active);
        int loanId = readPositiveInt("Loan ID to return: ");
        for (Loan loan : active) {
            if (loan.id == loanId) {
                loan.returned = true;
                Book book = findBook(loan.bookId);
                if (book != null) book.available++;
                long late = Math.max(0, java.time.temporal.ChronoUnit.DAYS.between(loan.dueDate, LocalDate.now()));
                System.out.println("Book returned.");
                if (late > 0) System.out.printf("Overdue %d day(s); estimated fine £%.2f.%n", late, late * 0.50);
                else System.out.println("Returned on time. No fine.");
                return;
            }
        }
        System.out.println("Active loan not found.");
    }

    private static void listLoans() {
        List<Loan> active = activeLoans();
        if (active.isEmpty()) { System.out.println("No active loans."); return; }
        printLoans(active);
    }

    private static List<Loan> activeLoans() {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans) if (!loan.returned) result.add(loan);
        return result;
    }

    private static void printLoans(List<Loan> rows) {
        System.out.println("LOAN REGISTER");
        System.out.println("+----+--------------+--------------+-----------+--------+");
        System.out.printf("| %-2s | %-12s | %-12s | %-9s | %-6s |%n", "ID", "BOOK", "MEMBER", "DUE", "STATE");
        System.out.println("+----+--------------+--------------+-----------+--------+");
        for (Loan loan : rows) {
            Book book = findBook(loan.bookId);
            Member member = findMember(loan.memberId);
            String title = book == null ? "Unknown" : book.title;
            String name = member == null ? "Unknown" : member.name;
            String state = LocalDate.now().isAfter(loan.dueDate) ? "LATE" : "On loan";
            System.out.printf("| %-2d | %-12.12s | %-12.12s | %-9s | %-6s |%n",
                    loan.id, title, name, loan.dueDate.format(DateTimeFormatter.ofPattern("dd MMM")), state);
        }
        System.out.println("+----+--------------+--------------+-----------+--------+");
    }

    private static void showReport() {
        int copies = 0, available = 0, overdue = 0;
        for (Book book : books) { copies += book.copies; available += book.available; }
        for (Loan loan : loans)
            if (!loan.returned && LocalDate.now().isAfter(loan.dueDate)) overdue++;
        System.out.println("LIBRARY SUMMARY");
        System.out.println("+---------------------+----------+");
        System.out.printf("| %-19s | %-8s |%n", "MEASURE", "TOTAL");
        System.out.println("+---------------------+----------+");
        System.out.printf("| %-19s | %-8d |%n", "Book titles", books.size());
        System.out.printf("| %-19s | %-8d |%n", "All copies", copies);
        System.out.printf("| %-19s | %-8d |%n", "Available", available);
        System.out.printf("| %-19s | %-8d |%n", "Members", members.size());
        System.out.printf("| %-19s | %-8d |%n", "Active loans", activeLoans().size());
        System.out.printf("| %-19s | %-8d |%n", "Overdue loans", overdue);
        System.out.println("+---------------------+----------+");
    }

    private static Book findBook(int id) {
        for (Book book : books) if (book.id == id) return book;
        return null;
    }

    private static Member findMember(int id) {
        for (Member member : members) if (member.id == id) return member;
        return null;
    }

    private static class Book {
        int id, copies, available;
        String title, author, category;
        Book(int id, String title, String author, String category, int copies) {
            this.id = id; this.title = title; this.author = author;
            this.category = category; this.copies = copies; this.available = copies;
        }
    }

    private static class Member {
        int id;
        String name, email;
        Member(int id, String name, String email) { this.id = id; this.name = name; this.email = email; }
    }

    private static class Loan {
        int id, bookId, memberId;
        LocalDate borrowDate, dueDate;
        boolean returned;
        Loan(int id, int bookId, int memberId, LocalDate borrowDate, LocalDate dueDate) {
            this.id = id; this.bookId = bookId; this.memberId = memberId;
            this.borrowDate = borrowDate; this.dueDate = dueDate;
        }
    }
}