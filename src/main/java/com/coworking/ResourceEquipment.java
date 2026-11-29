package com.coworking;
import javax.persistence.*;

@Entity
@Table(name = "resource_equipment")
public class ResourceEquipment {

    @EmbeddedId
    private ResourceEquipmentId id;
    
    @ManyToOne
    @MapsId("resourceName")
    @JoinColumn(name = "resource_name")
    private Resources resourceName;

    @ManyToOne
    @MapsId("equipmentName")
    @JoinColumn(name = "equipment_name")
    private Equipment equipmentName;

    public ResourceEquipment() {}

    public Resources getresourceName() { return resourceName; }
    public void setresourceName(Resources resourceName) { this.resourceName = resourceName; }
    public Equipment getequipmentName() { return equipmentName; }
    public void setequipmentName(Equipment equipmentName) { this.equipmentName = equipmentName; }
    public ResourceEquipmentId getid() { return id; }
    public void setid(ResourceEquipmentId id) { this.id = id; }

} 