package com.zeus.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.zeus.dto.Member;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class SpringController {
	@RequestMapping(value = "/spring/form1", method = RequestMethod.GET)
	public String springForm1(Model model) {
		log.info("spring/form1");
		Member member = new Member();
		member.setUserId("hong");
		member.setEmail("hong@.com");
		member.setUserName("홍길동");
		member.setPassword("123456");
		member.setIntroduction("안녕하세요. 저는 홍길동입니다.");

//		//체크박스 
//		List<CodeLabelValue> hobbylist = new ArrayList<>();
//		hobbylist.add(new CodeLabelValue("01","농구"));
//		hobbylist.add(new CodeLabelValue("02","등산"));
//		hobbylist.add(new CodeLabelValue("03","영화"));
//		
//		//model.addAttribute("hobbylist", hobbylist);
//		member.setHobbyList(hobbylist);
//		model.addAttribute("member", member);

		Map<String, String> hobbyMap = new LinkedHashMap<String, String>();
		hobbyMap.put("Sports", "01");
		hobbyMap.put("Music", "02");
		hobbyMap.put("Movie", "03");
		member.setHobbyMap(hobbyMap);

		// 외국인 유무
		member.setForeiger(true);

		// hobbyArray(ui 각 항목이 존재한다)
		List<String> hobbyList = new ArrayList<>();
		hobbyList.add("sports");
		hobbyList.add("movie");
		hobbyList.add("music");
		member.setHobbyList(hobbyList);

		model.addAttribute("member", member);

		return "/spring/form1";
	}

	@RequestMapping(value = "/spring/register", method = RequestMethod.POST)
    // @ResponseBody
    public String register(Model model, @Validated Member member, BindingResult result, RedirectAttributes rttr) {
        log.info("/spring/register");

        if (result.hasErrors()) {
            List<ObjectError> allErrors = result.getAllErrors();
            List<ObjectError> globalErrors = result.getGlobalErrors();
            List<FieldError> fieldErrors = result.getFieldErrors();
            log.info("allErrors.size() = " + allErrors.size());
            log.info("globalErrors.size() = " + globalErrors.size());
            log.info("fieldErrors.size() = " + fieldErrors.size());
            for (int i = 0; i < allErrors.size(); i++) {
                ObjectError objectError = allErrors.get(i);
                log.info("allError = " + objectError);
            }
            for (int i = 0; i < globalErrors.size(); i++) {
                ObjectError objectError = globalErrors.get(i);
                log.info("globalError = " + objectError);
            }

            for (int i = 0; i < fieldErrors.size(); i++) {
                FieldError fieldError = fieldErrors.get(i);

                log.info("fieldError = " + fieldError);
                log.info("fieldError.getDefaultMessage() = " + fieldError.getDefaultMessage());
            }
            rttr.addFlashAttribute("error", "입력값에 에러가 발생했습니다.");
            return "redirect:/spring/form1";
        }



        return "spring/success";
    }

//	@RequestMapping(value="/spring/register" , method = RequestMethod.POST)
//	@ResponseBody
//	public Member springForm2( Member member ) {
//		return member;
//	}

}
