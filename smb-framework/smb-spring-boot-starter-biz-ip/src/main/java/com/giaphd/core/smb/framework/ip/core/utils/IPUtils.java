package com.giaphd.core.smb.framework.ip.core.utils;

import java.io.IOException;

import org.lionsoul.ip2region.xdb.Searcher;

import com.giaphd.core.smb.framework.ip.core.Area;

import cn.hutool.core.io.resource.ResourceUtil;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

/**
 * IP geolocation helper based on ip2region.xdb.
 * <p>Dataset project: https://gitee.com/zhijiantianya/ip2region</p>
 */
@Slf4j
public class IPUtils {

    /**
     * Singleton instance used to bootstrap the searcher.
     */
    @SuppressWarnings("InstantiationOfUtilityClass")
    private static final IPUtils INSTANCE = new IPUtils();

    /**
     * ip2region searcher that performs the lookups.
     */
    private static Searcher SEARCHER;

    /**
     * Initialise the searcher.
     */
    private IPUtils() {
        try {
            long now = System.currentTimeMillis();
            byte[] bytes = ResourceUtil.readBytes("ip2region.xdb");
            SEARCHER = Searcher.newWithBuffer(bytes);
            log.info("Initialised IPUtils in {} ms", System.currentTimeMillis() - now);
        } catch (IOException e) {
            log.error("Initialise IPUtils failure", e);
        }
    }

    /**
     * Resolve the numeric area id by IP string.
     *
     * @param ip IPv4 literal such as 127.0.0.1
     * @return area identifier
     */
    @SneakyThrows
    public static Integer getAreaId(String ip) {
        return Integer.parseInt(SEARCHER.search(ip.trim()));
    }

    /**
     * Resolve the numeric area id by numeric IP.
     *
     * @param ip IPv4 numeric representation, see {@link Searcher#checkIP(String)}
     * @return area identifier
     */
    @SneakyThrows
    public static Integer getAreaId(long ip) {
        return Integer.parseInt(SEARCHER.search(ip));
    }

    /**
     * Obtain the area information by IP string.
     *
     * @param ip IPv4 literal
     * @return area details
     */
    public static Area getArea(String ip) {
        return AreaUtils.getArea(getAreaId(ip));
    }

    /**
     * Obtain the area information by numeric IP.
     *
     * @param ip IPv4 numeric representation
     * @return area details
     */
    public static Area getArea(long ip) {
        return AreaUtils.getArea(getAreaId(ip));
    }
}
