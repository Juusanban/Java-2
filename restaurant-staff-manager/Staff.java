public abstract class Staff implements WorkReportable {
    private String id;
    private String name;
    protected int baseSalary;

    public Staff(String id, String name, int baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBaseSalary() {
        return baseSalary;
    }

    public abstract String getRole();

    public abstract int calculateSalary();

    public void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Role: " + getRole());
        System.out.println("Salary: " + calculateSalary() + " yen");
        System.out.println();
    }

    @Override
    public String toString() {
        return id + " / " + name + " / " + getRole();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Staff)) {
            return false;
        }

        Staff other = (Staff) obj;
        return this.id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

}

interface WorkReportable {
    String getWorkReport();
}