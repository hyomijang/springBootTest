package com.zeus.domain;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest

public class BoardTest {

	@Test
	public void test1() {
//		Board board = new Board();
//		board.setBoardNo(10);
//		board.setTitle("kbj");
		Board board = Board.builder().boardNo(1)
				.content("kdh").writer("asd").COUNT(10).regDate(new Date()).title("asd").build();
		System.out.printf("%d %s \n", board.getBoardNo(), board.getTitle());
	}
	//@Test
	public void test2() {
//		Board board = new Board();
//		System.out.printf("%s \n", board);
	}
}
