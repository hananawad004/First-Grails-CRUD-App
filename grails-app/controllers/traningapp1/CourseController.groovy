package traningapp1

import static org.springframework.http.HttpStatus.*

class CourseController {

    CourseService courseService

    static responseFormats = ['json']
    static allowedMethods = [index:"GET", show:"GET", save:"POST", update:"PUT", delete:"DELETE"]

    def index() {
        respond courseService.list(params)
    }

    def show(Long id) {
        def course = courseService.get(id)
        if (!course) {
            render status: NOT_FOUND
            return
        }
        respond course
    }

    def save() {
        def course = new Course(request.JSON)

        if (!course.validate()) {
            respond course.errors, status: BAD_REQUEST
            return
        }

        courseService.save(course)
        respond course, status: CREATED
    }

    def update(Long id) {
        def course = courseService.get(id)
        if (!course) {
            render status: NOT_FOUND
            return
        }

        course.properties = request.JSON

        if (!course.validate()) {
            respond course.errors, status: BAD_REQUEST
            return
        }

        courseService.save(course)
        respond course, status: OK
    }

    def delete(Long id) {
        def course = courseService.get(id)
        if (!course) {
            render status: NOT_FOUND
            return
        }

        courseService.delete(id)
        render status: NO_CONTENT
    }
}
