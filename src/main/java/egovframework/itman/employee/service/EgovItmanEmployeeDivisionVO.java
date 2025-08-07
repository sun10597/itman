package egovframework.itman.employee.service;

import java.io.Serializable;
import java.util.Date;

/**
 * 부서 정보 VO (Value Object)
 * 
 * @author
 * @since 2025.08.07
 * @version 1.0
 */
public class EgovItmanEmployeeDivisionVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 부서 식별자(기본키) */
    private String divIdx;

    /** 그룹 식별자 (필요에 따라) */
    private String groIdx;

    /** 부서명 */
    private String divName;

    /** 부서 코드번호 */
    private String divCode;

    /** 사용 여부 (Y/N) */
    private String useYn;

    /** 등록일 */
    private Date regDate;

    /** 등록자 ID */
    private String regIdx;

    /** 수정일 */
    private Date modDate;

    /** 수정자 ID */
    private String modIdx;

    /** 삭제 여부 (Y/N) */
    private String delYn;

    /** 삭제자 ID */
    private String delIdx;

    /** 삭제일 */
    private Date delDate;

    // --- Getter / Setter ---

    public String getDivIdx() {
        return divIdx;
    }

    public void setDivIdx(String divIdx) {
        this.divIdx = divIdx;
    }

    public String getGroIdx() {
        return groIdx;
    }

    public void setGroIdx(String groIdx) {
        this.groIdx = groIdx;
    }

    public String getDivName() {
        return divName;
    }

    public void setDivName(String divName) {
        this.divName = divName;
    }

    public String getDivCode() {
        return divCode;
    }

    public void setDivCode(String divCode) {
        this.divCode = divCode;
    }

    public String getUseYn() {
        return useYn;
    }

    public void setUseYn(String useYn) {
        this.useYn = useYn;
    }

    public Date getRegDate() {
        return regDate;
    }

    public void setRegDate(Date regDate) {
        this.regDate = regDate;
    }

    public String getRegIdx() {
        return regIdx;
    }

    public void setRegIdx(String regIdx) {
        this.regIdx = regIdx;
    }

    public Date getModDate() {
        return modDate;
    }

    public void setModDate(Date modDate) {
        this.modDate = modDate;
    }

    public String getModIdx() {
        return modIdx;
    }

    public void setModIdx(String modIdx) {
        this.modIdx = modIdx;
    }

    public String getDelYn() {
        return delYn;
    }

    public void setDelYn(String delYn) {
        this.delYn = delYn;
    }

    public String getDelIdx() {
        return delIdx;
    }

    public void setDelIdx(String delIdx) {
        this.delIdx = delIdx;
    }

    public Date getDelDate() {
        return delDate;
    }

    public void setDelDate(Date delDate) {
        this.delDate = delDate;
    }
}
