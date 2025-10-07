package com.fhs.trans.service;

import com.fhs.core.trans.vo.VO;

import java.util.ArrayList;
import java.util.List;

/**
 * Only those that implement this interface can automatically translate.
 * 
 * Why do we need to assign and paste this into the smb-common package? Because
 * AutoTransable belongs to the easy-trans-service package, it cannot be
 * conveniently used in the smb-module-xxx-api module.
 *
 * @author jackwang
 * @since 2020-05-19 10:26:15
 */
public interface AutoTransable<V extends VO> {

	/**
	 * Query a data list based on ids
	 *
	 * This method has deprecated. Please use selectByIds
	 *
	 * @param ids array of IDs
	 * @return data list
	 */
	@Deprecated
	default List<V> findByIds(List<? extends Object> ids) {
		return new ArrayList<>();
	}

	/**
	 * Query by ids
	 *
	 * @param ids array of numbers
	 * @return data list
	 */
	default List<V> selectByIds(List<? extends Object> ids) {
		return this.findByIds(ids);
	}

	/**
	 * Get all data in the db
	 *
	 * @return all data in the db
	 */
	default List<V> select() {
		return new ArrayList<>();
	}

	/**
	 * Get vo by id
	 *
	 * @param primaryValue id
	 * @return vo
	 */
	V selectById(Object primaryValue);

}

