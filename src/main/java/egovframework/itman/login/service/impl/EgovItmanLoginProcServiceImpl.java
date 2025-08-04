package egovframework.itman.login.service.impl;

import java.io.UnsupportedEncodingException;
import java.time.LocalDateTime;
import java.util.Random;

import javax.mail.MessagingException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import egovframework.itman.login.service.EgovItmanLoginProcService;
import egovframework.itman.login.service.EgovItmanMemberVO;
import egovframework.itman.login.service.EgovitmanEmailCodeVO;


@Service("egovItmanLoginProcService")
public class EgovItmanLoginProcServiceImpl implements EgovItmanLoginProcService{
	@Autowired
    private EgovItmanLoginProcServiceDAO egovItmanLoginProcServiceDAO;
	
	@Autowired
	private JavaMailSender mailSender;
	
	@Override
	public boolean isEmailExists(String memMail) {
		int count = egovItmanLoginProcServiceDAO.isEmailExists(memMail);
		return count > 0;
	}

	@Override
	public EgovitmanEmailCodeVO sendEmailCode(EgovItmanMemberVO vo, String mode) {
		String num = String.format("%04d", new Random().nextInt(10_000));
		
		EgovitmanEmailCodeVO pvo = new EgovitmanEmailCodeVO();
		pvo.setMemName(vo.getMemName());
		pvo.setEmail(vo.getMemMail());
		pvo.setEcNum(num);
		pvo.setEcMode(mode);
		pvo.setRegDate(LocalDateTime.now().toString());
		
		egovItmanLoginProcServiceDAO.insertEmailCode(pvo);
		
		try {
			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
			
			helper.setTo(vo.getMemMail());
			helper.setSubject("ITMan 아이티맨 " + mode + " 인증번호.");
			helper.setText(mode + " 인증번호 : " + "'" + num + "'"); // HTML 사용 시 true
			helper.setFrom(new InternetAddress("sunwoo4916000@naver.com", "ITMan 아이티맨")); // 보내는 사람 이름 포함
			
			mailSender.send(message);
		} catch(MessagingException | UnsupportedEncodingException e) {
			e.printStackTrace();
		}
			
			
//		SimpleMailMessage msg = new SimpleMailMessage();
//	    msg.setTo(vo.getMemMail());
//	    msg.setFrom("withsystem2012@gmail.com");
//	    msg.setSubject("ITman " + mode + " 인증번호입니다.");
//	    msg.setText("인증번호: " + num);
//	    mailSender.send(msg);
		
		
		return pvo;
	}
	
	@Override
    public int insertUser(EgovItmanMemberVO vo) {
        return egovItmanLoginProcServiceDAO.insertUser(vo);
    }

	@Override
	public EgovItmanMemberVO loginProc(String memMail, String memPw) {
		EgovItmanMemberVO vo = egovItmanLoginProcServiceDAO.selectUser(memMail);
		if(vo != null && new BCryptPasswordEncoder().matches(memPw, vo.getMemPw())) {
			return vo;
		}
		return null;
	}

	@Override
	public EgovItmanMemberVO findEmail(String memName, String memTel) {
		return egovItmanLoginProcServiceDAO.findEmail(memName, memTel);
	}

	@Override
	public EgovItmanMemberVO findPass(String memName, String memMail, String memTel) {
		return egovItmanLoginProcServiceDAO.findPass(memName, memMail, memTel);
	}

	@Override
	public EgovItmanMemberVO selectUserByIdx(String memMail) {
		return egovItmanLoginProcServiceDAO.selectUserByIdx(memMail);
	}

	@Override
	public int updateUserPw(String memIdx, String memPw) {
		return egovItmanLoginProcServiceDAO.updateUserPw(memIdx, memPw);
	}

	@Override
	public EgovItmanMemberVO mypageSelectUser(String memIdx) {
		return egovItmanLoginProcServiceDAO.mypageSelectUser(memIdx);
	}


}
