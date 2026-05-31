package com.yo.day1.services.impl;

import com.yo.day1.common.exception.NotFoundException;
import com.yo.day1.domain.entity.CourseClass;
import com.yo.day1.dto.courseClass.CourseClassResponse;
import com.yo.day1.dto.courseClass.CourseClassUpsertRequest;
import com.yo.day1.repository.*;
import com.yo.day1.services.CourseClassService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseClassServiceImpl implements CourseClassService {
    private final CourseClassRepository courseClassRepository;
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final ScheduleSlotRepository scheduleSlotRepository;
    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;

    public CourseClassResponse map(CourseClass request) {
        return modelMapper.map(request, CourseClassResponse.class);
    }

    CourseClass copyToCourseClass(CourseClassUpsertRequest req, CourseClass cc) {

        if (req.getCourseId() != null) {
            courseRepository.findById(req.getCourseId()).ifPresent(cc::setCourse);
        }

        if (req.getScheduleSlotId() != null) {
            scheduleSlotRepository.findById(req.getScheduleSlotId()).ifPresent(cc::setSlot);
        }

        if (req.getRoomId() != null) {
            roomRepository.findById(req.getRoomId()).ifPresent(cc::setRoom);
        }

        if (req.getMainTeacherId() != null) {
            teacherRepository.findById(req.getMainTeacherId()).ifPresent(cc::setMainTeacher);
        }

        if (req.getAssistantTeacherId() != null) {
            teacherRepository.findById(req.getAssistantTeacherId()).ifPresent(cc::setAssistantTeacher);
        }

        return cc;
    }

    public List<CourseClassResponse> findAll() {
        return courseClassRepository.findAll().stream().map(s -> map(s)).toList();
    }

    public Optional<CourseClassResponse> findById(Long id) {
        return courseClassRepository.findById(id).map(this::map);
    }

    public CourseClassResponse create(CourseClassUpsertRequest request) {
        CourseClass courseClass = modelMapper.map(request, CourseClass.class);
        copyToCourseClass(request, courseClass);
        CourseClass result = courseClassRepository.save(courseClass);
        return map(result);

    }
    public CourseClassResponse update(Long id, CourseClassUpsertRequest request) throws NotFoundException {
        Optional<CourseClass> courseClass = courseClassRepository.findById(id);
        if (courseClass.isPresent()) {
            copyToCourseClass(request, courseClass.get());
            CourseClass result = courseClassRepository.save(courseClass.get());
            return map(result);
        }else
            throw new NotFoundException("Course not exists");
    }
    public void deleteById(Long id) {
        courseClassRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public CourseClass getCourseClass(Long id) throws NotFoundException {
        return courseClassRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course class not found: " + id));
    }
}
