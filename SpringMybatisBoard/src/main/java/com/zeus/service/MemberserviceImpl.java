package com.zeus.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.zeus.domain.Member;
import com.zeus.domain.MemberAuth;
import com.zeus.mapper.MemberMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j 
@Service
public class MemberserviceImpl implements MemberService {

	@Autowired
	private MemberMapper mapper;

	@Override
	@Transactional
	public boolean insert(Member member) throws Exception {
		if (member == null || member.getUserId() == null || member.getUserId().isEmpty() 
				|| member.getUserPw() == null || member.getUserPw().isEmpty()) {
			return false;
		}
		log.info(" MemberserviceImpl 1=" + member.toString());
		int count = mapper.insertMember(member);
		log.info(" MemberserviceImpl 2=" + member.toString());
		
		MemberAuth memberauth = new MemberAuth();
		memberauth.setUserNo(member.getUserNo());
		memberauth.setAuth("Role_user");
		mapper.insertAuth(memberauth);
		
		return count != 0;
	}

	@Override
	@Transactional
	public List<Member> list() throws Exception {
		return mapper.list();
	}

	@Override
	@Transactional
	public boolean update(Member member) throws Exception {
		int count = mapper.updateMember(member);
		
		mapper.deleteAuth(member);
		
		List<MemberAuth> authList = member.getAuthList();
		
		if (authList != null) {
			for (MemberAuth memberAuth : authList) {
				if (memberAuth.getAuth() == null || memberAuth.getAuth().trim().length() == 0) {
					continue;
				}
				memberAuth.setUserNo(member.getUserNo());
				mapper.insertAuth(memberAuth);
			}
		}
		return count != 0; 
	}

	@Override
	@Transactional
	public boolean deleteMember(Member member) throws Exception {
		int count = mapper.deleteMember(member);
		return count != 0;
	}

	@Override
	public Member selectMember(Member member) throws Exception {
		return mapper.selectMember(member);
	}
}