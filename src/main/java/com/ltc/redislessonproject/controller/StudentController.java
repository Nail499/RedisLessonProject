package com.ltc.redislessonproject.controller;

import com.ltc.redislessonproject.dto.StudentRequestDTO;
import com.ltc.redislessonproject.dto.StudentResponseDTO;
import com.ltc.redislessonproject.model.Student;
import com.ltc.redislessonproject.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/students")
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<StudentResponseDTO> post(@Valid @RequestBody StudentRequestDTO studentRequestDTO){
        StudentResponseDTO studentResponseDTO = studentService.create(studentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentResponseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getById(@PathVariable Long id){
        StudentResponseDTO studentResponseDTO = studentService.getById(id);
        return ResponseEntity.ok(studentResponseDTO);
    }

    @GetMapping("/getAlll")
    public ResponseEntity<List<StudentResponseDTO>> getAll() {
        List<StudentResponseDTO> studentResponseDTO = studentService.getAll();
        return ResponseEntity.ok(studentResponseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> update(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO studentRequestDTO){
        StudentResponseDTO studentResponseDTO = studentService.updateById(id, studentRequestDTO);
        return ResponseEntity.ok(studentResponseDTO);
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void> delete(){
        studentService.ClearCache();
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<StudentResponseDTO> deleteById(@PathVariable Long id){
        studentService.deleteById(id);
        return ResponseEntity.ok(studentService.getById(id));

    }

}
