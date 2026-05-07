package com.yo.day1.services.impl;

import com.yo.day1.domain.entity.Parent;
import com.yo.day1.dto.parent.ParentResponse;
import com.yo.day1.dto.parent.ParentUpsertRequest;
import com.yo.day1.repository.ParentRepository;
import com.yo.day1.services.ParentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ParentServiceImpl implements ParentService {
    private final ParentRepository parentRepository;
    private final ModelMapper modelMapper;

    private ParentResponse map(Parent parent) {
        return modelMapper.map(parent, ParentResponse.class);
    }
    public List<ParentResponse> findAll() {
        return parentRepository.findAll().stream().map(s->map(s)).toList();
    }
    public Optional<ParentResponse> findById(Long id) {
        return parentRepository.findById(id).map(this::map);
    }
    public ParentResponse create(ParentUpsertRequest request) {
        Parent parent = modelMapper.map(request, Parent.class); // khởi tạo 1 thằng phụ huynh xong rồi lưu vào db
        Parent result = parentRepository.save(parent);
        return map(result);
    }
    public ParentResponse update(ParentUpsertRequest request, Long id) {
        Parent parent = modelMapper.map(request, Parent.class);
        parent.setId(id);
        Parent result = parentRepository.save(parent);
        return map(result);
    }

    public void deleteById(Long id) {
        parentRepository.deleteById(id);
    }


}
