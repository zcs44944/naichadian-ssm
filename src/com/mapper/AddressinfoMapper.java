package com.mapper;

import com.model.Addressinfo;
import java.util.List;
import java.util.Map;

public interface AddressinfoMapper {
	/**
	 * 查询所有地址信息
	 * 
	 * @return
	 */
	public List<Addressinfo> query(Map<String, Object> inputParam);

	/**
	 * 查询地址信息记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 保存地址信息
	 * 
	 * @param addressinfo
	 * @return
	 */
	public int insertAddressinfo(Addressinfo addressinfo);

	/**
	 * 删除地址信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteAddressinfo(int id);

	/**
	 * 更新地址信息
	 * 
	 * @param addressinfo
	 * @return
	 */
	public int updateAddressinfo(Addressinfo addressinfo);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Addressinfo queryAddressinfoById(int id);
}
