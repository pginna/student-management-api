package com.code.interview.studentmanagementapi;

import com.code.interview.studentmanagementapi.controller.StudentManagementController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class StudentManagementApiApplicationTests {

    @Autowired
    private StudentManagementController controller;

    @Test
    void contextLoads() throws Exception {
        assertThat(controller).isNotNull();
    }



}
