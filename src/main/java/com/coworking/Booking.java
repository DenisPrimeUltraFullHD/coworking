package com.coworking;
import javax.persistence.*;

@Entity
@Table(name = "booking")
public class Booking {

    @EmbeddedId
    private BookingId id;
    
    @ManyToOne
    @MapsId("residentName")
    @JoinColumn(name = "resident_name")
    private ResidentName residentName;

    @ManyToOne
    @MapsId("resourceName")
    @JoinColumn(name = "resource_name")
    private Resources resourceName;

    @Column(name = "booked_hours")
    private Integer bookedHours;

    public Booking() {}

    public ResidentName getresidentName() { return residentName; }
    public void setresidentName(ResidentName residentName) { this.residentName = residentName; }
    public Resources getresourceName() { return resourceName; }
    public void setresourceName(Resources resourceName) { this.resourceName = resourceName; }
    public BookingId getid() { return id; }
    public void setid(BookingId id) { this.id = id; }
    public Integer getbookedHours() { return bookedHours; }
    public void setbookedHours(Integer bookedHours) { this.bookedHours = bookedHours; }

} 