package model;

public class Person {
    private final String lastName;
    private final int age;
    private final String gender;

    public Person() {
        this("Uknown", 0, "Uknown");
    }

    public Person(String lastName) {
        this(lastName, 0, "Uknown");
    }

    public Person(String lastName, int age) {
        this(lastName, age, "Uknown");
    }

    public Person(String lastName, int age, String gender) {
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public void printInfo() {
        System.out.println("Last name: " + lastName + ", Age: " + age + ", Sex: " + gender);
    }

    public static double averageAge(Person[] people) {
        if (people == null || people.length == 0) {
            return 0.0;
        }

        int sum = 0;
        int count = 0;
        for (Person p : people) {
            if (p == null) {
                continue;
            }
            sum += p.age;
            count++;
        }

        if (count == 0) {
            return 0.0;
        }
        return (double) sum / count;
    }

    public static int countMales(Person[] people) {
        if (people == null || people.length == 0) {
            return 0;
        }

        int males = 0;
        for (Person p : people) {
            if (p == null || p.gender == null) {
                continue;
            }

            String g = p.gender.trim();
            if (g.equalsIgnoreCase("m") || g.equalsIgnoreCase("male") || g.equalsIgnoreCase("female") || g.equalsIgnoreCase("male")) {
                males++;
            }
        }
        return males;
    }
}
