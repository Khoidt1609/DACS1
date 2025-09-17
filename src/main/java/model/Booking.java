package model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @Column(name = "bID", length = 20)
    private String bID;

    @Column(name = "checkInDate")
    @Temporal(TemporalType.DATE)
    private Date checkinDate;

    @Column(name = "checkOutDate")
    @Temporal(TemporalType.DATE)
    private Date checkOutDate;

    @ManyToOne(fetch = FetchType.LAZY) // Hoặc EAGER nếu bạn luôn cần thông tin này
    @JoinColumn(name = "cID", nullable = false) // nullable = false nếu booking luôn phải có customer
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rID", nullable = false)
    private Room room;

    public Booking() {
    }

    public Booking(String bID, Date checkinDate, Date checkOutDate, Customer customer, Room room) {
        this.bID = bID;
        this.checkinDate = checkinDate;
        this.checkOutDate = checkOutDate;
        this.customer = customer;
        this.room = room;
    }

    public String getbID() {
        return bID;
    }

    public void setbID(String bID) {
        this.bID = bID;
    }

    public Date getCheckinDate() {
        return checkinDate;
    }

    public void setCheckinDate(Date checkinDate) {
        this.checkinDate = checkinDate;
    }

    public Date getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}