package com.model;

/**
 * 用户信息Model类
 */
public class Userinfo {
	public Userinfo() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 用户名
	 */
	private String uname;
	/**
	 * 密码
	 */
	private String upwd;
	/**
	 * 电话
	 */
	private String tel;
	/**
	 * 状态
	 */
	private String state;
	/**
	 * 删除标识
	 */
	private Integer delflag;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUname() {
		return this.uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getUpwd() {
		return this.upwd;
	}

	public void setUpwd(String upwd) {
		this.upwd = upwd;
	}

	public String getTel() {
		return this.tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getState() {
		return this.state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Integer getDelflag() {
		return this.delflag;
	}

	public void setDelflag(Integer delflag) {
		this.delflag = delflag;
	}
}
