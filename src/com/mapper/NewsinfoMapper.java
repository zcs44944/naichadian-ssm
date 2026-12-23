package com.mapper;

import com.model.Newsinfo;
import java.util.List;
import java.util.Map;

public interface NewsinfoMapper {
	/**
	 * 查询所有新闻公告
	 * 
	 * @return
	 */
	public List<Newsinfo> query(Map<String, Object> inputParam);

	/**
	 * 查询新闻公告记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 保存新闻公告
	 * 
	 * @param newsinfo
	 * @return
	 */
	public int insertNewsinfo(Newsinfo newsinfo);

	/**
	 * 删除新闻公告
	 * 
	 * @param id
	 * @return
	 */
	public int deleteNewsinfo(int id);

	/**
	 * 更新新闻公告
	 * 
	 * @param newsinfo
	 * @return
	 */
	public int updateNewsinfo(Newsinfo newsinfo);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Newsinfo queryNewsinfoById(int id);
}
