public class Course {
    private String title;
    private int credits;
    private Professor professor;

    public Course(String title, int credits, Professor professor) {
        this.title = title;
        setCredits(credits);
        this.professor = professor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredits() {
        return credits;
    }

    public final void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be positive");
        }
        this.credits = credits;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public boolean hasMoreCreditsThan(Course other) {
        return credits > other.credits;
    }

    @Override
    public String toString() {
        return title + " | " + credits + (credits == 1 ? " credit" : " credits")
                + " | " + professor;
    }
}
