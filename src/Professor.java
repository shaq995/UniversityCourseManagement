public final class Professor {
    private final String staffId;
    private final String name;
    private String department;

    public Professor(String staffId, String name, String department) {
        this.staffId = Text.required(staffId);
        this.name = Text.required(name);
        setDepartment(department);
    }

    public String getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = Text.required(department);
    }

    public boolean worksInSameDepartment(Professor other) {
        return department.equalsIgnoreCase(other.department);
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Professor other && staffId.equals(other.staffId);
    }

    @Override
    public int hashCode() {
        return staffId.hashCode();
    }

    @Override
    public String toString() {
        return name + " (" + department + ")";
    }
}
