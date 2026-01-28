<!DOCTYPE html>
<html>
    <head>
        <meta name="layout" content="main" />
        <g:set var="entityName" value="${message(code: 'student.label', default: 'Student')}" />
        <title><g:message code="default.show.label" args="[entityName]" /></title>
    </head>
    <body>
    <div id="content" role="main">
        <div class="container">
            <section class="row">
                <a href="#show-student" class="skip" tabindex="-1"><g:message code="default.link.skip.label" default="Skip to content&hellip;"/></a>
                <div class="nav" role="navigation">
                    <ul>
                        <li><a class="home" href="${createLink(uri: '/')}"><g:message code="default.home.label"/></a></li>
                        <li><g:link class="list" action="index"><g:message code="default.list.label" args="[entityName]" /></g:link></li>
                        <li><g:link class="create" action="create"><g:message code="default.new.label" args="[entityName]" /></g:link></li>
                    </ul>
                </div>
            </section>
            <section class="row">
                <div id="show-student" class="col-12 content scaffold-show" role="main">
                    <h1><g:message code="default.show.label" args="[entityName]" /></h1>
                    <g:if test="${flash.message}">
                    <div class="message" role="status">${flash.message}</div>
                    </g:if>
                    <f:display bean="student" />
                    <g:form resource="${this.student}" method="DELETE">
                        <fieldset class="buttons">
                            <g:link class="edit" action="edit" resource="${this.student}"><g:message code="default.button.edit.label" default="Edit" /></g:link>
                            <input class="delete" type="submit" value="${message(code: 'default.button.delete.label', default: 'Delete')}" onclick="return confirm('${message(code: 'default.button.delete.confirm.message', default: 'Are you sure?')}');" />
                        </fieldset>
                    </g:form>
                    <hr/>

                    <h4>Enrolled Courses</h4>

                    <g:if test="${traningapp1.Enrollment.countByStudent(student) > 0}">
                        <table class="table table-bordered">
                            <thead>
                            <tr>
                                <th>Course</th>
                                <th>Grade</th>
                            </tr>
                            </thead>
                            <tbody>
                            <g:each in="${traningapp1.Enrollment.findAllByStudent(student)}" var="enroll">
                                <tr>
                                    <td>${enroll.course.title}</td>
                                    <td>${enroll.grade ?: 'N/A'}</td>
                                </tr>
                            </g:each>
                            </tbody>
                        </table>
                    </g:if>

                    <g:else>
                        <p class="text-muted">No courses enrolled.</p>
                    </g:else>


                </div>
            </section>
        </div>
    </div>
    </body>
</html>
