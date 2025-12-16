package narxoz;

public class Student {
    // Поля
    private String name;
    private int age;
    private String major;

    // Конструктор
    public Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }

    public Student(){}

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age=age;
    }

    // Метод
     void displayInfo() {
        System.out.println("Аты: " + name);
        System.out.println("Жасы: " + age);
        System.out.println("Мамандығы: " + major);
        System.out.println("------------------------");
    }
}
