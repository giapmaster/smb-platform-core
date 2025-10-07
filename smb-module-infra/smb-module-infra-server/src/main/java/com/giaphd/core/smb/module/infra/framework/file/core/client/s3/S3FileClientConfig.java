package com.giaphd.core.smb.module.infra.framework.file.core.client.s3;

import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClientConfig;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;

/**
 * S3 File client configuration class
 *
 * @author Taro path source code
 */
@Data
public class S3FileClientConfig implements FileClientConfig {

    public static final String ENDPOINT_QINIU = "qiniucs.com";
    public static final String ENDPOINT_ALIYUN = "aliyuncs.com";
    public static final String ENDPOINT_TENCENT = "myqcloud.com";
    public static final String ENDPOINT_VOLCES = "volces.com"; // Volcanic clouds (bytes)

    /**
     * Node address
     * 1. MinIO:https://www.iocoder.cn/Spring-Boot/MinIO ã€‚For example,http://127.0.0.1:9000
     * 2. é˜¿é‡Œäº‘:https://help.aliyun.com/document_detail/31837.html
     * 3. è…¾è®¯äº‘:https://cloud.tencent.com/document/product/436/6224
     * 4. ä¸ƒç‰›äº‘:https://developer.qiniu.com/kodo/4088/s3-access-domainname
     * 5. åŽä¸ºäº‘:https://console.huaweicloud.com/apiexplorer/#/endpoint/OBS
     * 6. ç«å±±äº‘:https://www.volcengine.com/docs/6349/107356
     */
    @NotNull(message = "endpoint Can't be empty")
    private String endpoint;
    /**
     * Custom domain name
     * 1. MinIO:é€šè¿‡ Nginx Configuration
     * 2. é˜¿é‡Œäº‘:https://help.aliyun.com/document_detail/31836.html
     * 3. è…¾è®¯äº‘:https://cloud.tencent.com/document/product/436/11142
     * 4. ä¸ƒç‰›äº‘:https://developer.qiniu.com/kodo/8556/set-the-custom-source-domain-name
     * 5. åŽä¸ºäº‘:https://support.huaweicloud.com/usermanual-obs/obs_03_0032.html
     * 6. ç«å±±äº‘:https://www.volcengine.com/docs/6349/128983
     */
    @URL(message = "domain Must be URL Format")
    private String domain;
    /**
     * storage Bucket
     */
    @NotNull(message = "bucket Can't be empty")
    private String bucket;

    /**
     * access Key
     * 1. MinIO:https://www.iocoder.cn/Spring-Boot/MinIO
     * 2. é˜¿é‡Œäº‘:https://ram.console.aliyun.com/manage/ak
     * 3. è…¾è®¯äº‘:https://console.cloud.tencent.com/cam/capi
     * 4. ä¸ƒç‰›äº‘:https://portal.qiniu.com/user/key
     * 5. åŽä¸ºäº‘:https://support.huaweicloud.com/qs-obs/obs_qs_0005.html
     * 6. ç«å±±äº‘:https://console.volcengine.com/iam/keymanage/
     */
    @NotNull(message = "accessKey Can't be empty")
    private String accessKey;
    /**
     * access Secret
     */
    @NotNull(message = "accessSecret Can't be empty")
    private String accessSecret;

    /**
     * Whether to enable PathStyle access
     */
    @NotNull(message = "enablePathStyleAccess Can't be empty")
    private Boolean enablePathStyleAccess;

    /**
     * æ˜¯å¦å…¬å¼€access
     *
     * true:å…¬å¼€accessï¼Œæ‰€æœ‰äººéƒ½å¯ä»¥access
     * false:ç§æœ‰accessï¼Œåªæœ‰Configurationçš„ accessKey æ‰å¯ä»¥access
     */
    @NotNull(message = "æ˜¯å¦å…¬å¼€accessCan't be empty")
    private Boolean enablePublicAccess;

    @SuppressWarnings("RedundantIfStatement")
    @AssertTrue(message = "domain Can't be empty")
    @JsonIgnore
    public boolean isDomainValid() {
        // If it is Qiniu, you must bring it with domain
        if (StrUtil.contains(endpoint, ENDPOINT_QINIU) && StrUtil.isEmpty(domain)) {
            return false;
        }
        return true;
    }

}

