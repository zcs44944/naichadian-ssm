package com.model;

/**
 * 商品分类Model类
 */
public class Category {
	public Category() {
	}

	/**
	 * id
	 */
	private Integer id;
	/**
	 * 名称
	 */
	private String name;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
