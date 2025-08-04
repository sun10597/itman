package egovframework.itman.asset.log.service;

import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.member.service.EgovItmanMemberVO;

public class EgovItmanAssetLogVO {

	private String alIdx;
	private String assNameLog;
	private String assIdx;
	private String alType;
	private String alCat;
	private String alCont;
	private String alNote;
	private String regDate;
	private String regIdx;
	private String regIp;
	
	private EgovItmanMemberVO egovItmanMemberVO;
	private EgovItmanAssetVO egovItmanAssetVO;
	
	public EgovItmanMemberVO getEgovItmanMemberVO() {
		return egovItmanMemberVO;
	}

	public void setEgovItmanMemberVO(EgovItmanMemberVO egovItmanMemberVO) {
		this.egovItmanMemberVO = egovItmanMemberVO;
	}

	public EgovItmanAssetVO getEgovItmanAssetVO() {
		return egovItmanAssetVO;
	}

	public void setEgovItmanAssetVO(EgovItmanAssetVO egovItmanAssetVO) {
		this.egovItmanAssetVO = egovItmanAssetVO;
	}

	public String getAlIdx() {
		return alIdx;
	}

	public void setAlIdx(String alIdx) {
		this.alIdx = alIdx;
	}

	public String getAssNameLog() {
		return assNameLog;
	}

	public void setAssNameLog(String assNameLog) {
		this.assNameLog = assNameLog;
	}

	public String getAssIdx() {
		return assIdx;
	}

	public void setAssIdx(String assIdx) {
		this.assIdx = assIdx;
	}

	public String getAlType() {
		return alType;
	}

	public void setAlType(String alType) {
		this.alType = alType;
	}

	public String getAlCat() {
		return alCat;
	}

	public void setAlCat(String alCat) {
		this.alCat = alCat;
	}

	public String getAlCont() {
		return alCont;
	}

	public void setAlCont(String alCont) {
		this.alCont = alCont;
	}

	public String getAlNote() {
		return alNote;
	}

	public void setAlNote(String alNote) {
		this.alNote = alNote;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getRegIdx() {
		return regIdx;
	}

	public void setRegIdx(String regIdx) {
		this.regIdx = regIdx;
	}

	public String getRegIp() {
		return regIp;
	}

	public void setRegIp(String regIp) {
		this.regIp = regIp;
	}

}
