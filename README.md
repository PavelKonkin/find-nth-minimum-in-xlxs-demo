# Тестовый сервис для поиска N-ного минимума

## 1. Сборка проекта

**Требования:**
* Java (JDK 17)
* Apache Maven

Выполните в корне проекта:

```bash
mvn clean package
```

## 2. Запуск проекта
```bash
java -jar target/find-nth-minimum-in-xlxs-demo-1.0-SNAPSHOT.jar
```
## 3. Использование (Swagger)
   Откройте браузер и перейдите по адресу: http://localhost:8080/swagger-ui.html

Вы увидите единственный контроллер XLSX File Processor с методом GET /api/v1/xlsx/find-nth-min.

Нажмите "Try it out".

Важно: Создайте на диске, где запущен сервис, файл .xlsx. Например, C:/temp/data.xlsx (или /home/user/data.xlsx на MacOs/Linux).

Заполните первый столбец числами (например: 50, 10, 80, 20, 3).

Введите параметры:

filePath: C:/temp/data.xlsx (или ваш путь)

n: 2

Нажмите "Execute".

Ожидаемый результат: Для набора [50, 10, 80, 20, 3]:

Если n = 1, вернет 3.

Если n = 2, вернет 10.

Если n = 3, вернет 20.