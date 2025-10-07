package com.giaphd.core.smb.module.infra.framework.file.core.client;

/**
 * File Client
 *
 * @author Taro path source code
 */
public interface FileClient {

    /**
     * Obtain client number
     *
     * @return Client number
     */
    Long getId();

    /**
     * Upload file
     *
     * @param content File Stream
     * @param path    Relative path
     * @return The full path, i.e. HTTP Access address
     * @throws Exception Upload fileæ—¶ï¼ŒæŠ›å‡º Exception abnormal
     */
    String upload(byte[] content, String path, String type) throws Exception;

    /**
     * Delete files
     *
     * @param path Relative path
     * @throws Exception Delete filesæ—¶ï¼ŒæŠ›å‡º Exception abnormal
     */
    void delete(String path) throws Exception;

    /**
     * Obtain the contents of the file
     *
     * @param path Relative path
     * @return Contents of the file
     */
    byte[] getContent(String path) throws Exception;

    // ========== File signature, currently only S3 support ==========

    /**
     * Obtain the file pre-signed address for uploading
     *
     * @param path Relative path
     * @return File pre-signature address
     */
    default String presignPutUrl(String path) {
        throw new UnsupportedOperationException("ä¸supportçš„æ“ä½œ");
    }

    /**
     * ç”ŸæˆFile pre-signature addressï¼Œç”¨äºŽè¯»å–
     *
     * @param url å®Œæ•´çš„æ–‡ä»¶Access address
     * @param expirationSeconds Access validity period, unit to seconds
     * @return File pre-signature address
     */
    default String presignGetUrl(String url, Integer expirationSeconds) {
        throw new UnsupportedOperationException("ä¸supportçš„æ“ä½œ");
    }

}

