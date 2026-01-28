package traningapp1

class Course {
    String title
    String description

    static hasMany = [students:Student]
    static mappedBy = [students: "courses"]
    static constraints = {
        title blank: false , unique: true
        description nullable: true, maxSize: 500
    }

    String toString() {
        title
    }
}
