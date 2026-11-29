package com.coworking;
import javax.persistence.*;

@Entity
@Table(name = "residents")
public class ResidentName {

    @Id
    @Column(name = "resident_name")
    private String residentName;

    @ManyToOne
    @JoinColumn(name = "package_name")
    private ResidentPackage residentPackage;

    public ResidentName() {}

    public String getresidentName() { return residentName; }
    public void setresidentName(String residentName) { this.residentName = residentName; }
    public ResidentPackage getresidentPackage() { return residentPackage; }
    public void setresidentPackage(ResidentPackage residentPackage) { this.residentPackage = residentPackage; }
}