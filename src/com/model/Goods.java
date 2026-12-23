package com.model;

/**
 * 商品信息Model类
 */
public class Goods {
	public Goods() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 商品编号
	 */
	private String bianhao;
	/**
	 * 商品名称
	 */
	private String name;
	/**
	 * 类别
	 */
	private Integer cid;
	/**
	 * 中杯
	 */
	private Integer origprice;
	/**
	 * 大杯
	 */
	private Integer nowprice;
	/**
	 * 商品图片
	 */
	private String goodsimg;
	/**
	 * 商品详情
	 */
	private String gooddes;
	/**
	 * 上下架
	 */
	private String saleflag;
	/**
	 * 删除标识
	 */
	private String delflag;
	/**
	 * 库存
	 */
	private Integer kucun;

	private String qname;

	private Integer quantity;
	private Integer gid;

	private Category categoryVO;

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Integer getGid() {
		return gid;
	}

	public void setGid(Integer gid) {
		this.gid = gid;
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getBianhao() {
		return this.bianhao;
	}

	public void setBianhao(String bianhao) {
		this.bianhao = bianhao;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getCid() {
		return this.cid;
	}

	public void setCid(Integer cid) {
		this.cid = cid;
	}

	public Integer getOrigprice() {
		return this.origprice;
	}

	public void setOrigprice(Integer origprice) {
		this.origprice = origprice;
	}

	public Integer getNowprice() {
		return this.nowprice;
	}

	public void setNowprice(Integer nowprice) {
		this.nowprice = nowprice;
	}

	public String getGoodsimg() {
		return this.goodsimg;
	}

	public void setGoodsimg(String goodsimg) {
		this.goodsimg = goodsimg;
	}

	public String getGooddes() {
		return this.gooddes;
	}

	public void setGooddes(String gooddes) {
		this.gooddes = gooddes;
	}

	public String getSaleflag() {
		return this.saleflag;
	}

	public void setSaleflag(String saleflag) {
		this.saleflag = saleflag;
	}

	public String getDelflag() {
		return this.delflag;
	}

	public void setDelflag(String delflag) {
		this.delflag = delflag;
	}

	public Integer getKucun() {
		return this.kucun;
	}

	public void setKucun(Integer kucun) {
		this.kucun = kucun;
	}

	public Category getCategoryVO() {
		return this.categoryVO;
	}

	public void setCategoryVO(Category categoryVO) {
		this.categoryVO = categoryVO;
	}

	public String getQname() {
		return qname;
	}

	public void setQname(String qname) {
		this.qname = qname;
	}

}
