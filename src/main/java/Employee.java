public class Employee {
    private String name;
    private String post;
    private String email;
    private String phone;
    private int salary;
    private int age;


    public Employee(String name, String post, String email, String phone, int salary, int age) {
        this.name = name;
        this.post = post;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
        this.age = age;
    }
    public void employeeInfo() {
        var emp = new Employee("Ivanov Ivan", "Engineer", "ivivan@mailbox.com", "892312312", 30000, 30);
        System.out.println("1) " + name);
        System.out.println("2) " + post);
        System.out.println("3) " + email);
        System.out.println("4) " + phone);
        System.out.println("5) " + salary);
        System.out.println("6) " + age);

    }

    public int getAge() {
        return age;
    }
}

