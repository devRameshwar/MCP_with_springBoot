package com.ordermanagment.configuration;

import com.ordermanagment.tool.ProductAiToolService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiToolConfiguration {

    // This bean exposes our ProductAiToolService tools to the MCP framework
    @Bean
    public List<ToolCallback> ToolCallbacks(ProductAiToolService productAiToolService){
        // The SProductAiToolService is auto-injected by Spring
        return List.of(ToolCallbacks.from(productAiToolService));
    }


}
