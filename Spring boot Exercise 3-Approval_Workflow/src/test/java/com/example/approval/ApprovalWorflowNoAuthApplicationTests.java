package com.example.approval;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.data.mongodb.uri=mongodb://localhost:27017/approval_workflow_test",
		"spring.data.mongodb.auto-index-creation=false"
})
class ApprovalWorflowNoAuthApplicationTests {

	@Test
	void contextLoads() {
	}

}
