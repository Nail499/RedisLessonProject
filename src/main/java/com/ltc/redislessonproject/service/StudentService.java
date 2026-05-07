package com.ltc.redislessonproject.service;

import com.ltc.redislessonproject.dto.StudentRequestDTO;
import com.ltc.redislessonproject.dto.StudentResponseDTO;
import com.ltc.redislessonproject.model.Student;
import com.ltc.redislessonproject.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class StudentService {
    private final StudentRepository studentRepository;
    private final String CACHE_NAME = "students";

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    @CachePut(value = CACHE_NAME,key = "#result.id",unless = "#result.score == null")
    public StudentResponseDTO create(StudentRequestDTO studentRequestDTO) {
        Student student = new Student();
        student.setName(studentRequestDTO.getName());
        student.setScore(studentRequestDTO.getScore());
        Student saved = studentRepository.save(student);


        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();

        log.info("Student created successfully {}", saved);
        studentResponseDTO.setId(saved.getId());
        studentResponseDTO.setName(saved.getName());
        studentResponseDTO.setScore(saved.getScore());
        
        return studentResponseDTO;
    }

    @Cacheable(value = CACHE_NAME,key = "#id")
    public StudentResponseDTO getById(Long id) {
        Student saved = studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student not found"));
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(saved.getId());
        studentResponseDTO.setName(saved.getName());
        studentResponseDTO.setScore(saved.getScore());
        log.info("Student successfully found {}", saved);
        return studentResponseDTO;

    }
    @Cacheable(value = CACHE_NAME + "_all")
    public List<StudentResponseDTO> getAll() {
        log.info("Students found");
        return studentRepository.findAll().stream()
                .map(student->{
                    StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
                    studentResponseDTO.setId(student.getId());
                    studentResponseDTO.setName(student.getName());
                    studentResponseDTO.setScore(student.getScore());
                    return studentResponseDTO;
                }).toList();
    }

    @CachePut(value = CACHE_NAME,key = "#id")
    public StudentResponseDTO updateById(Long id, StudentRequestDTO studentRequestDTO) {
        Student found = studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student not found"));
        found.setName(studentRequestDTO.getName());
        found.setScore(studentRequestDTO.getScore());

        Student saved = studentRepository.save(found);

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(saved.getId());
        studentResponseDTO.setName(saved.getName());
        studentResponseDTO.setScore(saved.getScore());
        log.info("Student successfully updated {}", saved);
        return studentResponseDTO;

    }

    @Cacheable(value = CACHE_NAME,key = "#name")
    public Optional<Student> getByName(String name) {
        return studentRepository.findByName(name);
    }

    @CacheEvict(value = CACHE_NAME,allEntries = true)
    public void deleteById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found");
        }
        studentRepository.deleteById(id);
        log.info("Student successfully deleted {}", id);
    }

    @CacheEvict(value = CACHE_NAME,allEntries = true)
    public void ClearCache(){
        log.info("Redis cache cleared");
    }
}
