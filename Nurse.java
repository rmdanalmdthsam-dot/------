public class Nurse extends Person implements Staff {
    private String ward;
    private double basicSalary;

    public Nurse(int id, String name, int age, String phone, String ward, double basicSalary) {
        super(id, name, age, phone);
        this.ward = ward;
        this.basicSalary = basicSalary;
    }

    @Override
    public void doWork() {
        System.out.println("Nurse " + name + " is caring for patients in " + ward);
    }

    @Override
    public String getRole() {
        return "Nurse - Ward: " + ward;
    }

    @Override
    public double calcSalary() {
        return basicSalary * 1.1;
    }

    @Override
    public String getInfo() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Phone: " + phone + ", Ward: " + ward + ", Salary: " + calcSalary();
    }
}
