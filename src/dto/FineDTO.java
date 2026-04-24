package dto;

import java.math.BigDecimal;
import java.sql.Date;

public class FineDTO {

    private int id;
    private int loanId;
    private BigDecimal amount;
    private Date issuedDate;
    private Date paidDate;
    private String status;
    private String title;
    private int memberId;

    public FineDTO(int id, int loanId, BigDecimal amount, Date issuedDate, Date paidDate, String status, String title, int memberId) {
        this.id = id;
        this.loanId = loanId;
        this.amount = amount;
        this.issuedDate = issuedDate;
        this.paidDate = paidDate;
        this.status = status;
        this.title = title;
        this.memberId = memberId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Date getIssuedDate() {
        return issuedDate;
    }

    public void setIssuedDate(Date issuedDate) {
        this.issuedDate = issuedDate;
    }

    public Date getPaidDate() {
        return paidDate;
    }

    public void setPaidDate(Date paidDate) {
        this.paidDate = paidDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTitle() {return title;}

    public void setTitle(String title) {this.title = title;}

    public int getMemberId() {return memberId;}

    public void setMemberId(int memberId) {this.memberId = memberId;}

    @Override
    public String toString() {
        return "FineDTO{" +
                "id=" + id +
                ", loanId=" + loanId +
                ", amount=" + amount +
                ", issuedDate=" + issuedDate +
                ", paidDate=" + paidDate +
                ", status='" + status +// '\'' +
                ", title='" + title +// '\'' +
                //", memberId=" + memberId +
                '}';
    }
}
