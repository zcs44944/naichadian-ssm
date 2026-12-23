package com.service;

import java.util.List;
import com.model.Liuyan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import com.util.PageBean;
import java.util.Map;
import com.mapper.LiuyanMapper;

/**
 * 分享信息Service实现类
 */
@Service
public class LiuyanServiceImpl implements LiuyanService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private LiuyanMapper liuyanMapper;

	/**
	 * 查询分享信息记录数
	 * 
	 * @param liuyan
	 * @return
	 */
	public int getCount(Liuyan liuyan) {
		Map<String, Object> map = getQueryMap(liuyan, null);
		return liuyanMapper.getCount(map);
	}

	/**
	 * 查询所有分享信息
	 * 
	 * @return
	 */
	public List<Liuyan> queryLiuyanList(Liuyan liuyan, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(liuyan, page);
		List<Liuyan> list = liuyanMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param liuyan
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Liuyan liuyan, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (liuyan != null) {
			map.put("id", liuyan.getId());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存分享信息
	 * 
	 * @param liuyan
	 * @return
	 */
	public int insertLiuyan(Liuyan liuyan) throws Exception {
		return liuyanMapper.insertLiuyan(liuyan);
	}

	/**
	 * 删除分享信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteLiuyan(int id) throws Exception {
		return liuyanMapper.deleteLiuyan(id);
	}

	/**
	 * 更新分享信息
	 * 
	 * @param liuyan
	 * @return
	 */
	public int updateLiuyan(Liuyan liuyan) throws Exception {
		return liuyanMapper.updateLiuyan(liuyan);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Liuyan queryLiuyanById(int id) throws Exception {
		return liuyanMapper.queryLiuyanById(id);
	}
}
