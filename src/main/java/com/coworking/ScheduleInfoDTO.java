package com.coworking;

import java.time.LocalDate;

public class ScheduleInfoDTO {
    private String residentName;
    private String packageName;
    private Integer printHoursPerMonth;
    private String resourceName;
    private Integer capacity;
    private LocalDate usageDate;
    private Integer bookedHours;
    private String equipmentName;


    // Constructor
    public ScheduleInfoDTO(String residentName, String packageName, Integer printHoursPerMonth, String resourceName, Integer capacity, LocalDate usageDate, Integer bookedHours, String equipmentName) {
        this.residentName = residentName;
        this.packageName = packageName;
        this.printHoursPerMonth = printHoursPerMonth;
        this.resourceName = resourceName;
        this.capacity = capacity;
        this.usageDate = usageDate;
        this.bookedHours = bookedHours;
        this.equipmentName = equipmentName;
    }

    // Getters and Setters
    public String getresidentName() {
        return residentName;
    }

    public void setresidentName(String residentName) {
        this.residentName = residentName;
    }

    public String getpackageName() {
        return packageName;
    }

    public void setpackageName(String packageName) {
        this.packageName = packageName;
    }

    public Integer getprintHoursPerMonth() {
        return printHoursPerMonth;
    }

    public void setprintHoursPerMonth(Integer printHoursPerMonth) {
        this.printHoursPerMonth = printHoursPerMonth;
    }

    public String getresourceName() {
        return resourceName;
    }

    public void setresourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public Integer getcapacity() {
        return capacity;
    }

    public void setcapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public LocalDate getusageDate() {
        return usageDate;
    }

    public void setusageDate(LocalDate usageDate) {
        this.usageDate = usageDate;
    }

    public Integer getbookedHours() {
        return bookedHours;
    }

    public void setbookedHours(Integer bookedHours) {
        this.bookedHours = bookedHours;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    @Override
    public String toString() {
    return residentName + " | " + packageName + " | " + printHoursPerMonth + " | "
         + resourceName + " | " + capacity + " | " + usageDate + " | "
         + bookedHours + " | " + equipmentName;
    }
}