package model;

import java.math.BigDecimal;
import java.sql.Date;

public class Fine {

    private int id;
    private int loanId;
    private BigDecimal amount;
    private Date issuedDate;
    private Date paidDate;
    private String status;

    public Fine(int id, int loanId, BigDecimal amount, Date issuedDate, Date paidDate, String status) {
        this.id = id;
        this.loanId = loanId;
        this.amount = amount;
        this.issuedDate = issuedDate;
        this.paidDate = paidDate;
        this.status = status;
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

    @Override
    public String toString() {
        return "Bot{" +
                "id=" + id +
                ", lån Id=" + loanId +
                ", antal=" + amount +
                ", utdelat datum=" + issuedDate +
                //", paidDate=" + paidDate +
                //", status='" + status + '\'' +
                '}';
    }
}
