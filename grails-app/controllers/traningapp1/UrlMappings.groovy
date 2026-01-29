package traningapp1

class UrlMappings {

    static mappings = {

        "/student"(controller: "student") {
            action = [GET:"index", POST:"save"]
        }
        "/student/$id"(controller: "student") {
            action = [GET:"show", PUT:"update", DELETE:"delete"]
        }

        "/course"(controller: "course") {
            action = [GET:"index", POST:"save"]
        }
        "/course/$id"(controller: "course") {
            action = [GET:"show", PUT:"update", DELETE:"delete"]
        }

        "/enrollment"(controller: "enrollment") {
            action = [GET:"index", POST:"save"]
        }
        "/enrollment/$id"(controller: "enrollment") {
            action = [GET:"show", DELETE:"delete"]
        }

        "/enrollment/gpa"(controller: "enrollment", action: "gpa")

        "500"(view:'/error')
        "404"(view:'/notFound')
    }
}
