// Name: Augustina Wokpeh | Student ID: 22459212 | Question: 3
public class Intern extends Employee {
    public static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
