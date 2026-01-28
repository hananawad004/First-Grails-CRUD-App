package traningapp1

class Enrollment {

    Student student
    Course course
    String grade

    static belongsTo = [student:Student, course:Course]
    static constraints = {
        grade nullable : true, blank: true
        student unique: ['course']
    }

    String toString(){

        "${student.name} - ${course.title} (${grade?:'N/A'}) "
    }

}
