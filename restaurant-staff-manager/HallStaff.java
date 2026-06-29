public class HallStaff extends Staff {
    private int serviceAllowance;

    public HallStaff(String id, String name, int baseSalary, int serviceAllowance) {
        super(id, name, baseSalary);
        this.serviceAllowance = serviceAllowance;
    }

    @Override
    public String getRole() {
        return "Hall Staff";
    }

    @Override
    public int calculateSalary() {
        return baseSalary + serviceAllowance;
    }

    @Override
    public String getWorkReport() {
        return "接客、注文対応、レジを担当します。";
    }

}