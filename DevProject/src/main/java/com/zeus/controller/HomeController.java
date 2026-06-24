package com.zeus.controller;

import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;



//뷰 화면에서 사용자 요청을 받는 클래스
@Log
@Slf4j
@Controller
public class HomeController {
	//http://192.168.0.9:8080 /home요청을 하면 여기서 받는다
	//method : get , post , put, delete , patch
	//1) get 방식  2)/home 요청한다. 3)해당된 함수에서 처리하고 4)화면을 보여줘야된다.(return "home")

	@RequestMapping("/home")
	public String home() {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		Date date = new Date();
		//String.format("접속시간: %s", date.toString());
		log.info(String.format("접속시간: %s",date.toString()));
		return "home";
	}
	@RequestMapping("/web")
	public String web() {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		
		return "web";
	}
	
}
