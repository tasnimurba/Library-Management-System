package bd.edu.seu.lbraryproject.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
@Entity
public class BorrowRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne

    private User user;

    private String memberName;
    @ElementCollection
    private List<String> isbns;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    private long fine = 0;



    public BorrowRequest() {
        this.borrowDate = LocalDate.now(); // fallback for deserialization
    }


    public BorrowRequest(String memberName, List<String> isbns) {
        this.memberName = memberName;
        this.isbns = isbns;
        this.borrowDate = LocalDate.now(); // always set here
    }



    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public List<String> getIsbns() {
        return isbns;
    }

    public void setIsbns(List<String> isbns) {
        this.isbns = isbns;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public long getFine() {
        return fine;
    }

    public void setFine(long fine) {
        this.fine = fine;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }



    //ChronoUnit.DAYS.between(startDate, endDate): This calculates the number of
    // days between two dates (startDate and endDate).
    public void calculateFine() {
        if (borrowDate == null || returnDate == null) {
            this.fine = 0;
            return;
        }

        long daysLate = java.time.temporal.ChronoUnit.DAYS.between(borrowDate.plusDays(7), returnDate);
        this.fine = daysLate > 0 ? daysLate : 0;
    }

}
