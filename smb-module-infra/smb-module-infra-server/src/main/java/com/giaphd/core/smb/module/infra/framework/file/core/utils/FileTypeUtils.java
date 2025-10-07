package com.giaphd.core.smb.module.infra.framework.file.core.utils;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.common.util.http.HttpUtils;
import jakarta.servlet.http.HttpServletResponse;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.tika.Tika;
import org.apache.tika.mime.MimeTypeException;
import org.apache.tika.mime.MimeTypes;

import java.io.IOException;

/**
 * File Type Utils
 *
 * @author Taro path source code
 */
@Slf4j
public class FileTypeUtils {

    private static final Tika TIKA = new Tika();

    /**
     * Obtained file mineType,for doc,jar There will be errors when waiting for the file
     *
     * @param data File content
     * @return mineType Returns if unrecognizedâ€œapplication/octet-streamâ€
     */
    @SneakyThrows
    public static String getMineType(byte[] data) {
        return TIKA.detect(data);
    }

    /**
     * å·²çŸ¥file name,èŽ·å–File Type,åœ¨æŸäº›æƒ…å†µä¸‹æ¯”é€šè¿‡å­—èŠ‚æ•°ç»„å‡†ç¡®,ä¾‹å¦‚ä½¿ç”¨ jar æ–‡ä»¶æ—¶,é€šè¿‡åå­—æ›´ä¸ºå‡†ç¡®
     *
     * @param name file name
     * @return mineType Returns if unrecognizedâ€œapplication/octet-streamâ€
     */
    public static String getMineType(String name) {
        return TIKA.detect(name);
    }

    /**
     * åœ¨æ‹¥æœ‰æ–‡ä»¶andæ•°æ®çš„æƒ…å†µä¸‹,æœ€å¥½ä½¿ç”¨æ­¤æ–¹æ³•,æœ€ä¸ºå‡†ç¡®
     *
     * @param data File content
     * @param name file name
     * @return mineType Returns if unrecognizedâ€œapplication/octet-streamâ€
     */
    public static String getMineType(byte[] data, String name) {
        return TIKA.detect(data, name);
    }

    /**
     * according to mineType Get file suffix
     *
     * æ³¨æ„ï¼šå¦‚æžœèŽ·å–ä¸åˆ°,æˆ–è€…å‘ç”Ÿå¼‚å¸¸,éƒ½è¿”å›ž null
     *
     * @param mineType type
     * @return åŽç¼€,ä¾‹å¦‚è¯´ .pdf
     */
    public static String getExtension(String mineType) {
        try {
            return MimeTypes.getDefaultMimeTypes().forName(mineType).getExtension();
        } catch (MimeTypeException e) {
            log.warn("[getExtension][Get file suffix({}) fail]", mineType, e);
            return null;
        }
    }

    /**
     * Return to attachment
     *
     * @param response response
     * @param filename file name
     * @param content  Attachment content
     */
    public static void writeAttachment(HttpServletResponse response, String filename, byte[] content) throws IOException {
        // set up header and contentType
        String mineType = getMineType(content, filename);
        response.setContentType(mineType);
        // set upå†…å®¹æ˜¾ç¤ºã€ä¸‹è½½file nameï¼šhttps://www.cnblogs.com/wq-9/articles/12165056.html
        if (isImage(mineType)) {
            // See https://github.com/YunaiV/ruoyi-vue-pro/issues/692 discuss
            response.setHeader("Content-Disposition", "inline;filename=" + HttpUtils.encodeUtf8(filename));
        } else {
            response.setHeader("Content-Disposition", "attachment;filename=" + HttpUtils.encodeUtf8(filename));
        }
        // against video çš„ç‰¹æ®Šå¤„ç†,è§£å†³è§†é¢‘åœ°å€åœ¨ç§»åŠ¨ç«¯æ’­æ”¾çš„å…¼å®¹æ€§é—®é¢˜
        if (StrUtil.containsIgnoreCase(mineType, "video")) {
            response.setHeader("Content-Length", String.valueOf(content.length));
            response.setHeader("Content-Range", "bytes 0-" + (content.length - 1) + "/" + content.length);
            response.setHeader("Accept-Ranges", "bytes");
        }
        // Output attachment
        IoUtil.write(response.getOutputStream(), false, content);
    }

    /**
     * Determine whether it is a picture
     *
     * @param mineType type
     * @return Is it a picture or not
     */
    public static boolean isImage(String mineType) {
        return StrUtil.startWith(mineType, "image/");
    }

}

