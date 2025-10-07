package com.giaphd.core.smb.module.infra.service.file;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.file.vo.file.FileCreateReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.file.vo.file.FilePageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.file.vo.file.FilePresignedUrlRespVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.file.FileDO;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/**
 * File service contract.
 *
 * @author Taro path source code
 */
public interface FileService {

    /**
     * Fetch files with pagination.
     *
     * @param pageReqVO pagination query
     * @return paginated files
     */
    PageResult<FileDO> getFilePage(FilePageReqVO pageReqVO);

    /**
     * Store a file and return its public URL.
     *
     * @param content   binary content
     * @param name      file name, optional
     * @param directory optional directory prefix
     * @param type      MIME type, optional
     * @return fully qualified URL
     */
    String createFile(@NotEmpty(message = "File content cannot be empty") byte[] content,
                      String name, String directory, String type);

    /**
     * Generate a pre-signed URL for uploading a file.
     *
     * @param name      file name
     * @param directory optional directory
     * @return upload and access URLs
     */
    FilePresignedUrlRespVO presignPutUrl(@NotEmpty(message = "File name cannot be empty") String name,
                                         String directory);

    /**
     * Generate a pre-signed URL for reading a file.
     *
     * @param url                original file URL
     * @param expirationSeconds  validity duration in seconds
     * @return pre-signed URL
     */
    String presignGetUrl(String url, Integer expirationSeconds);

    /**
     * Persist a file record based on the provided metadata.
     *
     * @param createReqVO create payload
     * @return generated identifier
     */
    Long createFile(FileCreateReqVO createReqVO);

    /**
     * Delete a single file.
     *
     * @param id record identifier
     */
    void deleteFile(Long id) throws Exception;

    /**
     * Delete multiple files.
     *
     * @param ids record identifiers
     */
    void deleteFileList(List<Long> ids) throws Exception;

    /**
     * Download file content from the storage backend.
     *
     * @param configId storage configuration identifier
     * @param path     relative file path
     * @return file bytes
     */
    byte[] getFileContent(Long configId, String path) throws Exception;

}
