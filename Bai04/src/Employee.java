public class Employee {
    private String name;
    private MyDate birthday;

    public Employee(String name, MyDate birthday){
        this.name = name;
        this.birthday = birthday;

    }
    public Employee(Employee other){
        this.name = other.name;
        this.birthday = new MyDate(other.birthday);

    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MyDate getBirthday() {
        return birthday;
    }

    public void setBirthday(MyDate birthday) {
        this.birthday = birthday;
    }
    public void displayInfo() {
        System.out.println("Ten: " + name);
        System.out.println("Ngay sinh: " + birthday.toString());
    }

    public static void main(String[] args){
        MyDate date1 = new MyDate(1,2,2003);
        Employee emp1 = new Employee("Nguyen Canh Nguyen", date1);
        System.out.println("emp1:");
        emp1.displayInfo();
        Employee emp2 = new Employee(emp1);
        System.out.println("Sau khi copy:");
        System.out.println("emp2 (sao chép tu emp1):");
        emp2.displayInfo();
        System.out.println("Change emp1 birthday");
        emp1.getBirthday().setDay(2);
        emp1.getBirthday().setMonth(2);
        emp1.getBirthday().setYear(2008);
        System.out.println("emp1 after changing:");
        emp1.displayInfo();
        System.out.println("emp 2 sau khi emp1 change:");
        emp2.displayInfo();
    }
}