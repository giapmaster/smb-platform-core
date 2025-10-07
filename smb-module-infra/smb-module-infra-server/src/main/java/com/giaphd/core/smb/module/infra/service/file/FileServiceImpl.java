package com.giaphd.core.smb.module.infra.service.file;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.http.HttpUtils;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.infra.controller.admin.file.vo.file.FileCreateReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.file.vo.file.FilePageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.file.vo.file.FilePresignedUrlRespVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.file.FileDO;
import com.giaphd.core.smb.module.infra.dal.mysql.file.FileMapper;
import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClient;
import com.giaphd.core.smb.module.infra.framework.file.core.utils.FileTypeUtils;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.util.List;

import static cn.hutool.core.date.DatePattern.PURE_DATE_PATTERN;
import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.infra.enums.ErrorCodeConstants.FILE_NOT_EXISTS;

/**
 * File service implementation.
 *
 * @author Taro path source code
 */
@Service
public class FileServiceImpl implements FileService {

    /**
     * Whether the generated upload path should include the current date (yyyyMMdd).
     * The default behavior groups uploads by day.
     */
    static boolean PATH_PREFIX_DATE_ENABLE = true;
    /**
     * Whether the generated upload path should append the current timestamp.
     * The default behavior keeps file names unique to avoid accidental overwrites.
     */
    static boolean PATH_SUFFIX_TIMESTAMP_ENABLE = true;

    @Resource
    private FileConfigService fileConfigService;

    @Resource
    private FileMapper fileMapper;

    @Override
    public PageResult<FileDO> getFilePage(FilePageReqVO pageReqVO) {
        return fileMapper.selectPage(pageReqVO);
    }

    @Override
    @SneakyThrows
    public String createFile(byte[] content, String name, String directory, String type) {
        // 1.1 Determine the MIME type if it was not provided.
        if (StrUtil.isEmpty(type)) {
            type = FileTypeUtils.getMineType(content, name);
        }
        // 1.2 Derive a file name when none is provided.
        if (StrUtil.isEmpty(name)) {
            name = DigestUtil.sha256Hex(content);
        }
        if (StrUtil.isEmpty(FileUtil.extName(name))) {
            // When the name has no extension, try to append one based on the MIME type.
            String extension = FileTypeUtils.getExtension(type);
            if (StrUtil.isNotEmpty(extension)) {
                name = name + extension;
            }
        }

        // 2.1 Build a unique upload path.
        String path = generateUploadPath(name, directory);
        // 2.2 Upload the file to the configured storage backend.
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "Client(master) can't be null");
        String url = client.upload(content, path, type);

        // 3. Persist metadata in the database.
        fileMapper.insert(new FileDO().setConfigId(client.getId())
                .setName(name).setPath(path).setUrl(url)
                .setType(type).setSize(content.length));
        return url;
    }

    @VisibleForTesting
    String generateUploadPath(String name, String directory) {
        // 1. Optionally prepend the date and/or append a timestamp.
        String prefix = null;
        if (PATH_PREFIX_DATE_ENABLE) {
            prefix = LocalDateTimeUtil.format(LocalDateTimeUtil.now(), PURE_DATE_PATTERN);
        }
        String suffix = null;
        if (PATH_SUFFIX_TIMESTAMP_ENABLE) {
            suffix = String.valueOf(System.currentTimeMillis());
        }

        // 2. Compose the final path using suffix, prefix, and directory segments.
        if (StrUtil.isNotEmpty(suffix)) {
            String ext = FileUtil.extName(name);
            if (StrUtil.isNotEmpty(ext)) {
                name = FileUtil.mainName(name) + StrUtil.C_UNDERLINE + suffix + StrUtil.DOT + ext;
            } else {
                name = name + StrUtil.C_UNDERLINE + suffix;
            }
        }
        if (StrUtil.isNotEmpty(prefix)) {
            name = prefix + StrUtil.SLASH + name;
        }
        if (StrUtil.isNotEmpty(directory)) {
            name = directory + StrUtil.SLASH + name;
        }
        return name;
    }

    @Override
    @SneakyThrows
    public FilePresignedUrlRespVO presignPutUrl(String name, String directory) {
        // 1. Build a unique upload path.
        String path = generateUploadPath(name, directory);

        // 2. Request the pre-signed URL that will be used by the client.
        FileClient fileClient = fileConfigService.getMasterFileClient();
        String uploadUrl = fileClient.presignPutUrl(path);
        String visitUrl = fileClient.presignGetUrl(path, null);
        return new FilePresignedUrlRespVO().setConfigId(fileClient.getId())
                .setPath(path).setUploadUrl(uploadUrl).setUrl(visitUrl);
    }

    @Override
    public String presignGetUrl(String url, Integer expirationSeconds) {
        FileClient fileClient = fileConfigService.getMasterFileClient();
        return fileClient.presignGetUrl(url, expirationSeconds);
    }

    @Override
    public Long createFile(FileCreateReqVO createReqVO) {
        createReqVO.setUrl(HttpUtils.removeUrlQuery(createReqVO.getUrl())); // Drop signature parameters from private buckets.
        FileDO file = BeanUtils.toBean(createReqVO, FileDO.class);
        fileMapper.insert(file);
        return file.getId();
    }

    @Override
    public void deleteFile(Long id) throws Exception {
        // Verify existence.
        FileDO file = validateFileExists(id);

        // Remove the binary from the storage backend.
        FileClient client = fileConfigService.getFileClient(file.getConfigId());
        Assert.notNull(client, "Client({}) can't be null", file.getConfigId());
        client.delete(file.getPath());

        // Delete the metadata record.
        fileMapper.deleteById(id);
    }

    @Override
    @SneakyThrows
    public void deleteFileList(List<Long> ids) {
        // Remove files from storage first.
        List<FileDO> files = fileMapper.selectByIds(ids);
        for (FileDO file : files) {
            FileClient client = fileConfigService.getFileClient(file.getConfigId());
            Assert.notNull(client, "Client({}) can't be null", file.getPath());
            client.delete(file.getPath());
        }

        // Delete database records.
        fileMapper.deleteByIds(ids);
    }

    private FileDO validateFileExists(Long id) {
        FileDO fileDO = fileMapper.selectById(id);
        if (fileDO == null) {
            throw exception(FILE_NOT_EXISTS);
        }
        return fileDO;
    }

    @Override
    public byte[] getFileContent(Long configId, String path) throws Exception {
        FileClient client = fileConfigService.getFileClient(configId);
        Assert.notNull(client, "Client({}) can't be null", configId);
        return client.getContent(path);
    }

}
