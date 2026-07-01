package com.zeus.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.zeus.dto.BoardDTO;
import com.zeus.dto.Member;

import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;

//뷰 화면에서 사용자 요청을 받는 클래스
@Log
@Slf4j
//리액트 전문 컨트롤러  데이터 전달/전송 특화
@RestController
@RequestMapping(value = "/board")
public class RestBoardController {
	
	@RequestMapping(value = "/hello", method = RequestMethod.GET)
	public @ResponseBody String hello() {
		return "집에 갑시다.";
	}

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	public @ResponseBody BoardDTO list() {
		BoardDTO bDTO = new BoardDTO();
		bDTO.setBoardNo(10);
		bDTO.setContent("왓");
		bDTO.setTitle("왓");
		bDTO.setWriter("왓");
		
		return bDTO;
	}
	@RequestMapping(value = "/listarray", method = RequestMethod.GET)
	public @ResponseBody List<BoardDTO> listarray() {
		List<BoardDTO> list = new ArrayList<>();
		for (int i = 0; i < 10; i++) {
			
			BoardDTO bDTO = new BoardDTO();
			bDTO.setBoardNo(i);
			bDTO.setContent("왓"+i);
			bDTO.setTitle("왓"+i);
			bDTO.setWriter("왓"+i);
			list.add(bDTO);
			
		}
		return list;
	}
}
