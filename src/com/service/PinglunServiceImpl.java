package com.service;

import java.util.List;
import com.model.Pinglun;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import com.util.PageBean;
import java.util.Map;
import com.mapper.PinglunMapper;

/**
 * 评论信息Service实现类
 */
@Service
public class PinglunServiceImpl implements PinglunService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private PinglunMapper pinglunMapper;

	/**
	 * 查询评论信息记录数
	 * 
	 * @param pinglun
	 * @return
	 */
	public int getCount(Pinglun pinglun) {
		Map<String, Object> map = getQueryMap(pinglun, null);
		return pinglunMapper.getCount(map);
	}

	/**
	 * 查询所有评论信息
	 * 
	 * @return
	 */
	public List<Pinglun> queryPinglunList(Pinglun pinglun, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(pinglun, page);
		List<Pinglun> list = pinglunMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param pinglun
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Pinglun pinglun, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (pinglun != null) {
			map.put("id", pinglun.getId());
			map.put("uid", pinglun.getUid());
			map.put("gid", pinglun.getGid());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存评论信息
	 * 
	 * @param pinglun
	 * @return
	 */
	public int insertPinglun(Pinglun pinglun) throws Exception {
		return pinglunMapper.insertPinglun(pinglun);
	}

	/**
	 * 删除评论信息
	 * 
	 * @param id
	 * @return
	 */
	public int deletePinglun(int id) throws Exception {
		return pinglunMapper.deletePinglun(id);
	}

	/**
	 * 更新评论信息
	 * 
	 * @param pinglun
	 * @return
	 */
	public int updatePinglun(Pinglun pinglun) throws Exception {
		return pinglunMapper.updatePinglun(pinglun);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Pinglun queryPinglunById(int id) throws Exception {
		return pinglunMapper.queryPinglunById(id);
	}
}
