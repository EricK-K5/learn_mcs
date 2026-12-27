package com.devteria.identity.mapper.ProfileMapper;

import com.devteria.identity.dto.request.ProfileCreationRequest;
import com.devteria.identity.dto.request.UserCreationRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileCreationRequest profileCreationRequest (UserCreationRequest userCreationRequest);
}
