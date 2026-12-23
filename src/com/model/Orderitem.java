package com.model;

/**
 * 订单明细Model类
 */
public class Orderitem {
	public Orderitem() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 订单编号
	 */
	private Integer oid;
	/**
	 * 商品
	 */
	private Integer gid;
	/**
	 * 数量
	 */
	private Integer quantity;
	/**
	 * 单价
	 */
	private Integer price;
	/**
	 * 合计
	 */
	private Integer total;
	private Orderinfo orderinfoVO;
	private Goods goodsVO;
	private String msinfo;

	public String getMsinfo() {
		return msinfo;
	}

	public void setMsinfo(String msinfo) {
		this.msinfo = msinfo;
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getOid() {
		return this.oid;
	}

	public void setOid(Integer oid) {
		this.oid = oid;
	}

	public Integer getGid() {
		return this.gid;
	}

	public void setGid(Integer gid) {
		this.gid = gid;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Integer getPrice() {
		return this.price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public Integer getTotal() {
		return this.total;
	}

	public void setTotal(Integer total) {
		this.total = total;
	}

	public Orderinfo getOrderinfoVO() {
		return this.orderinfoVO;
	}

	public void setOrderinfoVO(Orderinfo orderinfoVO) {
		this.orderinfoVO = orderinfoVO;
	}

	public Goods getGoodsVO() {
		return this.goodsVO;
	}

	public void setGoodsVO(Goods goodsVO) {
		this.goodsVO = goodsVO;
	}
}
