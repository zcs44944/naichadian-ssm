package com.model;

/**
 * 评论信息Model类
 */
public class Pinglun {
	public Pinglun() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 商品
	 */
	private Integer gid;
	/**
	 * 用户
	 */
	private Integer uid;
	/**
	 * 分数
	 */
	private Integer fs;
	/**
	 * 评论内容
	 */
	private String plnr;
	/**
	 * 评论时间
	 */
	private String plsj;
	 
	private Goods goodsVO;
	private Userinfo userinfoVO;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getGid() {
		return this.gid;
	}

	public void setGid(Integer gid) {
		this.gid = gid;
	}

	public Integer getUid() {
		return this.uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public Integer getFs() {
		return this.fs;
	}

	public void setFs(Integer fs) {
		this.fs = fs;
	}

	public String getPlnr() {
		return this.plnr;
	}

	public void setPlnr(String plnr) {
		this.plnr = plnr;
	}

	public String getPlsj() {
		return this.plsj;
	}

	public void setPlsj(String plsj) {
		this.plsj = plsj;
	}

 

	public Goods getGoodsVO() {
		return this.goodsVO;
	}

	public void setGoodsVO(Goods goodsVO) {
		this.goodsVO = goodsVO;
	}

	public Userinfo getUserinfoVO() {
		return this.userinfoVO;
	}

	public void setUserinfoVO(Userinfo userinfoVO) {
		this.userinfoVO = userinfoVO;
	}
}
