package com.kt.techup.ioc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class NoticeServiceTest {
	@Autowired
	private NoticeService noticeService;

	@Autowired
	private MemberService memberService;

	@Test
	void AOP_테스트() {
		noticeService.create();
		noticeService.update();
		noticeService.delete();

		System.out.println("====================");
		memberService.registerBean();
		memberService.aspect();
	}

}
