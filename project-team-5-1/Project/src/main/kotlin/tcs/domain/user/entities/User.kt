package tcs.domain.user.entities

import java.util.*
import tcs.domain.user.entities.valueObjects.CourseList

open class User (
        var id: UUID,
        var firstName: String,
        var givenName: String,
        var email: String,
        var courseList: CourseList,
        var role: Role? = null
) {
       fun addCourse(course: String): Boolean{
              var success = courseList.addCourse(course)
              return success
       }

       fun removeCourse(course: String): Boolean{
              var success = courseList.removeCourse(course)
              return success
       }

       fun getCourses(): List<String>{
              return courseList.getCourses()
       }

       fun updateUser(firstName: String, givenName: String, email: String){
              this.firstName = firstName
              this.givenName = givenName
              this.email = email
       }

}