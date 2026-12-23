package com.model;

/**
 * 地址信息Model类
 */
public class Addressinfo {
	public Addressinfo() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 用户ID
	 */
	private Integer uid;
	/**
	 * 收货人
	 */
	private String uname;
	/**
	 * 收货地址
	 */
	private String address;
	/**
	 * 联系电话
	 */
	private String tel;
	/**
	 * 别名
	 */
	private String aliasname;
	/**
	 * 是否默认
	 */
	private Integer defaults = 0;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getUid() {
		return this.uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public String getUname() {
		return this.uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getTel() {
		return this.tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getAliasname() {
		return this.aliasname;
	}

	public void setAliasname(String aliasname) {
		this.aliasname = aliasname;
	}

	public Integer getDefaults() {
		return this.defaults;
	}

	public void setDefaults(Integer defaults) {
		this.defaults = defaults;
	}
}
