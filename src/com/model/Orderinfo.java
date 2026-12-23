package com.model;

/**
 * 订单信息Model类
 */
public class Orderinfo {
	public Orderinfo() {
	}

	public static final int ORDERSTATE_NOPAY = 1; // 待支付
	public static final int ORDERSTATE_PAY = 2; // 待发货
	public static final int ORDERSTATE_YFH = 3; // 已发货
	public static final int ORDERSTATE_WC = 4; // 已完成

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 订单编号
	 */
	private String orderno;
	/**
	 * 用户
	 */
	private Integer uid;
	/**
	 * 订单金额
	 */
	private Integer totalmoney;
	/**
	 * 实际支付
	 */
	private Integer realmoney;
	/**
	 * 订单状态
	 */
	private Integer orderstate;
	/**
	 * 支付方式
	 */
	private String paytype;
	/**
	 * 收货人
	 */
	private String uname;
	/**
	 * 收货地址
	 */
	private String address;
	/**
	 * 电话
	 */
	private String tel;
	/**
	 * 快递单号
	 */
	private String kdno;
	/**
	 * 快递公司
	 */
	private String kdname;
	/**
	 * 是否评论
	 */
	private Integer appraise;
	/**
	 * 发货时间
	 */
	private String fhdate;
	/**
	 * 下单时间
	 */
	private String shdate;
	private Userinfo userinfoVO;
	private String stateStr;
	private String payStr;

	public String getPayStr() {
		if ("alipay".equals(paytype)) {
			payStr = "支付宝";
		}
		if ("wxpay".equals(paytype)) {
			payStr = "微信";
		}
		return payStr;
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getOrderno() {
		return this.orderno;
	}

	public void setOrderno(String orderno) {
		this.orderno = orderno;
	}

	public Integer getUid() {
		return this.uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public Integer getTotalmoney() {
		return this.totalmoney;
	}

	public void setTotalmoney(Integer totalmoney) {
		this.totalmoney = totalmoney;
	}

	public Integer getRealmoney() {
		return this.realmoney;
	}

	public void setRealmoney(Integer realmoney) {
		this.realmoney = realmoney;
	}

	public Integer getOrderstate() {
		return this.orderstate;
	}

	public void setOrderstate(Integer orderstate) {
		this.orderstate = orderstate;
	}

	public String getPaytype() {
		return this.paytype;
	}

	public void setPaytype(String paytype) {
		this.paytype = paytype;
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

	public String getKdno() {
		return this.kdno;
	}

	public void setKdno(String kdno) {
		this.kdno = kdno;
	}

	public String getKdname() {
		return this.kdname;
	}

	public void setKdname(String kdname) {
		this.kdname = kdname;
	}

	public Integer getAppraise() {
		return this.appraise;
	}

	public void setAppraise(Integer appraise) {
		this.appraise = appraise;
	}

	public String getFhdate() {
		return this.fhdate;
	}

	public void setFhdate(String fhdate) {
		this.fhdate = fhdate;
	}

	public String getShdate() {
		return this.shdate;
	}

	public void setShdate(String shdate) {
		this.shdate = shdate;
	}

	public Userinfo getUserinfoVO() {
		return this.userinfoVO;
	}

	public void setUserinfoVO(Userinfo userinfoVO) {
		this.userinfoVO = userinfoVO;
	}

	public String getStateStr() {
		if (orderstate == ORDERSTATE_NOPAY) {
			stateStr = "待支付";
		}
		if (orderstate == ORDERSTATE_PAY) {
			stateStr = "待发货";
		}
		if (orderstate == ORDERSTATE_YFH) {
			stateStr = "已发货";
		}
		if (orderstate == ORDERSTATE_WC) {
			stateStr = "已完成";
		}
		return stateStr;
	}

}
