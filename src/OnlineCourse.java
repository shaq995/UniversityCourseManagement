public final class OnlineCourse extends Course {
    private final String platform;

    public OnlineCourse(String code, String title, int credits, Professor professor, String platform) {
        super(code, title, credits, professor);
        this.platform = Text.required(platform);
    }

    @Override
    public String meetingPlace() {
        return "Online via " + platform;
    }
}
