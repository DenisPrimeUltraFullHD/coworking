package com.college;

import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.nio.charset.StandardCharsets;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Додаток для редагування бази даних розкладу коледжу.
 * 
 * @SpringBootApplication - анотація для позначення головного класу Spring Boot додатку.
 * 
 * Клас реалізує CommandLineRunner для виконання коду після запуску додатку.
 * 
 * Методи:
 * - main(String[] args): запускає додаток Spring Boot.
 * - run(String... args): метод, що виконується після запуску додатку. Виводить меню для користувача.
 * - addCoworkingFromCsv(): додає розклад з CSV-файлу до бази даних.
 * - viewAllCoworkings(): виводить всі розклади з бази даних.
 * - dropAllCoworkings(): видаляє всі розклади з бази даних.
 * 
 * Поля:
 * - coworkingApplicationRepository: репозиторій для роботи з розкладами.
 * 
 * Використовує:
 * - Scanner для зчитування вводу користувача.
 * - CSVReader для зчитування даних з CSV-файлу.
 * - Coworking для представлення документу розкладу.
 * - CoworkingRepository для взаємодії з базою даних.
 */
@SpringBootApplication
public class CoworkingApplication implements CommandLineRunner {

    @Autowired
    private CoworkingRepository coworkingRepository;

    public static void main(String[] args) {
        SpringApplication.run(CoworkingApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Додати інформацію з CSV-файлу");
            System.out.println("2. Подивитись бронювання");
            System.out.println("3. Видалити iнформацію про бронювання");
            System.out.println("4. Вихід");
            System.out.print("Введіть номер команди (1-4): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addCoworkingFromCsv();
                    break;
                case 2:
                    viewAllCoworkings();
                    break;
                case 3:
                    dropAllCoworkings();
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Номер команди некоректний. Спробуй ще.");
            }
        }
    }

    private void addCoworkingFromCsv() {
        try (CSVReader reader = new CSVReader(new InputStreamReader(getClass().getClassLoader().getResourceAsStream("coworking.csv"),
        StandardCharsets.UTF_8))) {
            List<String[]> records = reader.readAll();
            
            records.remove(0); // Видалити перший рядок з назвами стовпців

            List<Coworking> coworkingApplicationList = new ArrayList<>();
            for (String[] record : records) {
                Coworking coworkingApplication = new Coworking(
                    record[0], // studentFirstName
                    record[1], // studentLastName
                    record[2], // teacherFirstName
                    record[3], // teacherLastName
                    record[4], // courseName
                    record[5], // departmentName
                    record[6], // roomNumber
                    record[7] // semeste
                );

                coworkingApplicationList.add(coworkingApplication);
            }
            
            coworkingRepository.saveAll(coworkingApplicationList);
            System.out.println(coworkingApplicationList.size() + " документів з рядками з розкладу завантажено з CSV.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Не вдалось завантажити рядок розкладу з CSV.");
        }
    }

    private void viewAllCoworkings() {
        List<Coworking> coworkingApplications = coworkingRepository.findAll();
        if (coworkingApplications.isEmpty()) {
            System.out.println("Документи з рядками розкладу не знайдено.");
        } else {
            System.out.println("Знайдено " + coworkingApplications.size() + " документів розкладу:");
            coworkingApplications.forEach(System.out::println);
        }
    }

    private void dropAllCoworkings() {
        coworkingRepository.deleteAll();
        System.out.println("Розклад видалено.");
    }
}