package com.madhu.SpringAIProject;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringAiProjectApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringAiProjectApplication.class, args);

//		String prompt = "Tell me a joke on AI?";
//
//		AnthropicChatModel chatModel =	context.getBean(AnthropicChatModel.class);
//		String response = chatModel.call(prompt);
//		System.out.println(response);
	}

}
