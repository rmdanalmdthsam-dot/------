public class Patient extends Person {
    private String diagnosis;
    private String assignedDoctor;

    public Patient(int id, String name, int age, String phone, String diagnosis, String assignedDoctor) {
        super(id, name, age, phone);
        this.diagnosis = diagnosis;
        this.assignedDoctor = assignedDoctor;
    }

    public void showSymptoms() {
        System.out.println("Patient " + name + " is showing symptoms of " + diagnosis);
    }

    @Override
    public String getInfo() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Phone: " + phone + ", Diagnosis: " + diagnosis + ", Assigned Doctor: " + assignedDoctor;
    }
}
