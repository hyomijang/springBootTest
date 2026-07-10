package com.zeus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.zeus.dto.Member;

@Controller
public class TestController {

	@RequestMapping(value = "/views/test", method = RequestMethod.GET)
	public String test(Model model) {
		return "/views/test";
	}

	@RequestMapping(value = "/views/test", method = RequestMethod.GET)
	public void test2(Model model) {

	}

	@RequestMapping(value = "/views/test", method = RequestMethod.GET)
	@ResponseBody
	public Member test3(Model model) {
		Member member = new Member();
		return member;
	}

	@RequestMapping(value="/views/test", method=RequestMethod.GET)
	public ResponseEntity<Member> test4() {
	    Member member = new Member();
	    return ResponseEntity.ok(member);
	}
}
