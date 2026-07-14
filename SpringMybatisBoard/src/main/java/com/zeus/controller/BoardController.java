package com.zeus.controller;

import java.util.List;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.zeus.dto.BoardDTO;
import com.zeus.mapper.BoardMapper;
import com.zeus.service.BoardService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@MapperScan(basePackages = "com.zeus.mapper")
public class BoardController {
	@Autowired
	private BoardService boardService;
	public BoardController(BoardService boardService) {
		this.boardService = boardService;
	}


	// 게시판 입력창 화면
	@RequestMapping(value = "/board/insertForm", method = RequestMethod.GET)
	// http://localhost:8080/board/insertForm
	public String boardInsertForm(BoardDTO boarddto, Model model) {
		model.addAttribute("boarddto", boarddto);
		log.info("board/insertForm");
		return "board/insertForm";
	};

	
	@RequestMapping(value = "/board/insert", method = RequestMethod.POST)
	public String boardInsert(BoardDTO boardto, Model model , RedirectAttributes rttr) throws Exception {
	    log.info("/board/insert : " + boardto.toString());

	    boolean result = boardService.insert(boardto);

	    if (result == false) {
	     
	        rttr.addFlashAttribute("msg", "게시글 입력이 실패하였습니다.");
	    } else {
	        rttr.addFlashAttribute("msg", "게시글 입력이 성공하였습니다.");
	        rttr.addAttribute("writer", boardto.getWriter()); 
	    }
	    return "redirect:/board/list";
	}

	
	@GetMapping(value = "/board/list")
	public String boardList(Model model) throws Exception {
		List<BoardDTO> list = boardService.list();
		if (list == null || list.size() <= 0) {
			return "board/fail";
		}

	
		model.addAttribute("boardList", list);

		return "board/list";
	}

	// 선택된 게시글 요청
	@GetMapping(value = "/board/select")
	public String boardselect(BoardDTO boardDTO, Model model) throws Exception {
		if (boardDTO.getBoardNo() == 0) {
			return "board/fail";
		}

		boardDTO = boardService.select(boardDTO);
		if(boardDTO == null) {
			return "board/fail";
		}

		model.addAttribute("boardDTO", boardDTO);
		return "board/select";
	}
	
	// 선택된 게시슬 삭제
	
	@GetMapping(value = "/board/delete")
	public String boarddelete(BoardDTO boardDTO, Model model) throws Exception {
		if (boardDTO.getBoardNo() == 0) {
			return "board/fail";
		}

		boolean reuslt =boardService.delete(boardDTO);
		if(reuslt == false) {
			return "board/fail";
		}

		model.addAttribute("boardDTO", boardDTO);
		return "board/success";
	}
	
	//게시판 수정 폼 화면 요청
	@RequestMapping(value = "/board/updateform", method = RequestMethod.GET)
	// http://localhost:8080/board/insertForm
	public String boardupdateForm(BoardDTO boardDTO, Model model) throws Exception {
		if (boardDTO.getBoardNo() == 0) {
			return "board/fail";
		}
		boardDTO = boardService.select(boardDTO);
		model.addAttribute("boardDTO", boardDTO);
		log.info("board/update");
		return "board/update";
	};
	// 선택된 게시글 수정
	@RequestMapping(value = "/board/update", method = RequestMethod.POST)
	// http://localhost:8080/board/insertForm
	public  String boardupdate(BoardDTO boardDTO, Model model) throws Exception {
		if (boardDTO.getBoardNo() == 0) {
			return "board/fail";
		}
		boolean reuslt = boardService.update(boardDTO);
		if(reuslt == false) {
			return "board/fail";
		}

		model.addAttribute("boardDTO", boardDTO);
		return "board/success";
	}
	
};