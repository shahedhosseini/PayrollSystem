// کلاس والد: Employee
public abstract class Employee {
    protected String name;
    protected int id;
    protected double baseSalary;
    protected int leaveDaysUsed;
    protected int leaveDaysAllowed = 20;

    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    public abstract double calculateSalary();

    public boolean requestLeave(int days) {
        if (leaveDaysUsed + days > leaveDaysAllowed) {
            System.out.println("❌ درخواست مرخصی برای " + name + " رد شد (سقف مرخصی مجاز پر شده)");
            return false;
        } else {
            leaveDaysUsed += days;
            System.out.println("✅ درخواست مرخصی برای " + name + " تایید شد (" + days + " روز)");
            return true;
        }
    }

    public void displayInfo() {
        System.out.println("نام: " + name + " | آیدی: " + id + " | حقوق: " + calculateSalary());
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
