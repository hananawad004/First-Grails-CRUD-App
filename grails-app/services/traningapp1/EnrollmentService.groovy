package traningapp1
import grails.gorm.transactions.Transactional
import grails.gorm.services.Service


//convert from interface to class
//@Service(Enrollment)
//interface EnrollmentService {
//
//    Enrollment get(Serializable id)
//
//    List<Enrollment> list(Map args)
//
//    Long count()
//
//    void delete(Serializable id)
//
//    Enrollment save(Enrollment enrollment)
//
//}
 @Transactional
 class EnrollmentService{

     def  enrollStudent(Student student ,Course course,String grade ){

         log.info "Trying to Enroll student ${student.id} in course ${course.id}"
         if(Enrollment.findByStudentAndCourse(student,course)){
             throw RuntimeException("Student already enrolled in this course")
         }
         new Enrollment(
                 student:student ,
                 course:course,
                 grade:grade
         ).save(failOnError:true)

         log.info "Enroll student ${student.id} in course ${course.id}"
     }

     BigDecimal calculateGPA(Student student){
         log.info "Calculating GPA for student ${student.id}"

         def enrollements=Enrollment.findAllByStudent(student)
         if(!enrollements) return 0

         def totalPoints=0

         enrollements.each {enrollment ->
             totalPoints+=gradeToPoint(enrollment.grade)

         }
         BigDecimal gpa = totalPoints / enrollements.size()
//         log.info "GPA for student ${student.id} is ${gpa}"
         println "GPA for student ${student.id} is ${gpa}"
         return gpa
     }

     def int gradeToPoint(String s) {
         switch (s) {
             case "A": return 4
             case "B": return 3
             case "C": return 2
             default: return 0
         }
     }
     List<Enrollment> list(Map args) {
         Enrollment.list(args)
     }

     Long count() {
         Enrollment.count()
     }

     Enrollment get(Serializable id) {
         Enrollment.get(id)
     }

     void delete(Serializable id) {
         Enrollment.get(id)?.delete(flush: true)
     }
   @Transactional
     Enrollment save(Enrollment enrollment) {
         enrollment.save(failOnError: true)
     }
 }