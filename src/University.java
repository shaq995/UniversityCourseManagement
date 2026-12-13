import java.util.ArrayList;

public class University {
    private String name;
    private String city;
    private final ArrayList<Course> courses = new ArrayList<>();

    public University(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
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

    public void printCatalog() {
        System.out.println(this);
        for (Course course : courses) {
            System.out.println("  " + course);
        }
        System.out.println("Total credits: " + getTotalCredits());
    }

    @Override
    public String toString() {
        return name + " (" + city + ")";
    }
}
