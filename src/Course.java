import java.util.Locale;
import java.util.Objects;

public abstract class Course {
    private final String code;
    private final String title;
    private int credits;
    private Professor professor;

    protected Course(String code, String title, int credits, Professor professor) {
        this.code = Text.required(code).toUpperCase(Locale.ROOT);
        this.title = Text.required(title);
        setCredits(credits);
        setProfessor(professor);
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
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

    public final void setProfessor(Professor professor) {
        this.professor = Objects.requireNonNull(professor, "Professor is required");
    }

    public boolean hasMoreCreditsThan(Course other) {
        return credits > other.credits;
    }

    public abstract String meetingPlace();

    // One catalog entry per code, even if the instructor or delivery mode changes.
    @Override
    public final boolean equals(Object obj) {
        return obj instanceof Course other && code.equals(other.code);
    }

    @Override
    public final int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        return code + " " + title + " | " + credits + (credits == 1 ? " credit" : " credits")
                + " | " + professor + " | " + meetingPlace();
    }
}
