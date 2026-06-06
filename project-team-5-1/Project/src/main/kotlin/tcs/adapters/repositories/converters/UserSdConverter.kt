package tcs.adapters.repositories.converters

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import tcs.domain.user.entities.User
import tcs.infrastructure.springdata.entities.user.UserSdEntity

@Mapper(componentModel = "spring")
interface UserSdConverter {
    @Mapping(target = "courseList", expression = "java(user.getCourses())")
    @Mapping(target = "role", expression = "java(user.getRole().toString())")
    fun convertToSd(user: User): UserSdEntity

    @Mapping(target = "courseList", expression = "java(CourseList.Companion.fromList(userSd.getCourseList()))")
    @Mapping(target = "role", expression = "java(Role.valueOf(userSd.getRole()))")
    fun convertToModel(userSd: UserSdEntity): User
}