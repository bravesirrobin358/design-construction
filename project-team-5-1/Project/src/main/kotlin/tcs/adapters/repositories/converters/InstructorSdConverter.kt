package tcs.adapters.repositories.converters

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import tcs.domain.user.entities.Instructor
import tcs.domain.user.entities.Role
import tcs.infrastructure.springdata.entities.user.InstructorSdEntity

@Mapper(componentModel = "spring", imports = [Role::class])
interface InstructorSdConverter {
    @Mapping(target = "courseList", expression = "java(instructor.getCourses())")
    @Mapping(target = "role", expression = "java(instructor.getRole().toString())")
    @Mapping(target = "schoolId", source = "instructor.schoolId")
    fun convertToSd(instructor: Instructor): InstructorSdEntity

    @Mapping(target = "courseList", expression = "java(CourseList.Companion.fromList(instructorSd.getCourseList()))")
    @Mapping(target = "role", expression = "java(Role.valueOf(instructorSd.getRole()))")
    fun convertToModel(instructorSd: InstructorSdEntity): Instructor
}