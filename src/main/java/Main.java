public class Main {
    static void main(String[] args) {
        var emp = new Employee("Ivanov Ivan", "Engineer", "ivivan@mailbox.com", "892312312", 30000, 30);
        emp.employeeInfo();
        Employee[] persArray = new Employee[5];
        persArray[0] = new Employee("fghe Ivan", "qf", "ifgdmailbox.com", "89233752312", 3000, 80);
        persArray[1] = new Employee("hwhwrh", "qwe", "ifgdmailbox.com", "89233752312", 52340, 60);
        persArray[2] = new Employee("43f rhte", "2q54", "ifgdmailbox.com", "89233752312", 60, 50);
        persArray[3] = new Employee("245vv  3htyh", "236y4", "ifgdmailbox.com", "89233752312", 476230, 40);
        persArray[4] = new Employee("***** ** *n", "egekgh", "ifgdmailbox.com", "89233752312", 909900, 10);

        System.out.println("\nСотрудники старше 40 лет:");
        for (int i = 0; i < persArray.length; i++) {
            if (persArray[i].getAge() > 40) {  // Нужен геттер для age
                persArray[i].employeeInfo();
            }
        }
    }
}
