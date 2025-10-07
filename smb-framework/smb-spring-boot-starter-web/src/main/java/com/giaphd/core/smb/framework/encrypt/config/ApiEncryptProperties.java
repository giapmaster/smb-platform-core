package com.giaphd.core.smb.framework.encrypt.config;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * HTTP API encryption and decryption configuration
 *
 */
@ConfigurationProperties(prefix = "smb.api-encrypt")
@Validated
@Data
public class ApiEncryptProperties {

    /**
     * Is it enabled?
     */
    @NotNull(message = "Whether to enable cannot be empty")
    private Boolean enable;

    /**
	* Request header (response header) name
	*
	* 1. If this request header is not empty, it indicates that the request parameters have been encrypted by the front-end and need to be decrypted by the back-end.
	* 2. If this response header is not empty, it indicates that the response result has been encrypted by the back-end and needs to be decrypted by the front-end.
     */
    @NotEmpty(message = "The request header (response header) name cannot be empty")
    private String header = "X-Api-Encrypt";

    /**
     * Symmetric encryption algorithm, used for request/response encryption and decryption
     *
     * Currently supported
     * 【Symmetric encryption]:
     *      1. {@link cn.hutool.crypto.symmetric.SymmetricAlgorithm#AES}
     *      2. {@link cn.hutool.crypto.symmetric.SM4#ALGORITHM_NAME} (Need to develop it yourself, low cost)
     * 【Asymmetric encryption】
     *      1. {@link cn.hutool.crypto.asymmetric.AsymmetricAlgorithm#RSA}
     *      2. {@link cn.hutool.crypto.asymmetric.SM2} （Need to develop it yourself, low cost）
     *
     * @see <a href="https://help.aliyun.com/zh/ssl-certificate/what-are-a-public-key-and-a-private-key">What are public and private keys?？</a>
     */
    @NotEmpty(message = "Symmetric encryption algorithm cannot be empty")
    private String algorithm;

    /**
     * Requested decryption key
     *
     * Notice：
     * 1. If it is [symmetric encryption], the "backend" corresponds to the "key". Correspondingly, the "frontend" also corresponds to the "key".
     * 2. If it is [asymmetric encryption], the "backend" corresponds to the "private key". Correspondingly, the "frontend" corresponds to the "public key". (Important!!!)
     */
    @NotEmpty(message = "The requested decryption key cannot be empty")
    private String requestKey;

    /**
     * Encryption key for the response
     *
     * Notice：
     * 1. If it is [symmetric encryption], the "backend" corresponds to the "key". Correspondingly, the "frontend" also corresponds to the "key".
     * 2. If it is [asymmetric encryption], the "backend" corresponds to the "public key". Correspondingly, the "frontend" corresponds to the "private key". (Important!!!)
     */
    @NotEmpty(message = "The encryption key of the response cannot be empty")
    private String responseKey;

}
