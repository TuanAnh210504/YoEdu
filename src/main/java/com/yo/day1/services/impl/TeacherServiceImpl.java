package com.yo.day1.services.impl;

import com.yo.day1.domain.entity.Teacher;
import com.yo.day1.dto.teacher.TeacherResponse;
import com.yo.day1.dto.teacher.TeacherUpsertRequest;
import com.yo.day1.repository.TeacherRepository;
import com.yo.day1.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.yo.day1.common.exception.NotFoundException;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {
    private final TeacherRepository teacherRepository;
    private final ModelMapper modelMapper;
//trả về TeacherResponsne, nhận vào đối tượng teacher map qua TeacherResponse(để trả về phía người dùng)
    private TeacherResponse map(Teacher teacher) {
        return modelMapper.map(teacher,TeacherResponse.class);
    }

    public List<TeacherResponse> findAll() {
        return teacherRepository.findAll().stream().map(s->map(s)).toList();
    }

    public Optional<TeacherResponse> findById(Long id) {
        return teacherRepository.findById(id).map(this::map);
    }
    public TeacherResponse create(TeacherUpsertRequest request) {
        Teacher teacher = modelMapper.map(request,Teacher.class);
        Teacher result = teacherRepository.save(teacher);
        return map(result);
    }
    public TeacherResponse update(TeacherUpsertRequest request,Long id) {
        Teacher teacher = modelMapper.map(request,Teacher.class);
        teacher.setId(id);
        Teacher result = teacherRepository.save(teacher);
        return map(result);
    }
    public void deleteById(Long id) throws NotFoundException {
        if(teacherRepository.existsById(id)) {
            teacherRepository.deleteById(id);
        } else {
            throw new NotFoundException("Teacher not found");
        }
    }
}
