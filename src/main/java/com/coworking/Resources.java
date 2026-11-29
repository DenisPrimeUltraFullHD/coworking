package com.coworking;
import javax.persistence.*;

@Entity
@Table(name = "resources")
public class Resources {

    @Id
    @Column(name = "resource_name")
    private String resourcesName;

    @Column(name = "capacity")
    private Integer capacityName;

    public Resources() {}

    public String getResourcesName() { return resourcesName; }
    public void setResourcesName(String resourcesName) { this.resourcesName = resourcesName; }
    public Integer getcapacityName() { return capacityName; }
    public void setcapacityName(Integer capacityName) { this.capacityName = capacityName; }
}