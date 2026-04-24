package model;

import java.sql.Date;

public class Member {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private Date membershipDate;
    private String membershipType;
    private String status;
    private String password;

    public enum memberStatus { ACTIVE, SUSPENDED, EXPIRED}

    public Member (int id, String firstName, String lastName, String email, Date membershipDate, String membershipType, String status, String password) {
       this.id = id;
       this.firstName = firstName;
       this.lastName = lastName;
       this.email = email;
       this.membershipDate = membershipDate;
       this.membershipType = membershipType;
       this.status = status;
       this.password = password;
    }
    public Member (int id, String email, String membershipType, String status, String password) {
       this.id = id;
       this.email = email;
       this.membershipType = membershipType;
       this.status = status;
       this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getMembershipDate() {
        return membershipDate;
    }

    public void setMembershipDate(Date membershipDate) {
        this.membershipDate = membershipDate;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", membershipDate=" + membershipDate +
                ", membershipType='" + membershipType + '\'' +
                ", status='" + status + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
