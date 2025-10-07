package com.giaphd.core.smb.framework.ip.core.utils;

import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertList;
import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.findFirst;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import com.giaphd.core.smb.framework.common.util.object.ObjectUtils;
import com.giaphd.core.smb.framework.ip.core.Area;
import com.giaphd.core.smb.framework.ip.core.enums.AreaTypeEnum;

import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.text.csv.CsvRow;
import cn.hutool.core.text.csv.CsvUtil;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;

/**
 * Utility class for working with the administrative area dataset.
 */
@Slf4j
public class AreaUtils {

    /**
     * Singleton instance used to bootstrap the static structures.
     */
    @SuppressWarnings("InstantiationOfUtilityClass")
    private static final AreaUtils INSTANCE = new AreaUtils();

    /**
     * Cached areas keyed by id.
     */
    private static Map<Integer, Area> areas;

    private AreaUtils() {
        long now = System.currentTimeMillis();
        areas = new HashMap<>();
        areas.put(Area.ID_GLOBAL, new Area(Area.ID_GLOBAL, "Global", 0,
                null, new ArrayList<>()));
        // Read administrative divisions from the bundled CSV file.
        List<CsvRow> rows = CsvUtil.getReader().read(ResourceUtil.getUtf8Reader("area.csv")).getRows();
        rows.remove(0); // remove header
        for (CsvRow row : rows) {
            Area area = new Area(Integer.valueOf(row.get(0)), row.get(1), Integer.valueOf(row.get(2)),
                    null, new ArrayList<>());
            areas.put(area.getId(), area);
        }

        // Populate parent/child relationships according to the CSV definition.
        for (CsvRow row : rows) {
            Area area = areas.get(Integer.valueOf(row.get(0)));
            Area parent = areas.get(Integer.valueOf(row.get(3)));
            Assert.isTrue(area != parent, "{}: parent id must not equal the child", area.getName());
            area.setParent(parent);
            parent.getChildren().add(area);
        }
        log.info("Initialised AreaUtils in {} ms", System.currentTimeMillis() - now);
    }

    /**
     * Obtain the area record by id.
     *
     * @param id area identifier
     * @return area definition or {@code null}
     */
    public static Area getArea(Integer id) {
        return areas.get(id);
    }

    /**
     * Parse the hierarchical path ("Province/City/District") into an {@link Area}.
     *
     * @param pathStr path separated by Slash
     * @return resolved area or {@code null}
     */
    public static Area parseArea(String pathStr) {
        String[] paths = pathStr.split("/");
        Area area = null;
        for (String path : paths) {
            if (area == null) {
                area = findFirst(areas.values(), item -> item.getName().equals(path));
            } else {
                area = findFirst(area.getChildren(), item -> item.getName().equals(path));
            }
        }
        return area;
    }

    /**
     * Build a list of all area paths in the form Province/City/District.
     *
     * @param areas root areas
     * @return list of node paths
     */
    public static List<String> getAreaNodePathList(List<Area> areas) {
        List<String> paths = new ArrayList<>();
        areas.forEach(area -> getAreaNodePathList(area, "", paths));
        return paths;
    }

    /**
     * Recursive helper to collect hierarchical paths like "Province/City/District".
     */
    private static void getAreaNodePathList(Area node, String path, List<String> paths) {
        if (node == null) {
            return;
        }
        String currentPath = path.isEmpty() ? node.getName() : path + "/" + node.getName();
        paths.add(currentPath);
        for (Area child : node.getChildren()) {
            getAreaNodePathList(child, currentPath, paths);
        }
    }

    /**
     * Format the area path using a space separator.
     */
    public static String format(Integer id) {
        return format(id, " ");
    }

    /**
     * Format the area hierarchy using the specified separator.
     *
     * <p>If the id corresponds to a province/city/district it returns e.g. "Province City District".</p>
     */
    public static String format(Integer id, String separator) {
        Area area = areas.get(id);
        if (area == null) {
            return null;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < AreaTypeEnum.values().length; i++) {
            sb.insert(0, area.getName());
            area = area.getParent();
            if (area == null
                    || ObjectUtils.equalsAny(area.getId(), Area.ID_GLOBAL, Area.ID_CHINA)) {
                break;
            }
            sb.insert(0, separator);
        }
        return sb.toString();
    }

    /**
     * Filter areas by type and convert them using the provided function.
     */
    public static <T> List<T> getByType(AreaTypeEnum type, Function<Area, T> func) {
        return convertList(areas.values(), func, area -> type.getType().equals(area.getType()));
    }

    /**
     * Walk up the hierarchy until the specified type is found and return its id.
     */
    public static Integer getParentIdByType(Integer id, @NonNull AreaTypeEnum type) {
        for (int i = 0; i < Byte.MAX_VALUE; i++) {
            Area area = AreaUtils.getArea(id);
            if (area == null) {
                return null;
            }
            if (type.getType().equals(area.getType())) {
                return area.getId();
            }
            if (area.getParent() == null || area.getParent().getId() == null) {
                return null;
            }
            id = area.getParent().getId();
        }
        return null;
    }

}
