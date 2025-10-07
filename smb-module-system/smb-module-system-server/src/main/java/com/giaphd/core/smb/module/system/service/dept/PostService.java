package com.giaphd.core.smb.module.system.service.dept;

import java.util.Collection;
import java.util.List;

import org.springframework.lang.Nullable;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.dept.vo.post.PostPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.dept.vo.post.PostSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.dept.PostDO;

/**
 * post Service interface
 *
 * @author Taro path source code
 */
public interface PostService {

    /**
     * createpost
     *
     * @param createReqVO postinformation
     * @return postserial number
     */
    Long createPost(PostSaveReqVO createReqVO);

    /**
     * renewpost
     *
     * @param updateReqVO postinformation
     */
    void updatePost(PostSaveReqVO updateReqVO);

    /**
     * deletepostinformation
     *
     * @param id postserial number
     */
    void deletePost(Long id);

    /**
     * Batch Deletepostinformation
     *
     * @param ids postNumbered array
     */
    void deletePostList(List<Long> ids);

    /**
     * getpostList
     *
     * @param ids postNumbered array
     * @return Department list
     */
    List<PostDO> getPostList(@Nullable Collection<Long> ids);

    /**
     * getsymbolcombinestripPartsofpostList
     *
     * @param ids postNumbered array。If empty, no filtering
     * @param statuses Status array。If empty, no filtering
     * @return Department list
     */
    List<PostDO> getPostList(@Nullable Collection<Long> ids,
                             @Nullable Collection<Integer> statuses);

    /**
     * getpostPagination list
     *
     * @param reqVO Pagination conditions
     * @return Department paging list
     */
    PageResult<PostDO> getPostPage(PostPageReqVO reqVO);

    /**
     * getpostinformation
     *
     * @param id postserial number
     * @return postinformation
     */
    PostDO getPost(Long id);

    /**
     * checkpostWewhetherhaveeffect。The following situations are deemed invalid:
     * 1. postserial numberDoes not exist
     * 2. postquiltbanuse
     *
     * @param ids postNumbered array
     */
    void validatePostList(Collection<Long> ids);

}
