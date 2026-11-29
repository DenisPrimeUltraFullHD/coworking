package com.coworking;
import javax.persistence.*;

@Entity
@Table(name = "packages")
public class ResidentPackage {

    @Id
    @Column(name = "package_name")
    private String packageName;

    @Column(name = "print_hours_per_month")
    private Integer printHoursPerMonth;

    public ResidentPackage() {}

    public String getpackageName() { return packageName; }
    public void setpackageName(String packageName) { this.packageName = packageName; }
    public Integer getprintHoursPerMonth() { return printHoursPerMonth; }
    public void setprintHoursPerMonth(Integer printHoursPerMonth) { this.printHoursPerMonth = printHoursPerMonth; }

}