package at.technikum.evcharging;

final class RequiredText {
    private RequiredText() {
    }

    static String clean(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value.strip();
    }
}
