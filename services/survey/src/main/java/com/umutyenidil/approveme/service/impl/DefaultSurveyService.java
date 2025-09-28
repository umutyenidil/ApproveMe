package com.umutyenidil.approveme.service.impl;

import com.umutyenidil.approveme.entity.Survey;
import com.umutyenidil.approveme.repository.SurveyRepository;
import com.umutyenidil.approveme.service.SurveyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DefaultSurveyService implements SurveyService {

    private final SurveyRepository surveyRepository;

    @Override
    public Survey createSurvey(Survey survey) {
        return surveyRepository.save(survey);
    }

    @Override
    public Optional<Survey> getSurveyById(String id) {
        return surveyRepository.findById(id);
    }

    @Override
    public List<Survey> getAllSurveys() {
        return surveyRepository.findAll();
    }

    @Override
    public Survey updateSurvey(Survey survey) {
        return surveyRepository.save(survey);
    }

    @Override
    public void deleteSurvey(String id) {
        surveyRepository.deleteById(id);
    }
}
