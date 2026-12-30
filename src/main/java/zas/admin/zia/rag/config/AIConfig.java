package zas.admin.zia.rag.config;

import org.springframework.ai.document.MetadataMode;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.ai.openai.OpenAiEmbeddingOptions;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;
import zas.admin.zia.rag.config.properties.EmbeddingProperties;

@Configuration
@EnableConfigurationProperties({
        EmbeddingProperties.class
})
public class AIConfig {

    private static final String OPENAI_API_VERSION_PATH = "/v1";

    @Bean
    public OpenAiEmbeddingModel embeddingModel(EmbeddingProperties embeddingProperties) {
        return OpenAiEmbeddingModel.builder()
                .metadataMode(MetadataMode.EMBED)
                .options(OpenAiEmbeddingOptions.builder()
                        .baseUrl(openAiBaseUrl(embeddingProperties.baseUrl()))
                        .apiKey(embeddingProperties.apiKey())
                        .model(embeddingProperties.model())
                        .build())
                .build();
    }

    /**
     * Convention ZIA : URL racine du model-serving, sans {@code /v1}, que le SDK OpenAI attend dans l'URL de base.
     * Une URL qui le porte déjà est acceptée telle quelle.
     */
    static String openAiBaseUrl(String baseUrl) {
        if (!StringUtils.hasText(baseUrl)) {
            return baseUrl;
        }
        String trimmed = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
        return trimmed.endsWith(OPENAI_API_VERSION_PATH) ? trimmed : trimmed + OPENAI_API_VERSION_PATH;
    }
}
