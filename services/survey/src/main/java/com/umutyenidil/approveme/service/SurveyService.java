package com.umutyenidil.approveme.service;

import com.umutyenidil.approveme.entity.Survey;

import java.util.List;
import java.util.Optional;

public interface SurveyService {

    Survey createSurvey(Survey survey);

    Optional<Survey> getSurveyById(String id);

    List<Survey> getAllSurveys();

    Survey updateSurvey(Survey survey);

    void deleteSurvey(String id);
}