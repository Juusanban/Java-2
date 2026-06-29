public class PartTimeStaff extends Staff {
    private int hourlyWage;
    private int workHours;

    public PartTimeStaff(String id, String name, int hourlyWage, int workHours) {
        super(id, name, 0);
        this.hourlyWage = hourlyWage;
        this.workHours = workHours;
    }

    @Override
    public String getRole() {
        return "Part Time Staff";
    }

    @Override
    public int calculateSalary() {
        return hourlyWage * workHours;
    }

    @Override
    public String getWorkReport() {
        return "勤務時間内で調理補助、接客、清掃を担当します。";
    }

}