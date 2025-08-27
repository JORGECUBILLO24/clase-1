import models.Person;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Jorge", 18);
        System.out.println(person.showInfo());
    }
}
