package model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "room")
public class Room {

    @Id
    @Column(name = "rID", length = 20)
    private String rID;

    @Column(name = "roomType", length = 20)
    private String roomType;

    @Column(name = "floor")
    private int floor;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "price", precision = 10, scale = 3)
    private BigDecimal price;

    @Column(name = "note", length = 50)
    private String note;

    public Room() {
    }

    public Room(String rID) {
        this.rID = rID;
    }

    public Room(String rID, String roomType, int floor, String status, BigDecimal price, String note) {
        this.rID = rID;
        this.roomType = roomType;
        this.floor = floor;
        this.status = status;
        this.price = price;
        this.note = note;
    }

    public String getrID() {
        return rID;
    }

    public void setrID(String rID) {
        this.rID = rID;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}