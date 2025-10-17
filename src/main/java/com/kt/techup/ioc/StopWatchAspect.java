package com.kt.techup.ioc;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import jakarta.annotation.PostConstruct;

@Aspect
@Component
public class StopWatchAspect {
	// AOP에는 몇가지 속성이 있습니다.
	// 1. Advice: 언제 적용할지 (before, after, around)
	// 2. Pointcut: 어디에 적용할지 (메서드, 클래스, 패키지) -> 작성방식이 좀 특이
	// "execution(* com.example.demo.*Service.*(..))"
	// 3. Join point: 실제로 적용되는 지점 (메서드 실행, 예외 발생 등)
	// 4. Target: Advice가 적용되는 객체 (Bean)
	// 5. Weaving: Advice를 Target에 적용하는 과정
	@Around("execution(* com.kt.techup.ioc.*Service.*(..))")
	public Object measure(ProceedingJoinPoint joinPoint) throws Throwable {
		StopWatch stopWatch = new StopWatch();
		stopWatch.start();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}

		// 메인로직
		var mainLogic = joinPoint.proceed();

		stopWatch.stop();
		System.out.println("걸린 시간: " + stopWatch.getTotalTimeMillis());

		return mainLogic;
	}
}
