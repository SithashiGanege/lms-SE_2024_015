
package lms.model;

public abstract class LibraryItem implements Loanable{
    private String id;
    private String title;
    private boolean isBorrowed;

    public LibraryItem(String id, String title) {
        setId(id);
        setTitle(title);
        this.isBorrowed = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id cannot be blank");
        }
        this.id = id;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank");
        }
        this.title = title;
    }

    public abstract double calculateLateFee(int daysLate) ;

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "\n" + "id= " + id
                + "\n" + "title= " + title
                + "\n" + "borrowed= " + isBorrowed + "\n" ;
    }

    @Override
    public void loan(Member member){
        if(isBorrowed){
            System.out.println(getTitle() + " is already on loan");
            return;
        }
        if(member.getBorrowedCount() >= member.getMaxBorrowLimit()){
            System.out.println(member.getName() + " has reached the borrowing limit");
            return;
        }
        this.isBorrowed= true;
        member.incrementBorrowedCount();

        System.out.println(getTitle() + " loaned to " + member.getName());
    }

    @Override
    public void returnItem(){
        this.isBorrowed = false;
        System.out.println(getTitle() + " returned");
    }
}
