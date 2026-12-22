package ai.gradientlabs.client.webhook.event;

import ai.gradientlabs.client.model.AttachmentType;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An image the agent sends with an {@code agent.message}.
 */
public class AgentMessageAttachment {

    @JsonProperty("type")
    private AttachmentType type;

    @JsonProperty("url")
    private String url;

    /**
     * Default constructor for Jackson.
     */
    public AgentMessageAttachment() {
    }

    /**
     * Returns the kind of attachment. Always {@link AttachmentType#IMAGE}.
     *
     * @return the type
     */
    public AttachmentType getType() {
        return type;
    }

    /**
     * Returns a fully qualified URL to download the image from.
     *
     * @return the url
     */
    public String getUrl() {
        return url;
    }

    @Override
    public String toString() {
        return "AgentMessageAttachment{" +
                "type=" + type +
                ", url='" + url + '\'' +
                '}';
    }
}
