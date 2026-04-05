import ru.aston.training.step1.module2.*;

import java.util.Comparator;
import java.util.List;


void main() {
    final String filepath = "students.json";
    StudentJsonFIO studentJsonFIO = new StudentJsonFIO(filepath);
    List<Student> students = studentJsonFIO.loadStudents();

    if (students != null && !students.isEmpty()) {
        System.out.println(
                students.stream()
                        .peek(System.out::println) // Вывод полной информации о студентах
                        .map(Student::books)     // Получить список книг для каждого студента
                        .flatMap(Collection::stream) // Получить все книги
                        .sorted(Comparator.comparingInt(Book::pageCount)) // Сортировка по количеству страниц
                        .distinct() // Убрать дубликаты
                        .filter(book -> book.year() > 2000) // Фильтрация книг, выпущенных после 2000 года
                        .limit(3) // Ограничить 3 книгами
                        .map(Book::year) // Получить их годы выпуска
                        .findFirst() // Метод короткого замыкания (Optional)
                        .map(year -> "Найденный год: " + year) // Если значение есть
                        .orElse("Подходящая книга отсутствует") // Если стрим пуст
        );
    }
}
