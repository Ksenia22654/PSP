/*Создать массив объектов класса согласно заданию. Инициализацию
значений полей осуществить с помощью различных конструкторов. В классе
предусмотреть геттеры, метод, осуществляющий вывод на экран монитора
соответствующую информацию об объекте и перегруженные конструкторы.
Предусмотреть статические методы подсчёта данных (на основе
индивидуального задания). Главный класс с методом main должен
находиться в другом пакете.

13. Состав класса Person (индивидуум): фамилия, возраст, пол.
Подсчитать средний возраст и количество мужчин.

1. Что такое конструктор?
2. Чем конструктор отличается от метода?
3. Как создать массив объектов?
4. Для чего нужен оператор new?
5. Для чего используются пакеты?
6. Какие бывают конструкторы?
7. Как вызвать статистический метод?*/

package app;

import model.Person;

public class Main {
    public static void main(String[] args) {
        Person[] people = new Person[] {
                new Person(),
                new Person("Ivanova"),
                new Person("Petrov", 20),
                new Person("Sidorov", 22, "m"),
                new Person("Smirnov", 19, "f")
        };

        for (Person p : people) {
            p.printInfo();
        }

        double avg = Person.averageAge(people);
        int males = Person.countMales(people);

        System.out.println("Middle age: " + avg);
        System.out.println("Number of men: " + males);
    }
}
