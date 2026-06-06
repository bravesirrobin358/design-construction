package tcs.adapters.repositories.converters

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import tcs.domain.team.entities.Team
import tcs.infrastructure.springdata.entities.team.TeamSdEntity
import java.util.UUID

@Mapper(componentModel = "spring", imports = [UUID::class, LocalDateTimeConverter::class, ArrayList::class])
interface TeamSdConverter {
    @Mapping(target = "liaison", expression = "java(team.getLiaison().getUserId().toString())")
    @Mapping(target = "teamMembers", expression = "java(new ArrayList(team.getTeamMembers().getMembers().stream().map(UUID::toString).toList()))")
    @Mapping(target = "candidateMembers", expression = "java(new ArrayList(team.getCandidateMembers().getMembers().stream().map(UUID::toString).toList()))")
    fun convertToSd(team: Team): TeamSdEntity

    @Mapping(target = "liaison", expression = "java(new Liaison(UUID.fromString(teamSd.getLiaison())))")
    @Mapping(target = "teamMembers", expression = "java(new TeamMembers(new ArrayList(teamSd.getTeamMembers().stream().map(UUID::fromString).toList())))")
    @Mapping(target = "candidateMembers", expression = "java(new TeamMembers(new ArrayList(teamSd.getCandidateMembers().stream().map(UUID::fromString).toList())))")
    fun convertToModel(teamSd: TeamSdEntity): Team
}