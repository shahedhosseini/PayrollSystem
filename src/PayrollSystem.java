import java.util.Scanner;

public class PayrollSystem {
    public static void main(String[] args) {
        Department it = new Department("IT");

        // افزودن کارمندان نمونه
        it.addEmployee(new FullTimeEmployee("علی رضایی", 101, 12000000));
        it.addEmployee(new PartTimeEmployee("سارا احمدی", 102, 150000, 40));
        it.addEmployee(new PartTimeEmployee("مهدی نوری", 103, 200000, 25));

        // نمایش اطلاعات همه کارمندان
        it.showAllEmployees();

        // تست درخواست مرخصی
        Employee e1 = it.findEmployeeById(101);
        if (e1 != null) e1.requestLeave(10);

        // جستجوی کارمند بر اساس نام
        Scanner sc = new Scanner(System.in);
        System.out.print("\n🔍 نام کارمند مورد نظر را وارد کنید: ");
        String searchName = sc.nextLine();

        Employee found = it.findEmployeeByName(searchName);
        if (found != null) {
            System.out.println("✅ کارمند پیدا شد:");
            found.displayInfo();
        } else {
            System.out.println("❌ کارمند با این نام پیدا نشد.");
        }

        sc.close();
    }
}
