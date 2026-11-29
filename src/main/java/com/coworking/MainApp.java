package com.coworking;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


import java.time.LocalDate;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        // Створення фабрики сесій Hibernate
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(ResidentPackage.class)
                .addAnnotatedClass(Resources.class)
                .addAnnotatedClass(Equipment.class)
                .addAnnotatedClass(ResidentName.class)
                .addAnnotatedClass(ResourceEquipment.class)
                .addAnnotatedClass(Booking.class)
                .buildSessionFactory();

        // Перша транзакція: Додавання даних 
        try (Session session = factory.openSession()) {
            // Початок транзакції
            session.beginTransaction();

            ResidentPackage komandnyi = new ResidentPackage();
            komandnyi.setpackageName("Командний");
            komandnyi.setprintHoursPerMonth(5);
            session.save(komandnyi);

            ResidentPackage indyvidualnyi = new ResidentPackage();
            indyvidualnyi.setpackageName("Індивідуальний");
            indyvidualnyi.setprintHoursPerMonth(2);
            session.save(indyvidualnyi);

            ResidentName orbita = new ResidentName();
            orbita.setresidentName("Команда Орбіта");
            orbita.setresidentPackage(komandnyi);
            session.save(orbita);

            ResidentName kravets = new ResidentName();
            kravets.setresidentName("ФОП Кравець");
            kravets.setresidentPackage(indyvidualnyi);
            session.save(kravets);

            ResidentName vector = new ResidentName();
            vector.setresidentName("Команда Вектор");
            vector.setresidentPackage(komandnyi);
            session.save(vector);

            ResidentName moroz = new ResidentName();
            moroz.setresidentName("ФОП Мороз");
            moroz.setresidentPackage(indyvidualnyi);
            session.save(moroz);

            ResidentName liniya = new ResidentName();
            liniya.setresidentName("Студія Лінія");
            liniya.setresidentPackage(komandnyi);
            session.save(liniya);
            
            Resources dnipro = new Resources();
            dnipro.setResourcesName("Переговорна Дніпро");
            dnipro.setcapacityName(6);
            session.save(dnipro);

            Resources tyasmn = new Resources();
            tyasmn.setResourcesName("Переговорна Тясмин");
            tyasmn.setcapacityName(10);
            session.save(tyasmn);

            Resources tisha = new Resources();
            tisha.setResourcesName("Кабіна Тиша");
            tisha.setcapacityName(1);
            session.save(tisha);

            Resources podiya = new Resources();
            podiya.setResourcesName("Зала Події");
            podiya.setcapacityName(20);
            session.save(podiya);

            Equipment doshka = new Equipment();
            doshka.setEquipmentName("Дошка");
            session.save(doshka);

            Equipment ekran = new Equipment();
            ekran.setEquipmentName("Екран");
            session.save(ekran);

            Equipment proektor = new Equipment();
            proektor.setEquipmentName("Проєктор");
            session.save(proektor);

            Equipment micro = new Equipment();
            micro.setEquipmentName("Мікрофон");
            session.save(micro);

            Equipment buds = new Equipment();
            buds.setEquipmentName("Навушники");
            session.save(buds);

            Equipment akus = new Equipment();
            akus.setEquipmentName("Акустика");
            session.save(akus);

            Equipment web = new Equipment();
            web.setEquipmentName("Вебкамера");
            session.save(web);

            ResourceEquipmentId id1 = new ResourceEquipmentId();
            id1.setresourceName(dnipro.getResourcesName());
            id1.setequipmentName(doshka.getEquipmentName());
            ResourceEquipment re1 = new ResourceEquipment();
            re1.setid(id1);
            re1.setresourceName(dnipro);
            re1.setequipmentName(doshka);
            session.save(re1);  

            ResourceEquipmentId id2 = new ResourceEquipmentId();
            id2.setresourceName(dnipro.getResourcesName());
            id2.setequipmentName(ekran.getEquipmentName());
            ResourceEquipment re2 = new ResourceEquipment();
            re2.setid(id2);
            re2.setresourceName(dnipro);
            re2.setequipmentName(ekran);
            session.save(re2);  

            ResourceEquipmentId id3 = new ResourceEquipmentId();
            id3.setresourceName(tyasmn.getResourcesName());
            id3.setequipmentName(proektor.getEquipmentName());
            ResourceEquipment re3 = new ResourceEquipment();
            re3.setid(id3);
            re3.setresourceName(tyasmn);
            re3.setequipmentName(proektor);
            session.save(re3); 

            ResourceEquipmentId id4 = new ResourceEquipmentId();
            id4.setresourceName(tyasmn.getResourcesName());
            id4.setequipmentName(doshka.getEquipmentName());
            ResourceEquipment re4 = new ResourceEquipment();
            re4.setid(id4);
            re4.setresourceName(tyasmn);
            re4.setequipmentName(doshka);
            session.save(re4); 

            ResourceEquipmentId id5 = new ResourceEquipmentId();
            id5.setresourceName(tyasmn.getResourcesName());
            id5.setequipmentName(web.getEquipmentName());
            ResourceEquipment re5 = new ResourceEquipment();
            re5.setid(id5);
            re5.setresourceName(tyasmn);
            re5.setequipmentName(web);
            session.save(re5); 

            ResourceEquipmentId id6 = new ResourceEquipmentId();
            id6.setresourceName(tisha.getResourcesName());
            id6.setequipmentName(micro.getEquipmentName());
            ResourceEquipment re6 = new ResourceEquipment();
            re6.setid(id6);
            re6.setresourceName(tisha);
            re6.setequipmentName(micro);
            session.save(re6);
            
            ResourceEquipmentId id7 = new ResourceEquipmentId();
            id7.setresourceName(tisha.getResourcesName());
            id7.setequipmentName(buds.getEquipmentName());
            ResourceEquipment re7 = new ResourceEquipment();
            re7.setid(id7);
            re7.setresourceName(tisha);
            re7.setequipmentName(buds);
            session.save(re7);

            ResourceEquipmentId id8 = new ResourceEquipmentId();
            id8.setresourceName(podiya.getResourcesName());
            id8.setequipmentName(proektor.getEquipmentName());
            ResourceEquipment re8 = new ResourceEquipment();
            re8.setid(id8);
            re8.setresourceName(podiya);
            re8.setequipmentName(proektor);
            session.save(re8);

            ResourceEquipmentId id9 = new ResourceEquipmentId();
            id9.setresourceName(podiya.getResourcesName());
            id9.setequipmentName(akus.getEquipmentName());
            ResourceEquipment re9 = new ResourceEquipment();
            re9.setid(id9);
            re9.setresourceName(podiya);
            re9.setequipmentName(akus);
            session.save(re9);

            BookingId bookingId1 = new BookingId();
            bookingId1.setresidentName(orbita.getresidentName());
            bookingId1.setresourceName(dnipro.getResourcesName());
            bookingId1.setusageDate(LocalDate.parse("2026-09-02"));
            Booking booking1 = new Booking();
            booking1.setid(bookingId1);
            booking1.setresidentName(orbita);
            booking1.setresourceName(dnipro);
            booking1.setbookedHours(2);
            session.save(booking1);

            BookingId bookingId2 = new BookingId();
            bookingId2.setresidentName(orbita.getresidentName());
            bookingId2.setresourceName(dnipro.getResourcesName());
            bookingId2.setusageDate(LocalDate.parse("2026-09-03"));
            Booking booking2 = new Booking();
            booking2.setid(bookingId2);
            booking2.setresidentName(orbita);
            booking2.setresourceName(dnipro);
            booking2.setbookedHours(3);
            session.save(booking2);

            BookingId bookingId3 = new BookingId();
            bookingId3.setresidentName(orbita.getresidentName());
            bookingId3.setresourceName(tyasmn.getResourcesName());
            bookingId3.setusageDate(LocalDate.parse("2026-09-02"));
            Booking booking3 = new Booking();
            booking3.setid(bookingId3);
            booking3.setresidentName(orbita);
            booking3.setresourceName(tyasmn);
            booking3.setbookedHours(1);
            session.save(booking3);

            BookingId bookingId4 = new BookingId();
            bookingId4.setresidentName(kravets.getresidentName());
            bookingId4.setresourceName(dnipro.getResourcesName());
            bookingId4.setusageDate(LocalDate.parse("2026-09-02"));
            Booking booking4 = new Booking();
            booking4.setid(bookingId4);
            booking4.setresidentName(kravets);
            booking4.setresourceName(dnipro);
            booking4.setbookedHours(4);
            session.save(booking4);

            BookingId bookingId5 = new BookingId();
            bookingId5.setresidentName(kravets.getresidentName());
            bookingId5.setresourceName(tisha.getResourcesName());
            bookingId5.setusageDate(LocalDate.parse("2026-09-05"));
            Booking booking5 = new Booking();
            booking5.setid(bookingId5);
            booking5.setresidentName(kravets);
            booking5.setresourceName(tisha);
            booking5.setbookedHours(2);
            session.save(booking5);

            BookingId bookingId6 = new BookingId();
            bookingId6.setresidentName(vector.getresidentName());
            bookingId6.setresourceName(tyasmn.getResourcesName());
            bookingId6.setusageDate(LocalDate.parse("2026-09-06"));
            Booking booking6 = new Booking();
            booking6.setid(bookingId6);
            booking6.setresidentName(vector);
            booking6.setresourceName(tyasmn);
            booking6.setbookedHours(3);
            session.save(booking6);

            BookingId bookingId7 = new BookingId();
            bookingId7.setresidentName(vector.getresidentName());
            bookingId7.setresourceName(podiya.getResourcesName());
            bookingId7.setusageDate(LocalDate.parse("2026-09-07"));
            Booking booking7 = new Booking();
            booking7.setid(bookingId7);
            booking7.setresidentName(vector);
            booking7.setresourceName(podiya);
            booking7.setbookedHours(5);
            session.save(booking7);

            BookingId bookingId8 = new BookingId();
            bookingId8.setresidentName(moroz.getresidentName());
            bookingId8.setresourceName(tisha.getResourcesName());
            bookingId8.setusageDate(LocalDate.parse("2026-09-08"));
            Booking booking8 = new Booking();
            booking8.setid(bookingId8);
            booking8.setresidentName(moroz);
            booking8.setresourceName(tisha);
            booking8.setbookedHours(2);
            session.save(booking8);

            BookingId bookingId9 = new BookingId();
            bookingId9.setresidentName(moroz.getresidentName());
            bookingId9.setresourceName(dnipro.getResourcesName());
            bookingId9.setusageDate(LocalDate.parse("2026-09-09"));
            Booking booking9 = new Booking();
            booking9.setid(bookingId9);
            booking9.setresidentName(moroz);
            booking9.setresourceName(dnipro);
            booking9.setbookedHours(1);
            session.save(booking9);

            BookingId bookingId10 = new BookingId();
            bookingId10.setresidentName(liniya.getresidentName());
            bookingId10.setresourceName(podiya.getResourcesName());
            bookingId10.setusageDate(LocalDate.parse("2026-09-10"));
            Booking booking10 = new Booking();
            booking10.setid(bookingId10);
            booking10.setresidentName(liniya);
            booking10.setresourceName(podiya);
            booking10.setbookedHours(4);
            session.save(booking10);

            BookingId bookingId11 = new BookingId();
            bookingId11.setresidentName(liniya.getresidentName());
            bookingId11.setresourceName(tyasmn.getResourcesName());
            bookingId11.setusageDate(LocalDate.parse("2026-09-11"));
            Booking booking11 = new Booking();
            booking11.setid(bookingId11);
            booking11.setresidentName(liniya);
            booking11.setresourceName(tyasmn);
            booking11.setbookedHours(3);
            session.save(booking11 );

            BookingId bookingId12 = new BookingId();
            bookingId12.setresidentName(vector.getresidentName());
            bookingId12.setresourceName(tyasmn.getResourcesName());
            bookingId12.setusageDate(LocalDate.parse("2026-09-12"));
            Booking booking12 = new Booking();
            booking12.setid(bookingId12);
            booking12.setresidentName(vector);
            booking12.setresourceName(tyasmn);
            booking12.setbookedHours(2);
            session.save(booking12);

            // Підтвердження транзакції
            session.getTransaction().commit();
            System.out.println("Дані успішно збережено!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Друга транзакція: Виконання запиту
        try (Session session = factory.openSession()) {
            // Початок транзакції
            session.beginTransaction();

        //     // Виконання запиту
        String hql = "SELECT new com.coworking.ScheduleInfoDTO(" +
        "r.residentName, p.packageName, p.printHoursPerMonth, res.resourcesName, res.capacityName, b.id.usageDate, b.bookedHours, e.equipmentName) " +
        "FROM Booking b " +
        "JOIN b.residentName r " +
        "JOIN r.residentPackage p " +
        "JOIN b.resourceName res " +
        "JOIN ResourceEquipment re ON re.resourceName = res " +
        "JOIN re.equipmentName e";

            List<ScheduleInfoDTO> results = session.createQuery(hql, ScheduleInfoDTO.class).getResultList();

            for (ScheduleInfoDTO info : results) {
            System.out.println(info);
            }

            // Підтвердження транзакції
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            factory.close();
        }
    }
}