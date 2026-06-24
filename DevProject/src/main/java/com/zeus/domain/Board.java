package com.zeus.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

@Data
@ToString(exclude = {"regDate","COUNT"})
@Builder
public class Board implements Serializable, Comparable<Board> {

	private static final long serialVersionUID = 1L;
	// 멤버변수 (게시판)
	@NonNull
	private int boardNo;    //pk
	private String title;
	private String content;
	private String writer;
	private Date regDate;
	private  int COUNT;
	
	
	@Override
	public int compareTo(Board o) {
		return this.boardNo - o.boardNo;
	}


}
