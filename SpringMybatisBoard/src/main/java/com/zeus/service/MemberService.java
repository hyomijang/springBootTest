package com.zeus.service;

import java.util.List;

import com.zeus.domain.Member;


//상수 , 추상 메소드 
public interface MemberService {
	//insert
	public boolean insert(Member member) throws Exception;
	//list
	public List<Member> list() throws Exception;
	//update
	public boolean update(Member member) throws Exception;
	//delete
	public boolean deleteMember(Member member) throws Exception;
	//select
	public Member selectMember(Member member) throws Exception;
	
	
}