package ai.gradientlabs.client.request;

/**
 * Optional parameters for reading the latest voice call context for a phone number.
 */
public class ReadVoiceCallContextRequest {

    private final Integer lookbackSeconds;
    private final Boolean includeLargeFields;

    private ReadVoiceCallContextRequest(Builder builder) {
        this.lookbackSeconds = builder.lookbackSeconds;
        this.includeLargeFields = builder.includeLargeFields;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Integer getLookbackSeconds() {
        return lookbackSeconds;
    }

    public Boolean getIncludeLargeFields() {
        return includeLargeFields;
    }

    public static class Builder {
        private Integer lookbackSeconds;
        private Boolean includeLargeFields;

        private Builder() {
        }

        /**
         * Sets the time window, in seconds, to look back for recent call events. Defaults to 60
         * seconds, which is also used for zero or a negative value. A value from 1 to 4 is
         * rejected: the shortest window is 5 seconds.
         *
         * @param lookbackSeconds the lookback window in seconds
         * @return this builder
         */
        public Builder lookbackSeconds(Integer lookbackSeconds) {
            this.lookbackSeconds = lookbackSeconds;
            return this;
        }

        public Builder includeLargeFields(Boolean includeLargeFields) {
            this.includeLargeFields = includeLargeFields;
            return this;
        }

        public ReadVoiceCallContextRequest build() {
            return new ReadVoiceCallContextRequest(this);
        }
    }
}
