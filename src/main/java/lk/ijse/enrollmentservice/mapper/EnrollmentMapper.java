package lk.ijse.enrollmentservice.mapper;

import lk.ijse.enrollmentservice.dto.EnrollmentDto;
import lk.ijse.enrollmentservice.dto.StudentDto;
import lk.ijse.enrollmentservice.entity.Enrollment;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EnrollmentMapper {

    @Mapping(target = "student", source = "student")
    EnrollmentDto toDto(Enrollment enrollment, StudentDto student);

    @Mapping(target = "id", ignore = true)
    Enrollment toEntity(EnrollmentDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateEntity(EnrollmentDto dto, @MappingTarget Enrollment enrollment);
}
