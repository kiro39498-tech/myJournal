//package com.benzenebyte.journalApp.service;
//
//import com.benzenebyte.journalApp.repository.UserRepository;
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//import org.mockito.ArgumentMatchers;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//
//import java.util.ArrayList;
//
//import static org.mockito.Mockito.*;
//
//public class UserDetailServiceImplTests {
//
//    @InjectMocks
//    private UserDetailServiceImpl userDetailService;
//
//    @Mock
//    private UserRepository userRepository;
//
//    @Test
//    @Disabled
//    public void loadByUserNameTest() {
//
////        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().username("Ram").password("bjdsaf").roles(new ArrayList<>()).build());
////        UserDetails user = userDetailService.loadUserByUsername("Ram");
//
//
//    }
//}