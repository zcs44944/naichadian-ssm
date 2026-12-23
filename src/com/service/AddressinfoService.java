package com.service;

import java.util.List;
import com.util.PageBean;
import com.model.Addressinfo;

/**
 * 地址信息Service接口
 */
public interface AddressinfoService {
	/**
	 * 查询地址信息记录数
	 * 
	 * @param addressinfo
	 * @return
	 */
	public int getCount(Addressinfo addressinfo);

	/**
	 * 查询所有地址信息
	 * 
	 * @return
	 */
	public List<Addressinfo> queryAddressinfoList(Addressinfo addressinfo, PageBean page) throws Exception;

	/**
	 * 保存地址信息
	 * 
	 * @param addressinfo
	 * @return
	 */
	public int insertAddressinfo(Addressinfo addressinfo) throws Exception;

	/**
	 * 删除地址信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteAddressinfo(int id) throws Exception;

	/**
	 * 更新地址信息
	 * 
	 * @param addressinfo
	 * @return
	 */
	public int updateAddressinfo(Addressinfo addressinfo) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Addressinfo queryAddressinfoById(int id) throws Exception;
}
