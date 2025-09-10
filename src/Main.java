public class Main {
    public static void main(String[] args) {
        //Задание 1
        System.out.println("Задание 1");
        String firstName = "Ivanov";
        String middleName = "Ivan";
        String lastName = "Ivanovich";
        String fullName = firstName + " " + middleName + " " + lastName;
        System.out.println("Ф.И.О. сотрудника — " + fullName);
        //Задание 2
        System.out.println("Задание 2");
        System.out.println("Данные Ф.И.О. сотрудника для заполнения отчета — " + fullName.toUpperCase());
        //Задание 3
        System.out.println("Задание 3");
        firstName = firstName.replace("Ivanov", "Иванов");
        middleName = middleName.replace("Ivan", "Семён");
        lastName = lastName.replace("Ivanovich", "Семёнович");
        fullName = firstName + " " + middleName + " " + lastName;
        fullName = fullName.replace("ё", "е");
        System.out.println("Данные Ф.И.О. сотрудника — " + fullName);
    }
}