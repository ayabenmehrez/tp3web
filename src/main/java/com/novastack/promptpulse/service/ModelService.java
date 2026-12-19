
package com.novastack.promptpulse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.novastack.promptpulse.dto.ModelResponse;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.repository.LlmModelRepository;

@Service
public class ModelService {

    private final LlmModelRepository llmModelRepository;

    public ModelService(LlmModelRepository llmModelRepository) {
        this.llmModelRepository = llmModelRepository;
    }

    public List<ModelResponse> getAllModels() {

        return llmModelRepository.findAll()
                .stream()
                .map(model -> new ModelResponse(
                        model.getId(),
                        model.getProvider(),
                        model.getModelName(),
                        model.isActive()
                ))
                .toList();
    }
}
