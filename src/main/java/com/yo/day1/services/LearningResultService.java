package com.yo.day1.services;

import com.yo.day1.common.exception.BadRequestException;
import com.yo.day1.common.exception.ConflictException;
import com.yo.day1.common.exception.NotFoundException;
import com.yo.day1.dto.learningResult.LearningResultCreateRequest;
import com.yo.day1.dto.learningResult.LearningResultResponse;

import java.util.List;

public interface LearningResultService {
    LearningResultResponse create(LearningResultCreateRequest request, String username)
            throws NotFoundException, BadRequestException, ConflictException;
    List<LearningResultResponse> findByStudentId(Long studentId, String username)
            throws BadRequestException, NotFoundException;

}
