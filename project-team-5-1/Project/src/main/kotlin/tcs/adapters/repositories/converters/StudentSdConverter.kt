package tcs.adapters.repositories.converters

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import tcs.domain.user.entities.Role
import tcs.domain.user.entities.Student
import tcs.infrastructure.springdata.entities.user.StudentSdEntity

@Mapper(componentModel = "spring", imports = [Role::class])
interface StudentSdConverter {
    @Mapping(target = "courseList", expression = "java(student.getCourses())")
    @Mapping(target = "role", expression = "java(student.getRole().toString())")
    @Mapping(target = "schoolId", source = "student.schoolId")
    fun convertToSd(student: Student): StudentSdEntity

    @Mapping(target = "courseList", expression = "java(CourseList.Companion.fromList(studentSd.getCourseList()))")
    @Mapping(target = "role", expression = "java(Role.valueOf(studentSd.getRole()))")
    fun convertToModel(studentSd: StudentSdEntity): Student
}