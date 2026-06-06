package tcs.adapters.repositories.converters

import com.google.cloud.Timestamp
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import tcs.domain.team.entities.TeamParameters
import tcs.infrastructure.springdata.entities.team.TeamParametersSdEntity

@Mapper(componentModel = "spring", imports = [LocalDateTimeConverter::class])
interface TeamParametersSdConverter {
    @Mapping(target = "teamFormationDeadline", expression = "java(LocalDateTimeConverter.Companion.toTimestamp(teamParameters.getTeamFormationDeadline()))")
    fun convertToSd(teamParameters: TeamParameters): TeamParametersSdEntity

    @Mapping(target = "teamFormationDeadline", expression = "java(LocalDateTimeConverter.Companion.toLocalDateTime(teamParametersSd.getTeamFormationDeadline()))")
    fun convertToModel(teamParametersSd: TeamParametersSdEntity): TeamParameters
}