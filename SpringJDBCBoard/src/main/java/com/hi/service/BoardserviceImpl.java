package com.hi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hi.domain.Board;
import com.hi.dto.BoardDTO;
import com.hi.repository.BoardRepo;

@Service
public class BoardserviceImpl implements BoardService {
	
	@Autowired
	private BoardRepo boardRepo;

	@Override
	@Transactional
	public boolean insert(BoardDTO boardto) throws Exception {
		if(boardto == null || boardto.getTitle() == null) {
			return false;
		}
		Board board = new Board();
		board.setTitle(boardto.getTitle());
		board.setWriter(boardto.getWriter());
		board.setContent(boardto.getContent());
		return boardRepo.insert(board);
	}

	@Override
	@Transactional(readOnly = true)
	public BoardDTO select(BoardDTO boardto) throws Exception {
		if(boardto.getBoardNo() <= 0 ) {
			return null;
		};
		Board board = new Board();
		board.setBoardNo(boardto.getBoardNo());
		Board board1 = boardRepo.select(board);
		
		boardto.setBoardNo(board1.getBoardNo());
		boardto.setTitle(board1.getTitle());
		boardto.setContent(board1.getContent());
		boardto.setRegDate(board1.getRegDate());
		boardto.setWriter(board1.getWriter());
		
		return boardto;
	}

	@Override
	@Transactional
	public boolean update(BoardDTO boardto) throws Exception {
		if(boardto.getBoardNo() <= 0 ) {
			return false;
		}
		Board board = new Board();
		board.setBoardNo(boardto.getBoardNo());
		board.setTitle(boardto.getTitle());
		board.setContent(boardto.getContent());
		board.setWriter(boardto.getWriter());
		return boardRepo.update(board);
	}

	@Override
	@Transactional
	public boolean delete(BoardDTO boardto) throws Exception {
		if(boardto.getBoardNo() <=0) {
			return false;
		}
		Board board = new Board();
		board.setBoardNo(boardto.getBoardNo());
		return boardRepo.delete(board);
	}

	@Override
	@Transactional
	public List<BoardDTO> list() throws Exception {
		List<Board> list = boardRepo.list();
		if(list.size() <= 0) {
			return null;
		}
		List<BoardDTO> list2 = new ArrayList<>();
		for (Board board : list) {
			BoardDTO boardDTO = new BoardDTO();
			boardDTO.setBoardNo(board.getBoardNo());
			
			// [오류 수정] 기존 코드: boardDTO.setContent(boardDTO.getContent());
			// 우측 괄호 안의 대상을 boardDTO가 아니라 DB 데이터인 'board'로 변경해야 정상적으로 값을 복사해옵니다.
			boardDTO.setContent(board.getContent());
			boardDTO.setRegDate(board.getRegDate());
			boardDTO.setTitle(board.getTitle());
			boardDTO.setWriter(board.getWriter());
			
			list2.add(boardDTO);
		}
		return list2;
	}
}