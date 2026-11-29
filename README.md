# Кроки для виконання
1. Встановіть локально PostgreSQL, Maven та Java.
1. Створіть базу даних coworking_db.
1. Вкажіть правильне значення властивості `hibernate.connection.password` у файлі "src\main\resources\hibernate.cfg.xml".
1. Зберіть програму за допомогою команди: `mvn clean install`.
1. Запустіть програму за допомогою команди: `mvn exec:java -D"exec.mainClass=com.coworking.MainApp"`.
1. Якщо термінал відображає знаки питання "?" замість українських символів, зконфігуруйте термінал на відображення шрифту в форматі UTF-8 виконавши команду `chcp 65001`.

# Результати виконання програми
```
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------------< com.coworking:coworking >-----------------------
[INFO] Building coworking-sample 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- exec:3.8.0:java (default-cli) @ coworking ---
Hibernate: 
    
    alter table booking 
       drop constraint FK4b4hou6fodwjxump44xca4ckp
Hibernate: 
    
    alter table booking 
       drop constraint FKem08xipgx8mtqd6x5sgnj1edw
Hibernate: 
    
    alter table residents 
       drop constraint FK8ccnpda7c0iu82b1s1ywv2lui
Hibernate: 
    
    alter table resource_equipment 
       drop constraint FKjy26lrog6kyhlbcya9865bxtm
Hibernate: 
    
    alter table resource_equipment 
       drop constraint FKrwl1o34e3htfg1i65htkjgb3o
Hibernate: 
    
    drop table if exists booking cascade
Hibernate: 
    
    drop table if exists equipment cascade
Hibernate: 
    
    drop table if exists packages cascade
Hibernate: 
    
    drop table if exists residents cascade
Hibernate: 
    
    drop table if exists resource_equipment cascade
Hibernate: 
    
    drop table if exists resources cascade
Hibernate: 
    
    create table booking (
       resident_name varchar(255) not null,
        resource_name varchar(255) not null,
        usage_date date not null,
        booked_hours int4,
        primary key (resident_name, resource_name, usage_date)
    )
Hibernate: 
    
    create table equipment (
       equipment_name varchar(255) not null,
        primary key (equipment_name)
    )
Hibernate: 
    
    create table packages (
       package_name varchar(255) not null,
        print_hours_per_month int4,
        primary key (package_name)
    )
Hibernate: 
    
    create table residents (
       resident_name varchar(255) not null,
        package_name varchar(255),
        primary key (resident_name)
    )
Hibernate: 
    
    create table resource_equipment (
       equipment_name varchar(255) not null,
        resource_name varchar(255) not null,
        primary key (equipment_name, resource_name)
    )
Hibernate: 
    
    create table resources (
       resource_name varchar(255) not null,
        capacity int4,
        primary key (resource_name)
    )
Hibernate: 
    
    alter table booking 
       add constraint FK4b4hou6fodwjxump44xca4ckp 
       foreign key (resident_name) 
       references residents
Hibernate: 
    
    alter table booking 
       add constraint FKem08xipgx8mtqd6x5sgnj1edw 
       foreign key (resource_name) 
       references resources
Hibernate: 
    
    alter table residents 
       add constraint FK8ccnpda7c0iu82b1s1ywv2lui 
       foreign key (package_name) 
       references packages
Hibernate: 
    
    alter table resource_equipment 
       add constraint FKjy26lrog6kyhlbcya9865bxtm 
       foreign key (equipment_name) 
       references equipment
Hibernate: 
    
    alter table resource_equipment 
       add constraint FKrwl1o34e3htfg1i65htkjgb3o 
       foreign key (resource_name) 
       references resources
Hibernate: 
    insert 
    into
        packages
        (print_hours_per_month, package_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        packages
        (print_hours_per_month, package_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        residents
        (package_name, resident_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        residents
        (package_name, resident_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        residents
        (package_name, resident_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        residents
        (package_name, resident_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        residents
        (package_name, resident_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resources
        (capacity, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resources
        (capacity, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resources
        (capacity, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resources
        (capacity, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        equipment
        (equipment_name) 
    values
        (?)
Hibernate: 
    insert 
    into
        equipment
        (equipment_name) 
    values
        (?)
Hibernate: 
    insert 
    into
        equipment
        (equipment_name) 
    values
        (?)
Hibernate: 
    insert 
    into
        equipment
        (equipment_name) 
    values
        (?)
Hibernate: 
    insert 
    into
        equipment
        (equipment_name) 
    values
        (?)
Hibernate: 
    insert 
    into
        equipment
        (equipment_name) 
    values
        (?)
Hibernate: 
    insert 
    into
        equipment
        (equipment_name) 
    values
        (?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        resource_equipment
        (equipment_name, resource_name) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (booked_hours, resident_name, resource_name, usage_date) 
    values
        (?, ?, ?, ?)
Дані успішно збережено!
Hibernate: 
    select
        residentna1_.resident_name as col_0_0_,
        residentpa2_.package_name as col_1_0_,
        residentpa2_.print_hours_per_month as col_2_0_,
        resources3_.resource_name as col_3_0_,
        resources3_.capacity as col_4_0_,
        booking0_.usage_date as col_5_0_,
        booking0_.booked_hours as col_6_0_,
        equipment5_.equipment_name as col_7_0_ 
    from
        booking booking0_ 
    inner join
        residents residentna1_ 
            on booking0_.resident_name=residentna1_.resident_name 
    inner join
        packages residentpa2_ 
            on residentna1_.package_name=residentpa2_.package_name 
    inner join
        resources resources3_ 
            on booking0_.resource_name=resources3_.resource_name 
    inner join
        resource_equipment resourceeq4_ 
            on (
                resourceeq4_.resource_name=resources3_.resource_name
            ) 
    inner join
        equipment equipment5_ 
            on resourceeq4_.equipment_name=equipment5_.equipment_name
Команда Вектор | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-12 | 2 | Вебкамера
Студія Лінія | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-11 | 3 | Вебкамера
Команда Вектор | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-06 | 3 | Вебкамера
Команда Орбіта | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-02 | 1 | Вебкамера
Студія Лінія | Командний | 5 | Зала Події | 20 | 2026-09-10 | 4 | Акустика
Команда Вектор | Командний | 5 | Зала Події | 20 | 2026-09-07 | 5 | Акустика
Команда Вектор | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-12 | 2 | Проєктор
Студія Лінія | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-11 | 3 | Проєктор
Команда Вектор | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-06 | 3 | Проєктор
Команда Орбіта | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-02 | 1 | Проєктор
Студія Лінія | Командний | 5 | Зала Події | 20 | 2026-09-10 | 4 | Проєктор
Команда Вектор | Командний | 5 | Зала Події | 20 | 2026-09-07 | 5 | Проєктор
Команда Орбіта | Командний | 5 | Переговорна Дніпро | 6 | 2026-09-03 | 3 | Екран
Команда Орбіта | Командний | 5 | Переговорна Дніпро | 6 | 2026-09-02 | 2 | Екран
Команда Орбіта | Командний | 5 | Переговорна Дніпро | 6 | 2026-09-03 | 3 | Дошка
Команда Орбіта | Командний | 5 | Переговорна Дніпро | 6 | 2026-09-02 | 2 | Дошка
Команда Вектор | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-12 | 2 | Дошка
Студія Лінія | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-11 | 3 | Дошка
Команда Вектор | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-06 | 3 | Дошка
Команда Орбіта | Командний | 5 | Переговорна Тясмин | 10 | 2026-09-02 | 1 | Дошка
ФОП Мороз | Індивідуальний | 2 | Кабіна Тиша | 1 | 2026-09-08 | 2 | Навушники
ФОП Кравець | Індивідуальний | 2 | Кабіна Тиша | 1 | 2026-09-05 | 2 | Навушники
ФОП Мороз | Індивідуальний | 2 | Кабіна Тиша | 1 | 2026-09-08 | 2 | Мікрофон
ФОП Кравець | Індивідуальний | 2 | Кабіна Тиша | 1 | 2026-09-05 | 2 | Мікрофон
ФОП Мороз | Індивідуальний | 2 | Переговорна Дніпро | 6 | 2026-09-09 | 1 | Екран
ФОП Кравець | Індивідуальний | 2 | Переговорна Дніпро | 6 | 2026-09-02 | 4 | Екран
ФОП Мороз | Індивідуальний | 2 | Переговорна Дніпро | 6 | 2026-09-09 | 1 | Дошка
ФОП Кравець | Індивідуальний | 2 | Переговорна Дніпро | 6 | 2026-09-02 | 4 | Дошка
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  1.494 s
[INFO] Finished at: 2026-11-30T01:53:26+02:00
[INFO] ------------------------------------------------------------------------
```