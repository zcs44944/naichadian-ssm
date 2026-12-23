package com.model;

/**
 * 购物车信息Model类
 */
public class Cartitem {
	public Cartitem() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 用户
	 */
	private Integer uid;
	/**
	 * 商品
	 */
	private Integer gid;
	/**
	 * 数量
	 */
	private Integer nums;
	/**
	 * 是否选中 0 未选中 1 选中
	 */
	private Integer checked;
	private Goods goodsVO;
	private Integer total;
	private Integer price;
	private String msinfo;

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public String getMsinfo() {
		return msinfo;
	}

	public void setMsinfo(String msinfo) {
		this.msinfo = msinfo;
	}

	public void setTotal(Integer total) {
		this.total = total;
	}

	public Integer getTotal() {
		int totalPrice = nums * price;
		return totalPrice;
	}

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

	public Integer getGid() {
		return this.gid;
	}

	public void setGid(Integer gid) {
		this.gid = gid;
	}

	public Integer getNums() {
		return this.nums;
	}

	public void setNums(Integer nums) {
		this.nums = nums;
	}

	public Goods getGoodsVO() {
		return this.goodsVO;
	}

	public void setGoodsVO(Goods goodsVO) {
		this.goodsVO = goodsVO;
	}

	public Integer getChecked() {
		return checked;
	}

	public void setChecked(Integer checked) {
		this.checked = checked;
	}

}
