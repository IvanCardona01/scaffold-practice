package co.com.scaffoldpractice.api.mapper;

import co.com.scaffoldpractice.api.dto.CreateUserDTO;
import co.com.scaffoldpractice.api.dto.EditUserDTO;
import co.com.scaffoldpractice.api.dto.UserDTO;
import co.com.scaffoldpractice.model.user.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {
    UserDTO toResponse(User dto);

    List<UserDTO> toResponseList(List<User> users);

    User toModel(CreateUserDTO createUserDTO);

    User toModel(EditUserDTO editUserDTO);
}
