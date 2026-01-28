package traningapp1

class Student {

    String name
    String email

    static hasMany = [courses:Course]
    static constraints = {
        name blank :false
        email  blank: false, email :true , unique: true
    }

    String toString(){
        name
    }

}
