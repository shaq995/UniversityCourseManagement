public class Main {
    public static void main(String[] args) {
        Professor aida = new Professor("Aida Omarova", "Computer Science");
        Professor dias = new Professor("Dias Aliyev", "Mathematics");

        Course oop = new Course("Object-Oriented Programming", 5, aida);
        Course calculus = new Course("Calculus 2", 4, dias);

        University university = new University("Astana IT University", "Astana");
        university.addCourse(oop);
        university.addCourse(calculus);

        System.out.println("UNIVERSITY COURSE MANAGEMENT SYSTEM");
        university.printCatalog();

        System.out.println();
        System.out.println("COMPARISONS");
        System.out.println("Do the professors work in the same department? "
                + aida.worksInSameDepartment(dias));
        System.out.println("Does " + oop.getTitle() + " have more credits than "
                + calculus.getTitle() + "? " + oop.hasMoreCreditsThan(calculus));

        System.out.println();
        System.out.println("COURSE UPDATE");
        int oldCredits = calculus.getCredits();
        calculus.setCredits(5);
        System.out.println(calculus.getTitle() + ": " + oldCredits + " -> "
                + calculus.getCredits() + " credits");
        System.out.println("Equal credits now? " + (oop.getCredits() == calculus.getCredits()));
        System.out.println("Updated total credits: " + university.getTotalCredits());
    }
}
