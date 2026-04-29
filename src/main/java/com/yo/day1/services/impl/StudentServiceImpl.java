package com.yo.day1.services.impl;

import com.yo.day1.common.exception.NotFoundException;
import com.yo.day1.domain.entity.Student;
import com.yo.day1.dto.student.StudentResponse;
import com.yo.day1.dto.student.StudentUpsertRequest;
import com.yo.day1.repository.ParentRepository;
import com.yo.day1.repository.StudentRepository;
import com.yo.day1.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;
    private final ModelMapper modelMapper;

    private StudentResponse map(Student student) {
        return modelMapper.map(student, StudentResponse.class);
    }

    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream().map(s -> map(s)).toList();
    }

    public Optional<StudentResponse> findById(Long id) {
        return studentRepository.findById(id).map(this::map);
    }
    public StudentResponse create(StudentUpsertRequest request) {
        Student student = modelMapper.map(request, Student.class);
        parentRepository.findById(request.getParentId())
                .ifPresent(parent -> student.setParent(parent));
        student.setCreateDate(LocalDateTime.now());
        student.setUpdateDate(LocalDateTime.now());
        Student result = studentRepository.save(student);
        return map(result);
    }
    public StudentResponse update(Long id,StudentUpsertRequest request) {
        Student student = modelMapper.map(request, Student.class);
        student.setId(id);
        parentRepository.findById(request.getParentId())
                .ifPresent(parent -> student.setParent(parent));
        student.setCreateDate(LocalDateTime.now());
        student.setUpdateDate(LocalDateTime.now());
        Student result = studentRepository.save(student);
        return map(result);
    }
    public void delete(Long id) throws NotFoundException{
        if(studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
        }
        else {
            throw new NotFoundException("Anh độ mini");
        }
    }
}
