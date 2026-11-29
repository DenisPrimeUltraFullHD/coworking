package com.coworking;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import javax.persistence.*;

@Embeddable
public class BookingId implements Serializable {

    private String residentName;
    private String resourceName;

    @Column(name = "usage_date")
    private LocalDate usageDate;

    public BookingId() {}

    public String getresidentName() { return residentName; }
    public void setresidentName(String residentName) { this.residentName = residentName; }
    public String getresourceName() { return resourceName; }
    public void setresourceName(String resourceName) { this.resourceName = resourceName; }
    public LocalDate getusageDate() { return usageDate; }
    public void setusageDate(LocalDate usageDate) { this.usageDate = usageDate; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingId)) return false;
        BookingId that = (BookingId) o;
        return Objects.equals(residentName, that.residentName)
            && Objects.equals(resourceName, that.resourceName)
            && Objects.equals(usageDate, that.usageDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(residentName, resourceName, usageDate);
    }
}