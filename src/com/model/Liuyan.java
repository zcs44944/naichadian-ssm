package com.model;

/**
 * 分享信息Model类
 */
public class Liuyan {
	public Liuyan() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 分享内容
	 */
	private String liuyan;
	/**
	 * 分享时间
	 */
	private String lysj;
	/**
	 * 用户
	 */
	private Integer uid;

	private Userinfo userinfoVO;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getLiuyan() {
		return this.liuyan;
	}

	public void setLiuyan(String liuyan) {
		this.liuyan = liuyan;
	}

	public String getLysj() {
		return this.lysj;
	}

	public void setLysj(String lysj) {
		this.lysj = lysj;
	}

	public Integer getUid() {
		return this.uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public Userinfo getUserinfoVO() {
		return this.userinfoVO;
	}

	public void setUserinfoVO(Userinfo userinfoVO) {
		this.userinfoVO = userinfoVO;
	}
}
