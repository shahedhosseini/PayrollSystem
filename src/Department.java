import java.util.ArrayList;
import java.util.List;

// کلاس Department برای مدیریت کارمندان
public class Department {
    private String name;
    private List<Employee> employees;

    public Department(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void showAllEmployees() {
        System.out.println("👥 لیست کارمندان دپارتمان " + name + ":");
        for (Employee e : employees) {
            e.displayInfo();
        }
    }

    public Employee findEmployeeById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public Employee findEmployeeByName(String name) {
        for (Employee e : employees) {
            if (e.getName().equalsIgnoreCase(name)) return e;
        }
        return null;
    }
}
