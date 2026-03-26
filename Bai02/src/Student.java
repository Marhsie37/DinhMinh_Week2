public class Student{
    private String id;
    private String name;
    private String email;
    private double gpa;

    public Student(){
        this.id = "";
        this.name = "";
        this.email = "";
        this.gpa = 0.0;
    }

    public Student(String id, String name){
        this.id = id;
        this.name = name;
        this.email = "";
        this.gpa = 0.0;
    }

    public Student(Student other){
        this.id = other.id;
        this.name = other.name;
        this.email = other.email;
        this.gpa = other.gpa;
    }
    public String getId(){
        return id;
    }

    public void setId(String id){
        this.id = id;

    }
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa){
        if ( gpa >= 0.0 && gpa <= 4.0 ){
            this.gpa = gpa;
        }
        else{
            System.out.println("Error: GPA should be ranging from 0.0 to 4.0. Keeping initial value: " + this.gpa);
        }
    }
    public void displayInfo() {
        System.out.println("Ma SV: " + id);
        System.out.println("Ten: " + name);
        System.out.println("Email: " + email);
        System.out.println("GPA: " + gpa);
    }

    public static void main(String[] args){
        Student sv1 = new Student();
        sv1.setId("SV001");
        sv1.setName("Nguyen Binh Khiem");
        sv1.setEmail("binhkhiem12@gmail.com");
        sv1.setGpa(3.5);
        sv1.displayInfo();

        Student sv2 = new Student("SV002", "Tran Nguyen Khanh");
        sv2.setEmail("nguyenkhanh31@gmail.com");
        sv2.setGpa(3.8);
        sv2.displayInfo();

        Student sv3 = new Student(sv2);
        sv3.setId("SV003");
        sv3.setName("Le Van Cuong");
        sv3.displayInfo();

        System.out.println("Test voi gpa am: -1.5");
        sv1.setGpa(-1.5); 
        System.out.println("Test voi gpa tren 4: 5");
        sv1.setGpa(5.0);
        System.out.println("GPA: " + sv1.getGpa());
        System.out.println("Test voi gpa hop le");
        sv1.setGpa(3.9);
        System.out.println("Valid GPA: " + sv1.getGpa());

    }
}