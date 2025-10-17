package com.kt.techup.ioc;

import org.springframework.stereotype.Service;

@Service
public class NoticeService {
	public void create() {
		System.out.println("공지사항을 등록합니다.");
	}

	public void update() {
		System.out.println("공지사항을 수정합니다.");
	}

	public void delete() {
		System.out.println("공지사항을 삭제합니다."); // 메인로직
	}
}
