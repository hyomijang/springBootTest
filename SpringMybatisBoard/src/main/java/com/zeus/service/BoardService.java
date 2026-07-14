package com.zeus.service;

import java.util.List;
import com.zeus.dto.BoardDTO;


//상수 , 추상 메소드 
public interface BoardService {
	// insert
	public boolean insert(BoardDTO boarddto) throws Exception;

	// select
	public BoardDTO select(BoardDTO boarddto) throws Exception;

	// update
	public boolean update(BoardDTO boarddto) throws Exception;

	// delete
	public boolean delete(BoardDTO boarddto) throws Exception;
	
	// list
		public List<BoardDTO> list() throws Exception;
}