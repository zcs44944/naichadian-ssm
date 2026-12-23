package com.model;

/**
 * 新闻公告Model类
 */
public class Newsinfo {
	public Newsinfo() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 标题
	 */
	private String title;
	/**
	 * 内容
	 */
	private String contents;
	/**
	 * 发布时间
	 */
	private String pdate;
	private Integer gtype;
	private String pdateStart;
	private String pdateEnd;

	public Integer getGtype() {
		return gtype;
	}

	public void setGtype(Integer gtype) {
		this.gtype = gtype;
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContents() {
		return this.contents;
	}

	public void setContents(String contents) {
		this.contents = contents;
	}

	public String getPdate() {
		return this.pdate;
	}

	public void setPdate(String pdate) {
		this.pdate = pdate;
	}

	public String getPdateStart() {
		return this.pdateStart;
	}

	public void setPdateStart(String pdateStart) {
		this.pdateStart = pdateStart;
	}

	public String getPdateEnd() {
		return this.pdateEnd;
	}

	public void setPdateEnd(String pdateEnd) {
		this.pdateEnd = pdateEnd;
	}
}
