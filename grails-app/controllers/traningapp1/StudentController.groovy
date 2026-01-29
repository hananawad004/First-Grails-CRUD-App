package traningapp1

import grails.converters.JSON
import static org.springframework.http.HttpStatus.*

class StudentController {

    StudentService studentService

    static responseFormats = ['json']
    static allowedMethods = [
            index: "GET",
            show: "GET",
            save: "POST",
            update: "PUT",
            delete: "DELETE"
    ]

    // GET /student
    def index() {
        respond studentService.list(params)
    }

    // GET /student/{id}
    def show(Long id) {
        def student = studentService.get(id)
        if (!student) {
            render status: NOT_FOUND
            return
        }
        respond student
    }

    // POST /student
    def save() {
        def student = new Student(request.JSON)

        if (!student.validate()) {
            respond student.errors, status: BAD_REQUEST
            return
        }

        studentService.save(student)
        respond student, status: CREATED
    }

    // PUT /student/{id}
    def update(Long id) {
        def student = studentService.get(id)
        if (!student) {
            render status: NOT_FOUND
            return
        }

        student.properties = request.JSON

        if (!student.validate()) {
            respond student.errors, status: BAD_REQUEST
            return
        }

        studentService.save(student)
        respond student, status: OK
    }

    // DELETE /student/{id}
    def delete(Long id) {
        def student = studentService.get(id)
        if (!student) {
            render status: NOT_FOUND
            return
        }

        studentService.delete(id)
        render status: NO_CONTENT
    }
}
