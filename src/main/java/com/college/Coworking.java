package com.college;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/* 
  Колекція, в якій зберігатися документ баз даних MongoDB, що показует резидентов и какие ресурсы забронированы на какое время.
*/
@Document(collection = "coworking-schedule")
public class Coworking {
    @Id
    private String id;
    private String residentName;
    private String packageName;
    private String printHoursPerMonth;
    private String resourceName;
    private String capacity;
    private String usageDate;
    private String bookedHours;
    private String resourceEquipment;


    public Coworking(String residentName, String packageName, String printHoursPerMonth, String resourceName, String capacity, String usageDate, String bookedHours, String resourceEquipment) {
        this.residentName = residentName;
        this.packageName = packageName;
        this.printHoursPerMonth = printHoursPerMonth;
        this.resourceName = resourceName;
        this.capacity = capacity;
        this.usageDate = usageDate;
        this.bookedHours = bookedHours;
        this.resourceEquipment = resourceEquipment;
    }

    public String toString() {
        return "Coworking {" +
                " id=\"" + id + "\"\n" +
                " residentName=\"" + residentName + "\"\n" +
                " packageName=\"" + packageName + "\"\n" +
                " printHoursPerMonth=\"" + printHoursPerMonth + "\"\n" +
                " resourceName=\"" + resourceName + "\"\n" +
                " capacity=\"" + capacity + "\"\n" +
                " usageDate=\"" + usageDate + "\"\n" +
                " bookedHours=\"" + bookedHours + "\"\n" +
                " resourceEquipment=\"" + resourceEquipment + "\"\n" +
                "}";
    }
}