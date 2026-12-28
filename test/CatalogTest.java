import java.util.HashSet;
import java.util.List;

public class CatalogTest {
    private static int checks;

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
        checks++;
    }

    public static void main(String[] args) {
        University school = new University("Example University", "Astana");
        Professor anna = new Professor("P1", "Anna", "Math");
        Professor david = new Professor("P2", "David", "IT");
        Course algebra = new CampusCourse(" m1 ", "Algebra", 3, anna, "101");
        Course java = new OnlineCourse("C1", "Java", 5, david, "Teams");
        Course algorithms = new OnlineCourse("C2", "Algorithms", 5, david, "Zoom");
        Course otherJava = new CampusCourse("C3", "Java", 5, david, "102");

        check(school.findByCode("M1").isEmpty(), "Missing code");
        check(school.sortByCredits().isEmpty(), "Empty sort");
        school.addCourse(algebra);
        school.addCourse(otherJava);
        school.addCourse(java);
        school.addCourse(algorithms);
        check(school.getCourseCount() == 4, "Different codes can share a title");
        check(school.findByCode(" m1 ").orElseThrow() == algebra, "Normalized code");
        check(school.searchByTitle(" ALg ").equals(List.of(algebra, algorithms)), "Partial title");
        check(school.searchByTitle("history").isEmpty(), "Missing title");
        check(school.filterByDepartment("it").equals(List.of(otherJava, java, algorithms)),
                "Case-insensitive department");
        check(school.filterByDepartment("Arts").isEmpty(), "No matching department");
        check(school.sortByCredits().equals(List.of(algorithms, java, otherJava, algebra)),
                "Credits descending, then title and code ascending");
        check(school.searchByTitle("java").equals(List.of(otherJava, java)), "Sort preserves order");
        try {
            school.sortByCredits().clear();
            throw new AssertionError("Result list can be changed");
        } catch (UnsupportedOperationException expected) {
            check(school.getCourseCount() == 4, "Catalog protected");
        }

        check(algebra.toString().endsWith("Room 101"), "Campus meeting place");
        check(java.toString().endsWith("Online via Teams"), "Online meeting place");
        Course duplicate = new OnlineCourse("M1", "Algebra", 4, david, "Zoom");
        check(algebra.equals(duplicate) && duplicate.equals(algebra), "Shared code across formats");
        check(algebra.hashCode() == duplicate.hashCode(), "Course hash");
        check(!school.addCourse(duplicate) && school.getTotalCredits() == 18, "Duplicate rejected");
        check(!java.equals(otherJava) && !java.equals(null), "Course inequality");

        HashSet<Course> enrolled = new HashSet<>();
        enrolled.add(algebra);
        algebra.setCredits(6);
        algebra.setProfessor(david);
        check(enrolled.contains(duplicate), "Stable hash after updates");
        check(school.sortByCredits().get(0) == algebra, "Sort uses new credits");
        check(school.filterByDepartment("Math").isEmpty(), "Filter uses new professor");

        Professor transferred = new Professor("P1", "Anna", "IT");
        check(anna.equals(transferred) && anna.hashCode() == transferred.hashCode(), "Staff ID");
        check(!anna.equals(david), "Different staff");
        University empty = new University("Example University", "Astana");
        check(school.equals(empty) && school.hashCode() == empty.hashCode(), "Catalog excluded");
        check(!school.equals(new University("Example University", "Almaty")), "Different cities");
        try {
            new OnlineCourse(" ", "Java", 2, david, "Zoom");
            throw new AssertionError("Blank code accepted");
        } catch (IllegalArgumentException expected) {
            checks++;
        }
        System.out.println(checks + " catalog checks passed.");
    }
}
