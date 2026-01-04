import models.*;

import java.util.ArrayList;
import java.util.Collections;

public class MyApplication {

    public static void main(String[] args) {

        ArrayList<Person> list = new ArrayList<>();

        list.add(new Student("Inna", "Askarova", 3.45));
        list.add(new Student("Marlen", "Zholdaspayev", 2.45));
        list.add(new Student("Mirlan", "Khasenov", 3.12));
        list.add(new Student("Sabina", "Rakisheva", 1.67));
        list.add(new Student("Esbol", "Rokeev", 4.0));
        list.add(new Student("Aisa", "Zhakupova", 2.99));

        list.add(new Employee("John", "Lennon", "Singer", 27045.78));
        list.add(new Employee("George", "Harrison", "Guitarist", 50000.00));

        Collections.sort(list);

        printData(list);
    }

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf(
                    "%s earns %.2f tenge%n",
                    p.toString(),
                    p.getPaymentAmount()
            );
        }
    }
}
