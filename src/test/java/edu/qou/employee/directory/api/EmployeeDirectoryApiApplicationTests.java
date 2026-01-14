package edu.qou.employee.directory.api;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@Disabled("Requires database configuration - skipping for training project")
class EmployeeDirectoryApiApplicationTests {

    @Test
    void contextLoads() {
    }

}
