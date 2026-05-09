// ===== Main: تشغيل النظام =====
public class Main {
    public static void main(String[] args) {
 
        System.out.println("========================================");
        System.out.println("     🏥  Hospital Management System     ");
        System.out.println("========================================\n");
 
        // إنشاء موظفين
        Doctor d1 = new Doctor(101, "Ahmed Ali",     45, "0501234567", "Cardiology", 15000);
        Doctor d2 = new Doctor(102, "Sara Mohamed",  38, "0509876543", "Pediatrics", 14000);
        Nurse  n1 = new Nurse (201, "Fatima Hassan", 30, "0551112233", "ICU",        7000);
        Nurse  n2 = new Nurse (202, "Omar Khalid",   27, "0554445566", "Emergency",  6500);
 
        // إنشاء مرضى
        Patient p1 = new Patient(301, "Khalid Saad",  60, "0561234567", "Heart Failure", "Ahmed Ali");
        Patient p2 = new Patient(302, "Layla Nasser", 5,  "0567654321", "Flu",           "Sara Mohamed");
 
        // ---- عرض معلومات الكل ----
        System.out.println("--- Staff Info ---");
        System.out.println(d1.getInfo());
        System.out.println(d2.getInfo());
        System.out.println(n1.getInfo());
        System.out.println(n2.getInfo());
 
        System.out.println("\n--- Patient Info ---");
        System.out.println(p1.getInfo());
        System.out.println(p2.getInfo());
 
        // ---- تشغيل العمل ----
        System.out.println("\n--- Work Log ---");
        d1.doWork();
        d2.doWork();
        n1.doWork();
        n2.doWork();
 
        // ---- الرواتب ----
        System.out.println("\n--- Salaries ---");
        Staff[] staff = {d1, d2, n1, n2};
        for (Staff s : staff) {
            System.out.printf("%-20s | Role: %-25s | Salary: %.2f%n",
                ((Person) s).getName(), s.getRole(), s.calcSalary());
        }
 
        System.out.println("\n========================================");
        System.out.println("             System Ready ✅             ");
        System.out.println("========================================");
    }
}
 