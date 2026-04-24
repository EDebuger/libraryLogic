package dto;

import java.util.Date;

public class LoanDTO {

    private int loanId;
    private int bookId;
    private int memberId;
    private Date loanDate;
    private Date dueDate;
    private String loanTitle;

    public LoanDTO (int loanId,int bookId, int memberId, Date loanDate, Date dueDate, String title) {
        this.loanId = loanId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.loanTitle = title;
    }

    public int getLoanId() {return loanId;}

    public void setLoanId(int loanId) {this.loanId = loanId;}

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public Date getLoanDate() {
        return loanDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public String getLoanTitle() {
        return loanTitle;
    }

    @Override
    public String toString() {
        return "LoanDTO{" +
                "bookId=" + bookId +
                ", memberId=" + memberId +
                ", loanDate=" + loanDate +
                ", dueDate=" + dueDate +
                ", loanTitle='" + loanTitle + '\'' +
                '}';
    }
}
