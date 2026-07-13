package com.zeus.controller;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.method.annotation.RedirectAttributesMethodArgumentResolver;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.zeus.dto.Member;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class MemberController {
	
	
//	@RequestMapping (value = "/member/model01" , method=RequestMethod.GET )
//	public String model01(Model model) {
//		model.addAttribute("userid","123456");
//		
//		
//		return "member/model01";
//	}
	@RequestMapping (value = "/member/model01" , method=RequestMethod.GET )
	public String model01( Member member , RedirectAttributes rttr) {
			log.info("member="+member);
		rttr.addFlashAttribute("member",member);
		
		return "redirect:/member/result";
	}
	
	@RequestMapping (value = "/member/result" , method=RequestMethod.GET )
	public String result() {
		log.info("result");
		return "member/result";
	}
//			list.add(member);
//			ArrayList<Member> list = new ArrayList<>();
//			for (int i = 0; i < 3; i++) {
//		}
//		model.addAttribute("list",list);
//	@RequestMapping (value = "/member/model02" , method=RequestMethod.POST )
////	public String model02(Model model) {
//		//model.addAttribute("userId","123456");
//		Member  member = new Member();
//		member.setUserId("123456");
//		member.setPassword("123456");
//		member.setUserName("123456");
//		
//		model.addAttribute("member", member);
////		log.info("member/userId"+ userid);
////		log.info("member/Password"+member.getPassword());
////		log.info("member/UserName"+member.getUserName());
////		log.info("member/Email"+member.getEmail());
//		
//		
//		return ("member");
//	}
//	
}
