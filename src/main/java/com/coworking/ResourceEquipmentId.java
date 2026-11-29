package com.coworking;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.*;

@Embeddable
public class ResourceEquipmentId implements Serializable {

    private String resourceName;
    private String equipmentName;

    public ResourceEquipmentId() {}

    public String getresourceName() { return resourceName; }
    public void setresourceName(String resourceName) { this.resourceName = resourceName; }
    public String getequipmentName() { return equipmentName; }
    public void setequipmentName(String equipmentName) { this.equipmentName = equipmentName; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ResourceEquipmentId)) return false;
        ResourceEquipmentId that = (ResourceEquipmentId) o;
        return Objects.equals(resourceName, that.resourceName)
            && Objects.equals(equipmentName, that.equipmentName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceName, equipmentName);
    }
}