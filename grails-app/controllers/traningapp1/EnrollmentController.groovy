package traningapp1

import grails.gorm.transactions.Transactional

import static org.springframework.http.HttpStatus.*

class EnrollmentController {

    EnrollmentService enrollmentService

    static responseFormats = ['json']
    static allowedMethods = [index:"GET", show:"GET", save:"POST", delete:"DELETE"]

    def index() {
        def studentId = params.long('studentId')
        def courseId  = params.long('courseId')

        def enrollments = Enrollment.createCriteria().list {
            if (studentId) {
                eq('student.id', studentId)
            }
            if (courseId) {
                eq('course.id', courseId)
            }
        }

        respond enrollments
    }


    def show(Long id) {
        def enrollment = Enrollment.get(id)
        if (!enrollment) {
            render status: NOT_FOUND
            return
        }
        respond enrollment
    }

    def save() {
        Long studentId = request.JSON.studentId
        Long courseId  = request.JSON.courseId
        String grade   = request.JSON.grade

        def student = Student.get(studentId)
        def course  = Course.get(courseId)

        if (!student || !course) {
            respond([error: "Invalid student or course"], status: BAD_REQUEST)
            return
        }

        def enrollment = enrollmentService.enrollStudent(student, course, grade)
        respond enrollment, status: CREATED
    }
    @Transactional
    def delete(Long id) {
        def enrollment = Enrollment.get(id)
        if (!enrollment) {
            render status: NOT_FOUND
            return
        }

        enrollment.delete(flush: true)
        render status: NO_CONTENT
    }

    // GET /enrollment/gpa?studentId=1
    def gpa(Long studentId) {
        def student = Student.get(studentId)
        if (!student) {
            render status: NOT_FOUND
            return
        }

        respond([
                studentId: student.id,
                studentName: student.name,
                gpa: enrollmentService.calculateGPA(student)
        ])
    }
}
