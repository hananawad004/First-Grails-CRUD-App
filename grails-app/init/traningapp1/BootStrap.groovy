package traningapp1

class BootStrap {

    def init = { servletContext ->
        if (!Student.count()) {

            def s1 = new Student(name: "Hanan", email: "hanan@example.com").save(failOnError:true)
            def s2 = new Student(name: "Aya", email: "aya@example.com").save(failOnError:true)

            def c1 = new Course(title: "Math", description: "Basic Math").save(failOnError:true)
            def c2 = new Course(title: "Physics", description: "Physics 101").save(failOnError:true)

            new Enrollment(student: s1, course: c1, grade: "A").save(failOnError:true)
            new Enrollment(student: s1, course: c2, grade: "B").save(failOnError:true)
            new Enrollment(student: s2, course: c1, grade: "A+").save(failOnError:true)
        }
    }
    def destroy = {
    }
}
