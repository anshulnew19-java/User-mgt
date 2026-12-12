package in.ashokit.service;

import in.ashokit.dto.*;

import java.util.List;

public interface UserService  {

    public UserDto registerUser(UserDto userDto);

    public UserDto login(UserDto userDto);

    public UserDto resetPwd(ResetPwdDto resetPwdDto);

    public QuoteApiResponseDto getQuote();

    public List<CountryDto> getCountries();

    public List<StateDto> getStates(Integer countryId);

    public List<CityDto> getCities(Integer cityId);

    public UserDto getUserByEmail(String email);
}
