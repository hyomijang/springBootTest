package com.zeus.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.zeus.dto.Member;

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
	@RequestMapping("/")
	public String web() {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		
		return "web";
	}
	
	@GetMapping(value = "/home1")
	public String home1(Model model) {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		log.info("사용자가 home1를 선택했다.");
		model.addAttribute("serverTime",new Date().toString());
		return "home1";
	}
	@GetMapping(value = "/home2")
	public String home2(Model model) {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		log.info("사용자가 home2를 선택했다.");
		Member member = new Member();
		member.setEmail("jhi@naver.com");
		member.setPassword("123456");
		member.setUserId("userid");
		member.setUserName("zeus");
		LocalDate Id = LocalDate.of(2026, 6, 25);
		member.setDateOfBirth(Id);
		
		model.addAttribute("serverTime",new Date().toString());
		model.addAttribute(member);
		return "home2";
	}
	
	@GetMapping(value = "/home3")
	public String home3(Model model) {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		log.info("사용자가 home3를 선택했다.");
	
		
		model.addAttribute("serverTime",new Date().toString());
		return "home3";
	}
	
	
	@GetMapping(value = "/home4")
	public String home4(Model model) {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		log.info("사용자가 home4를 선택했다.");
		String[] hobbyArray = new String[] {"영화보기","잠자기","먹기","죽여줘"};
		List<String> list = new ArrayList<String>();
		
		list.add("감자");
		list.add("고구마");
		list.add("양파");
		list.add("파이썬");
		
		Map<String , String> map = new HashMap<String , String>();
		map.put("data1", "자바 스크립트");
		map.put("data2", "자바 ");
		map.put("data3", "파이썬");
		map.put("data4", "스프링부트");
		
		String hobbyString = "java,python,spring";
		
		model.addAttribute("hobbyString",hobbyString);
		model.addAttribute("map",map);
		model.addAttribute("hobbyArray",hobbyArray);
		model.addAttribute("list",list);
		model.addAttribute("serverTime",new Date().toString());
		return "home4";
	}
	
	@GetMapping(value = "/list")
	public void list(Model model) {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		log.info("사용자가 list를 선택했다.");
		model.addAttribute("serverTime",new Date().toString());
	}
	
	@GetMapping(value = "/home1101")
	public String home1101(Model model) {
		//비지니스 로직을 처리한다.(데이타베이스 부르고 =>연산하고 =>결과값.jsp 보내준다.)
		log.info("사용자가 home1101를 선택했다.");
		model.addAttribute("serverTime",new Date().toString());
		return "home1101";
	}
	
	
	
}
