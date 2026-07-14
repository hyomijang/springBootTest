package com.zeus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.zeus.domain.Member;
import com.zeus.service.MemberService;

import lombok.extern.slf4j.Slf4j;

@Slf4j // @Log 제거하고 하나만 사용
@Controller
public class MemberController {
	
	@Autowired
	private MemberService service;
	
	// 게시판 입력창화면 요청
	@GetMapping(value = "/user/insertForm")
	public String memberInsertForm(Member member, Model model) {
		model.addAttribute("member", member);
		return "user/insertForm";
	}

	// 게시판 입력저장 요청
	@PostMapping(value = "/user/insert")
	public String userInsert(Member member, Model model) throws Exception {
		log.info("user/insert" + member.toString());
		boolean result = service.insert(member);
		if (result) {
			return "user/success";
		}
		return "user/fail";
	}
	
	// 사용자 리스트 화면 요청
	@GetMapping(value = "/user/list")
	public String userList(Member member, Model model) throws Exception {
		List<Member> list = service.list();
		model.addAttribute("list", list);
		return "user/list";
	}
	
	// 사용자 수정화면 요청 
	@GetMapping(value = "/user/updateForm")
	public String userUpdateForm(Member member, Model model) throws Exception {
		model.addAttribute("member", service.selectMember(member));
		return "user/updateForm";
	}

	// 사용자 수정내용 요청
	@PostMapping(value = "/user/update")
	public String userUpdate(Member member, Model model) throws Exception {
		boolean result = service.update(member);
		if (!result) {
			return "user/fail";
		}
		return "user/success";
	}
	
	// 사용자 삭제 요청
	@GetMapping(value = "/user/deleteMember")
	public String userDeleteMember(Member member, Model model) throws Exception {
		boolean result = service.deleteMember(member);
		if (!result) {
			return "user/fail";
		}
		return "user/success";
	}
	
	//사용자 정보요청
	@GetMapping(value = "/user/select")
	public String userSelectMember(Member member, Model model) throws Exception {
	    Member selectMember = service.selectMember(member);
	    if (selectMember == null) {
	        model.addAttribute("member", new Member());
	    } else {
	        model.addAttribute("member", selectMember);
	    }
	    return "user/select";
	}
}