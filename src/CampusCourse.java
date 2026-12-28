public final class CampusCourse extends Course {
    private final String room;

    public CampusCourse(String code, String title, int credits, Professor professor, String room) {
        super(code, title, credits, professor);
        this.room = Text.required(room);
    }

    @Override
    public String meetingPlace() {
        return "Room " + room;
    }
}
