package ai.gradientlabs.client.model;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * What a workspace file is for.
 */
public enum FilePurpose {
    /**
     * A file that can be attached to a back-office test case.
     */
    TEST_CASE("test_case"),

    /**
     * An image with a title and a description. It must be a PNG, JPEG, GIF or WebP image.
     */
    AGENT_MEDIA("agent_media");

    private final String value;

    FilePurpose(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
