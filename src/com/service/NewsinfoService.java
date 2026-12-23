package com.service;

import java.util.List;
import com.util.PageBean;
import com.model.Newsinfo;

/**
 * 新闻公告Service接口
 */
public interface NewsinfoService {
	/**
	 * 查询新闻公告记录数
	 * 
	 * @param newsinfo
	 * @return
	 */
	public int getCount(Newsinfo newsinfo);

	/**
	 * 查询所有新闻公告
	 * 
	 * @return
	 */
	public List<Newsinfo> queryNewsinfoList(Newsinfo newsinfo, PageBean page) throws Exception;

	/**
	 * 保存新闻公告
	 * 
	 * @param newsinfo
	 * @return
	 */
	public int insertNewsinfo(Newsinfo newsinfo) throws Exception;

	/**
	 * 删除新闻公告
	 * 
	 * @param id
	 * @return
	 */
	public int deleteNewsinfo(int id) throws Exception;

	/**
	 * 更新新闻公告
	 * 
	 * @param newsinfo
	 * @return
	 */
	public int updateNewsinfo(Newsinfo newsinfo) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Newsinfo queryNewsinfoById(int id) throws Exception;
}
