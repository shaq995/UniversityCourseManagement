import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

public final class University {
    private final String name;
    private final String city;
    private final List<Course> courses = new ArrayList<>();

    public University(String name, String city) {
        this.name = Text.required(name);
        this.city = Text.required(city);
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public boolean addCourse(Course course) {
        Objects.requireNonNull(course, "Course is required");
        if (courses.contains(course)) {
            return false;
        }
        return courses.add(course);
    }

    public int getCourseCount() {
        return courses.size();
    }

    public int getTotalCredits() {
        int total = 0;
        for (Course course : courses) {
            total += course.getCredits();
        }
        return total;
    }

    public Optional<Course> findByCode(String code) {
        String key = Text.required(code).toUpperCase(Locale.ROOT);
        return courses.stream()
                .filter(course -> course.getCode().equals(key))
                .findFirst();
    }

    public List<Course> searchByTitle(String keyword) {
        String query = Text.required(keyword).toLowerCase(Locale.ROOT);
        return courses.stream()
                .filter(course -> course.getTitle().toLowerCase(Locale.ROOT).contains(query))
                .toList();
    }

    public List<Course> filterByDepartment(String department) {
        String target = Text.required(department);
        return courses.stream()
                .filter(course -> course.getProfessor().getDepartment().equalsIgnoreCase(target))
                .toList();
    }

    public List<Course> sortByCredits() {
        // Ties are resolved by title, then by unique course code.
        return courses.stream()
                .sorted(Comparator.comparingInt(Course::getCredits).reversed()
                        .thenComparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(Course::getCode))
                .toList();
    }

    public void printCatalog() {
        System.out.println(this);
        for (Course course : courses) {
            System.out.println("  " + course);
        }
        System.out.println("Total credits: " + getTotalCredits());
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof University other
                && name.equals(other.name) && city.equals(other.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, city);
    }

    @Override
    public String toString() {
        return name + " (" + city + ")";
    }
}
