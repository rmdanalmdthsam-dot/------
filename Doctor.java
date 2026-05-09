public class Doctor extends Person implements Staff {
    private String specialty;
    private double basicSalary;

    public Doctor(int id, String name, int age, String phone, String specialty, double basicSalary) {
        super(id, name, age, phone);
        this.specialty = specialty;
        this.basicSalary = basicSalary;
    }

    @Override
    public void doWork() {
        System.out.println("Dr. " + name + " is examining patients in " + specialty);
    }

    @Override
    public String getRole() {
        return "Doctor - " + specialty;
    }

    @Override
    public double calcSalary() {
        return basicSalary * 1.3;
    }

    @Override
    public String getInfo() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Phone: " + phone + ", Specialty: " + specialty + ", Salary: " + calcSalary();
    }
}
