public class KitchenStaff extends Staff {
    private int skillAllowance;

    public KitchenStaff(String id, String name, int baseSalary, int skillAllowance) {
        super(id, name, baseSalary);
        this.skillAllowance = skillAllowance;
    }

    @Override
    public String getRole() {
        return "Kitchen Staff";
    }

    @Override
    public int calculateSalary() {
        return baseSalary + skillAllowance;
    }

    @Override
    public String getWorkReport() {
        return "仕込み、調理、片付けを担当します。";
    }
}