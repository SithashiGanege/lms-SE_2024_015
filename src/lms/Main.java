
package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Student;
import lms.model.Staff;
import lms.service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("B001", "Clean Code", "Robert C. Martin");

        Book book2 = new Book("B002", "Effective Java", "Joshua Bloch");

        DVD dvd1 = new DVD("D001", "Introduction to Algorithms", 120);

        Magazine magazine1 = new Magazine("M104", "Software Weekly", 104);

        library.addItem(book1);
        library.addItem(book2);
        library.addItem(dvd1);
        library.addItem(magazine1);

        Student student = new Student("M001", "Nadeesha Perera");

        Staff staff = new Staff("M002", "Mr. Kasun Silva");

        library.addMember(student);
        library.addMember(staff);

        library.listItems();

        library.listMembers();
        library.printAllLateFees(3);

        System.out.println("\n--- Loans ---");

        library.lend(book1, student);
        library.lend(book1, staff);

        library.lend(dvd1, staff);
        library.lend(magazine1, staff);

        System.out.println("\n--- Reservations ---");

        library.reserveIfPossible(book1, staff);
        library.reserveIfPossible(dvd1, staff);

        library.printMembersByActivity();

        try {
            Book invalidBook = new Book("B003", "", "Unknown Author");

            library.addItem(invalidBook);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid book: " + e.getMessage());
        }
    }
}
