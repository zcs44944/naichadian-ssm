package com.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.NewsinfoMapper;
import com.model.Newsinfo;
import com.util.PageBean;

/**
 * 新闻公告Service实现类
 */
@Service
public class NewsinfoServiceImpl implements NewsinfoService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private NewsinfoMapper newsinfoMapper;

	/**
	 * 查询新闻公告记录数
	 * 
	 * @param newsinfo
	 * @return
	 */
	public int getCount(Newsinfo newsinfo) {
		Map<String, Object> map = getQueryMap(newsinfo, null);
		return newsinfoMapper.getCount(map);
	}

	/**
	 * 查询所有新闻公告
	 * 
	 * @return
	 */
	public List<Newsinfo> queryNewsinfoList(Newsinfo newsinfo, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(newsinfo, page);
		List<Newsinfo> list = newsinfoMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param newsinfo
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Newsinfo newsinfo, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (newsinfo != null) {
			map.put("id", newsinfo.getId());
			map.put("title", newsinfo.getTitle());
			map.put("gtype", newsinfo.getGtype());
			map.put("pdateStart", newsinfo.getPdateStart());
			map.put("pdateEnd", newsinfo.getPdateEnd());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存新闻公告
	 * 
	 * @param newsinfo
	 * @return
	 */
	public int insertNewsinfo(Newsinfo newsinfo) throws Exception {
		return newsinfoMapper.insertNewsinfo(newsinfo);
	}

	/**
	 * 删除新闻公告
	 * 
	 * @param id
	 * @return
	 */
	public int deleteNewsinfo(int id) throws Exception {
		return newsinfoMapper.deleteNewsinfo(id);
	}

	/**
	 * 更新新闻公告
	 * 
	 * @param newsinfo
	 * @return
	 */
	public int updateNewsinfo(Newsinfo newsinfo) throws Exception {
		return newsinfoMapper.updateNewsinfo(newsinfo);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Newsinfo queryNewsinfoById(int id) throws Exception {
		return newsinfoMapper.queryNewsinfoById(id);
	}
}
