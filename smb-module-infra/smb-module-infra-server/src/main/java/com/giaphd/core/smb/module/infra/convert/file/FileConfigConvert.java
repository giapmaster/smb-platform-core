package com.giaphd.core.smb.module.infra.convert.file;

import com.giaphd.core.smb.module.infra.controller.admin.file.vo.config.FileConfigSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.file.FileConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * File configuration Convert
 *
 * @author Taro path source code
 */
@Mapper
public interface FileConfigConvert {

    FileConfigConvert INSTANCE = Mappers.getMapper(FileConfigConvert.class);

    @Mapping(target = "config", ignore = true)
    FileConfigDO convert(FileConfigSaveReqVO bean);

}
