import java.util.List;

public class Main {
    private static void printResults(String heading, List<Course> results) {
        System.out.println("\n" + heading);
        for (Course course : results) {
            System.out.println("  " + course);
        }
    }

    public static void main(String[] args) {
        Professor aida = new Professor("P01", "Aida Omarova", "Computer Science");
        Professor dias = new Professor("P02", "Dias Aliyev", "Mathematics");

        Course oop = new CampusCourse("CS201", "Object-Oriented Programming", 5, aida, "C1.204");
        Course calculus = new OnlineCourse("MA102", "Calculus 2", 4, dias, "Teams");
        Course web = new OnlineCourse("CS210", "Web Programming", 3, aida, "Zoom");
        Course algebra = new CampusCourse("MA101", "Linear Algebra", 5, dias, "C1.108");

        University university = new University("Astana IT University", "Astana");
        university.addCourse(oop);
        university.addCourse(calculus);
        university.addCourse(web);
        university.addCourse(algebra);

        System.out.println("UNIVERSITY COURSE MANAGEMENT SYSTEM");
        university.printCatalog();

        System.out.println("\nLOOKUP BY CODE");
        university.findByCode("ma102").ifPresent(System.out::println);
        printResults("TITLES CONTAINING 'programming'", university.searchByTitle("programming"));
        printResults("COMPUTER SCIENCE COURSES", university.filterByDepartment("Computer Science"));
        printResults("HIGHEST CREDITS FIRST", university.sortByCredits());

        System.out.println("\nDUPLICATE CHECK");
        Course duplicate = new OnlineCourse("cs201", oop.getTitle(), 5, aida, "Teams");
        System.out.println("Same course code? " + oop.equals(duplicate));
        System.out.println("Same hash code? " + (oop.hashCode() == duplicate.hashCode()));
        System.out.println("Duplicate added? " + university.addCourse(duplicate));
        System.out.println("Courses in catalog: " + university.getCourseCount());

        System.out.println("\nCOURSE UPDATE");
        System.out.println("OOP has more credits than Calculus 2? " + oop.hasMoreCreditsThan(calculus));
        calculus.setCredits(5);
        System.out.println("Calculus 2 now has " + calculus.getCredits() + " credits.");
        System.out.println("Updated total credits: " + university.getTotalCredits());
    }
}
