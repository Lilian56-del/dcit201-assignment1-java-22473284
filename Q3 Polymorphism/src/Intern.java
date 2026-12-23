//Student Name: Lilian Ampomah Dwamena
//Student ID: 22473284
//Question num3: Polymorphism

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
