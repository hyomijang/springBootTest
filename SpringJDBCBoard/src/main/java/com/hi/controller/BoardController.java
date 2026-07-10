package com.hi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hi.dto.BoardDTO;
import com.hi.service.BoardService;
import com.hi.service.BoardserviceImpl;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class BoardController {
	private final BoardserviceImpl boardserviceImpl;
	private BoardService boardService;

	@Autowired
	BoardController(BoardserviceImpl boardserviceImpl) {
		this.boardserviceImpl = boardserviceImpl;
		// [오류 수정 1] 원래 이 자리에 'this.boardService = boardserviceImpl;'이 없었습니다.
		// 이 코드가 없으면 /board/insert 실행 시 boardService가 null이라서 NullPointerException 에러가
		// 발생합니다.
		// 주입받은 boardserviceImpl을 boardService 변수에도 연결해 줍니다.
		this.boardService = boardserviceImpl;
	}

	// 게시판 입력창 화면
	@RequestMapping(value = "/board/insertForm", method = RequestMethod.GET)
	// http://localhost:8080/board/insertForm
	public String boardInsertForm(BoardDTO boarddto, Model model) {
		model.addAttribute("boarddto", boarddto);
		log.info("board/insertForm");
		return "board/insertForm";
	};

	// 게시판 입력저장 요청
	@RequestMapping(value = "/board/insert", method = RequestMethod.POST)
	public String boardInsert(BoardDTO boardto, Model model , RedirectAttributes rttr) throws Exception {
	    log.info("/board/insert : " + boardto.toString());

	    boolean result = boardService.insert(boardto);

	    if (result == false) {
	        // 💡 [순서 변경] 메시지를 먼저 담고 나서 리턴해야 합니다!
	        rttr.addFlashAttribute("msg", "게시글 입력이 실패하였습니다.");
	    } else {
	        rttr.addFlashAttribute("msg", "게시글 입력이 성공하였습니다.");
	        rttr.addAttribute("writer", boardto.getWriter()); 
	    }
	    return "redirect:/board/list";
	}

	// 게시판 리스트 요청
	@GetMapping(value = "/board/list")
	public String boardList(Model model) throws Exception {
		List<BoardDTO> list = boardserviceImpl.list();
		if (list == null || list.size() <= 0) {
			return "board/fail";
		}

		// [오류 수정 2] 기존 코드: model.addAttribute(list);
		// 이름을 지정하지 않고 list만 넘기면 JSP의 ${boardList}가 인식하지 못합니다.
		// 아래처럼 "boardList"라는 Key 이름을 명확하게 적어주어야 JSP 화면에 데이터가 출력됩니다.
		model.addAttribute("boardList", list);

		return "board/list";
	}

	// 선택된 게시글 요청
	@GetMapping(value = "/board/select")
	public String boardselect(BoardDTO boardDTO, Model model) throws Exception {
		if (boardDTO.getBoardNo() == 0) {
			return "board/fail";
		}

		boardDTO = boardserviceImpl.select(boardDTO);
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

		boolean reuslt = boardserviceImpl.delete(boardDTO);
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
		boardDTO = boardserviceImpl.select(boardDTO);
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
		boolean reuslt = boardserviceImpl.update(boardDTO);
		if(reuslt == false) {
			return "board/fail";
		}

		model.addAttribute("boardDTO", boardDTO);
		return "board/success";
	}
	
};