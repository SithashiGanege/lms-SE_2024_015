
package lms.model;

public class Book extends LibraryItem implements Reservable {

    private String author;
    private Member reservedBy;

    public Book(String id, String title, String author) {
        super(id, title);
        setAuthor(author);
    }

    public String getAuthor() {
        return author;
    }

    public Member getReservedBy() { return reservedBy; }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be blank");
        }
        this.author = author;
    }
    @Override
    public void reserve(Member m){
        reservedBy = m;
        System.out.println(getTitle() + " reserved for " + m.getName());
    }

    @Override
    public void cancelReservation(){
        reservedBy = null;
    }

    @Override
    public boolean isReserved(){
        return  reservedBy != null;
    }

    @Override
    public double calculateLateFee(int daysLate){ return daysLate * 10.0; }
}
