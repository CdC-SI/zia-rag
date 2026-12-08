package zas.admin.zia.rag.config;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AIConfigTest {

    @Test
    void openAiBaseUrlAppendsV1OnlyWhenMissing() {
        assertThat(AIConfig.openAiBaseUrl("https://embedding.example")).isEqualTo("https://embedding.example/v1");
        assertThat(AIConfig.openAiBaseUrl("https://embedding.example/")).isEqualTo("https://embedding.example/v1");
        assertThat(AIConfig.openAiBaseUrl("https://embedding.example/v1")).isEqualTo("https://embedding.example/v1");
        assertThat(AIConfig.openAiBaseUrl("https://embedding.example/v1/")).isEqualTo("https://embedding.example/v1");
    }

    @Test
    void openAiBaseUrlKeepsBlankValues() {
        assertThat(AIConfig.openAiBaseUrl("")).isEmpty();
        assertThat(AIConfig.openAiBaseUrl(null)).isNull();
    }
}
