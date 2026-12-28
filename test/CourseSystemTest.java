public class CourseSystemTest {
    private static int checks = 0;

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
        checks++;
    }

    public static void main(String[] args) {
        University school = new University("Test University", "Astana");
        Professor first = new Professor("P1", "Anna", "Math");
        Professor second = new Professor("P2", "David", "IT");
        Course math = new CampusCourse("M1", "Algebra", 3, first, "101");
        Course coding = new OnlineCourse("C1", "Java", 5, second, "Teams");

        check(school.getTotalCredits() == 0, "Empty catalog");
        check(!first.worksInSameDepartment(second), "Different departments");
        second.setDepartment("MATH");
        check(first.worksInSameDepartment(second), "Ignore letter case");
        check(coding.hasMoreCreditsThan(math), "Higher credit count");
        check(!math.hasMoreCreditsThan(coding), "Lower credit count");

        school.addCourse(math);
        school.addCourse(coding);
        school.addCourse(math);
        check(school.getCourseCount() == 2, "Same object added twice");
        check(school.getTotalCredits() == 8, "Initial sum");
        math.setCredits(5);
        check(!coding.hasMoreCreditsThan(math), "Equal credits");
        check(school.getTotalCredits() == 10, "Recalculated sum");
        math.setProfessor(second);
        check(math.getProfessor() == second, "Professor reassignment");

        try {
            math.setCredits(0);
            throw new AssertionError("Zero credits accepted");
        } catch (IllegalArgumentException expected) {
            check(math.getCredits() == 5, "Invalid update preserves credits");
        }
        try {
            new CampusCourse("M2", "Invalid", -1, first, "102");
            throw new AssertionError("Negative credits accepted");
        } catch (IllegalArgumentException expected) {
            checks++;
        }
        System.out.println(checks + " checks passed.");
    }
}
