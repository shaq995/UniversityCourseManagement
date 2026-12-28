final class Text {
    private Text() {}

    static String required(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Text cannot be empty");
        }
        return value.strip();
    }
}
