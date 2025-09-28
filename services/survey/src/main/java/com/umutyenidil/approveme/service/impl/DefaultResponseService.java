package com.umutyenidil.approveme.service.impl;

import com.umutyenidil.approveme.entity.Response;
import com.umutyenidil.approveme.repository.ResponseRepository;
import com.umutyenidil.approveme.service.ResponseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DefaultResponseService implements ResponseService {

    private final ResponseRepository responseRepository;

    @Override
    public Response saveResponse(Response response) {
        return responseRepository.save(response);
    }

    @Override
    public List<Response> getResponsesBySurveyId(String surveyId) {
        return responseRepository.findBySurveyId(surveyId);
    }

    @Override
    public Optional<Response> getResponseById(String id) {
        return responseRepository.findById(id);
    }
}
