package com.umutyenidil.approveme.service;

import com.umutyenidil.approveme.entity.Response;

import java.util.List;
import java.util.Optional;

public interface ResponseService {

    Response saveResponse(Response response);

    List<Response> getResponsesBySurveyId(String surveyId);

    Optional<Response> getResponseById(String id);
}