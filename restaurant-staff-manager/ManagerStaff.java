public class ManagerStaff extends Staff {
    private int managementAllowance;

    public ManagerStaff(String id, String name, int baseSalary, int managementAllowance) {
        super(id, name, baseSalary);
        this.managementAllowance = managementAllowance;
    }

    @Override
    public String getRole() {
        return "Manager Staff";
    }

    @Override
    public int calculateSalary() {
        return baseSalary + managementAllowance;
    }

    @Override
    public String getWorkReport() {
        return "シフト管理、スタッフ教育、売上確認を担当します。";
    }
}