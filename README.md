# University Course Registration System

Консольное Java-приложение для регистрации студентов на курсы университета.
Проект по курсу SFT6207 (ООП), тема A2.

## Возможности
- Просмотр списка студентов и курсов
- Запись студента на курс с проверкой свободных мест
- Проверка лимита кредитов и повторной записи
- Просмотр записей по студенту
- Сохранение записей в файл `data/enrollments.txt`

## Структура проекта
- `model` — сущности (`Person`, `Student`, `Instructor`, `Course`, `Enrollment`)
- `repository` — хранение данных
- `service` — бизнес-логика (`RegistrationService`)
- `ui` — консольное меню
- `exception` — собственные исключения

## Как запустить
1. Установить JDK 17 или новее.
2. Склонировать репозиторий:
   `git clone https://github.com/zhpnel/university-course-registration.git`
3. Открыть проект в IntelliJ IDEA и запустить `src/Main.java`.



## Авторы
- Оразбекова Жанеля
- Саин Марал