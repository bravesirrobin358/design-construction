package tcs.domain.user.entities.valueObjects

class CourseList{
    companion object {
        fun fromList(courses: List<String>): CourseList {
            val courseList = CourseList()
            courses.forEach { courseList.addCourse(it) }
            return courseList
        }
    }

    private val courses: MutableList<String> = mutableListOf()

    fun addCourse(course: String): Boolean {
        courses.add(course)
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) {
            return false
        } else {
            courses.remove(course) 
            return true
        }
    }

    fun getCourses(): List<String>{
        return courses.toList()
    }
}