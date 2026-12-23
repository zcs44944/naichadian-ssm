package com.service;

import java.util.List;
import com.model.Addressinfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import com.util.PageBean;
import java.util.Map;
import com.mapper.AddressinfoMapper;

/**
 * 地址信息Service实现类
 */
@Service
public class AddressinfoServiceImpl implements AddressinfoService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private AddressinfoMapper addressinfoMapper;

	/**
	 * 查询地址信息记录数
	 * 
	 * @param addressinfo
	 * @return
	 */
	public int getCount(Addressinfo addressinfo) {
		Map<String, Object> map = getQueryMap(addressinfo, null);
		return addressinfoMapper.getCount(map);
	}

	/**
	 * 查询所有地址信息
	 * 
	 * @return
	 */
	public List<Addressinfo> queryAddressinfoList(Addressinfo addressinfo, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(addressinfo, page);
		List<Addressinfo> list = addressinfoMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param addressinfo
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Addressinfo addressinfo, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (addressinfo != null) {
			map.put("id", addressinfo.getId());
			map.put("uid", addressinfo.getUid());
			map.put("defaults", addressinfo.getDefaults());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存地址信息
	 * 
	 * @param addressinfo
	 * @return
	 */
	public int insertAddressinfo(Addressinfo addressinfo) throws Exception {
		return addressinfoMapper.insertAddressinfo(addressinfo);
	}

	/**
	 * 删除地址信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteAddressinfo(int id) throws Exception {
		return addressinfoMapper.deleteAddressinfo(id);
	}

	/**
	 * 更新地址信息
	 * 
	 * @param addressinfo
	 * @return
	 */
	public int updateAddressinfo(Addressinfo addressinfo) throws Exception {
		return addressinfoMapper.updateAddressinfo(addressinfo);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Addressinfo queryAddressinfoById(int id) throws Exception {
		return addressinfoMapper.queryAddressinfoById(id);
	}
}
