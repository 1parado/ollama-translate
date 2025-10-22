package org.paradox.ollamatranslate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class OllamaService {

    private static final String OLLAMA_URL = "http://localhost:11434/api/generate";
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public String translate(String text) {
        try {
            Map<String, Object> body = new HashMap<>();
            body.put("model", "qwen2:0.5b");
            body.put("prompt", "请将以下文本翻译成英文：" + text);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(OLLAMA_URL, request, String.class);
            String raw = response.getBody();

            if (raw == null) return "无响应";

            // Ollama 逐行返回 JSON，需要提取最后的完整响应部分
            StringBuilder fullResponse = new StringBuilder();
            for (String line : raw.split("\n")) {
                JsonNode node = mapper.readTree(line);
                if (node.has("response")) {
                    fullResponse.append(node.get("response").asText());
                }
            }
            return fullResponse.toString().trim();

        } catch (Exception e) {
            e.printStackTrace();
            return "翻译出错：" + e.getMessage();
        }
    }
}