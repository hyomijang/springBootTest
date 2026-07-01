package com.zeus.controller;

import java.util.ArrayList;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.multipart.MultipartFile;

import com.zeus.dto.BoardDTO;

import ch.qos.logback.core.model.Model;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class TestController {

	@RequestMapping(value = "/test/gohome1", method = RequestMethod.GET)
	public void gohome() {
		log.info("/test/gohome1");

		// 화면을 연결하는 view Resolver 연결한다.
		// return "test/gohome1"; // /WEB-INF/views/test/gohome1.jsp

	}

	// @ResponseBody
//	@RequestMapping(value = "/test/gohome2/{userid}", method = RequestMethod.GET)
//	public String gohome1(Model model, @PathVariable("userid") String userid) {
//		log.info("/test/gohome2 userid" + userid);
//
//		return "/test/gohome2";
//	}

	@GetMapping("/test/posthome")
	public void posthome() {
		log.info("/test/posthome ");
	}
	
	@GetMapping("/board/ajaxhome2")
	public void posthome2() {
		log.info("/board/ajaxhome2 ");
	}
	@GetMapping("/board/ajaxhome3")
	public void posthome3() {
		log.info("/board/ajaxhome3 ");
	}
	
	@GetMapping("/board/ajaxhome4")
	public void posthome4() {
		log.info("/board/ajaxhome4 ");
	}

//	@RequestMapping(value = "/test/gohome2", method = RequestMethod.POST)
//	public String gohome2(Model model, @ModelAttribute BoardDTO bd) {
//		log.info("test/gohome2/ gender = " + bd.toString());
//		ArrayList<String> list = bd.getNationality();
//		ArrayList<String> hbList = bd.getHobby();
//		if (bd.getHobby()!=null ) {
//			for (String string : hbList) {
//				log.info("hobby = " + string);
//			}
//			for (String string : list) {
//				log.info("Nationality = " + string);
//			}
//			log.info("bd.getHobby().size();= " + bd.getHobby().size());
//		}else {
//			log.info("뭐 놓친거 없어?");
//		}
//		return "/test/gohome2";
//	}

//	@RequestMapping(value = "/test/gohome2", method = RequestMethod.POST)
//	// @ResponseBody
//	public String gohome(Model model, BoardDTO bd) {
//		ArrayList<MultipartFile> p = bd.getPicture();
//		for (MultipartFile listpicture : p) {
//			log.info("/test/gohome2  " + listpicture.getOriginalFilename());
//			log.info("/test/gohome2  " + listpicture.getSize());
//			log.info("/test/gohome2  " + listpicture.getContentType());
//		}
//		return "/test/gohome2";
//	}

	@RequestMapping(value = "/test/gohome2/{boardNo}", method = RequestMethod.POST)
	public ResponseEntity<String> gohome2(Model model,@PathVariable("boardNo")String boardNo, @RequestBody BoardDTO bd) {
		log.info("test/gohome2/{boardNo} = "+ boardNo);
		log.info("test/gohome2/ = "+ bd.toString());
		ResponseEntity<String> entity = new ResponseEntity<String>("SUCCESS", HttpStatus.OK);
		return entity;
	}

	@RequestMapping(value = "/test/gohome3", method = RequestMethod.POST)
	public ResponseEntity<String> gohome2(Model model, @RequestBody ArrayList<BoardDTO> bdlist) {
		for (BoardDTO bd : bdlist) {
			log.info("boardno = "+bd.getBoardNo());
			log.info("boardtitle = "+bd.getTitle());
		}
		ResponseEntity<String> entity = new ResponseEntity<String>("SUCCESS", HttpStatus.OK);
		return entity;
	}
	
	@PostMapping(value = "/test/gohome4",produces = "text/plain;charset=UTF-8")
	public ResponseEntity<String> gohome4 (MultipartFile file) {
		log.info("test/gohome4 " + file.getOriginalFilename());
		log.info("test/gohome4 " + file.getSize());
		log.info("test/gohome4 " + file.getContentType());
		
		ResponseEntity<String> entity = new ResponseEntity<String>("SUCCESS", HttpStatus.OK);
		log.info("파일이 전송되었습니다.");
		return entity;
	}
//	@RequestMapping(value = "/test/gohome2", method = RequestMethod.POST)
//	@ResponseBody
//	public ArrayList<Address> gohome3(Model model, @ModelAttribute BoardDTO bdo) {
//		ArrayList<Address> addresslist = bdo.getAddress();
//		log.info("test/Address =  " + addresslist.toString());
//		
//		return addresslist;
//	}
}
