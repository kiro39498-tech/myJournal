//package com.benzenebyte.journalApp.service;
//
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.CsvSource;
//import org.junit.jupiter.params.provider.ValueSource;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@SpringBootTest
//public class UserServiceTests {
//
//    @Autowired
//    private UserService userService;
//
//    @BeforeEach
//    public void before() {
//        // this method runs before each test
//    }
//
//    @BeforeAll
//
//    @ParameterizedTest
//    @ValueSource(strings = {
//            "Ram",
//            "gopi",
//            "vignesh"
//    })
//    public void testUsername() {
//        assertNotNull(userService.findByUserName("Ram"));
//    }
//
//    @ParameterizedTest
//    @CsvSource({
//            "1, 1, 2",
//            "2, 10, 12",
//            "3, 3, 6"
//    })
//    public void test(int a, int b, int expected) {
//        assertEquals(expected, a+b);
//    }
//}
