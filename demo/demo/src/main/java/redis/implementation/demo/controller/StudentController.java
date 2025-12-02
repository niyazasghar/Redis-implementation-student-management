package redis.implementation.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import redis.implementation.demo.entity.Result;
import redis.implementation.demo.entity.Student;
import redis.implementation.demo.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(
        name = "Student API",
        description = "CRUD operations for managing students (Redis-ready demo)"
)
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // GET all students
    @Operation(
            summary = "Get all students",
            description = "Returns a list of all students present in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of students returned successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)))
    })
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // GET one student by id
    @Operation(
            summary = "Get student by ID",
            description = "Returns a single student for the given ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "Student not found",
                    content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @Parameter(description = "ID of the student to be retrieved", example = "1")
            @PathVariable Long id) {

        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    // CREATE new student
    @Operation(
            summary = "Create a new student",
            description = "Creates a new student and returns the created entity."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Student created successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request body",
                    content = @Content)
    })
    @PostMapping
    public ResponseEntity<Student> createStudent(
            @Parameter(description = "Student object to be created")
            @RequestBody Student student) {

        Student created = studentService.createStudent(student);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // UPDATE student
    @Operation(
            summary = "Update an existing student",
            description = "Updates an existing student for the given ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "Student not found",
                    content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid request body",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @Parameter(description = "ID of the student to be updated", example = "1")
            @PathVariable Long id,
            @Parameter(description = "Updated student object")
            @RequestBody Student student) {

        Student updated = studentService.updateStudent(id, student);
        return ResponseEntity.ok(updated);
    }

    // DELETE student
    @Operation(
            summary = "Delete a student",
            description = "Deletes a student for the given ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Student deleted successfully",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Student not found",
                    content = @Content)
    })



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @Parameter(description = "ID of the student to be deleted", example = "1")
            @PathVariable Long id) {

        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }


    @Operation(
            summary = "Get  Result",
            description = "Returns a list of all students present in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Result of student returned successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Result.class)))
    })


    @GetMapping("/result/{id}")
    public ResponseEntity<Result> getResult(@PathVariable Long id){
        Result result = studentService.getResult(id);
        if (result == null)
            return ResponseEntity.status(404).build();
        return ResponseEntity.ok(result);
    }



}
