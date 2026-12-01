package service;


import model.dto.LoginDTO;
import model.entity.UsersEntity;
import ropository.LoginRepository;

public class LoginService {

    private final LoginRepository loginRepository = new LoginRepository();

    public boolean checkLoginDetails(LoginDTO loginDTO) {

        UsersEntity usersEntity = loginRepository.getLoginDetails(loginDTO.getUsername(),loginDTO.getPassword());

        if (usersEntity == null) {
            return false;
        }

        return usersEntity.getUsername().equals(loginDTO.getUsername()) && usersEntity.getPassword().equals(loginDTO.getPassword());

    }
}
