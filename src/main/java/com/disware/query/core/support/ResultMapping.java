package com.disware.query.core.support;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import core.MultipartData;
import plugin.TypePlugin;
import weapon.KeyWeapons;
import weapon.Strings;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-13
 */
public class ResultMapping extends MultipartData implements Serializable {

    private static Set<Class<?>> BASIC_WRAPPED_TYPES = new HashSet<>(8);

    public ResultMapping() {
        install((TypePlugin<Timestamp, LocalDateTime>) input -> {
            Instant instant = input.toInstant();
            ZoneId zone = ZoneId.systemDefault();
            return LocalDateTime.ofInstant(instant, zone);
        });
    }

    static {
        BASIC_WRAPPED_TYPES.add(Byte.class);
        BASIC_WRAPPED_TYPES.add(Short.class);
        BASIC_WRAPPED_TYPES.add(Integer.class);
        BASIC_WRAPPED_TYPES.add(Long.class);
        BASIC_WRAPPED_TYPES.add(Float.class);
        BASIC_WRAPPED_TYPES.add(Double.class);
        BASIC_WRAPPED_TYPES.add(Boolean.class);
        BASIC_WRAPPED_TYPES.add(Character.class);
        BASIC_WRAPPED_TYPES.add(String.class);
        BASIC_WRAPPED_TYPES.add(Date.class);
        BASIC_WRAPPED_TYPES.add(LocalDateTime.class);
        BASIC_WRAPPED_TYPES.add(BigDecimal.class);
    }

    public <T> T reflex(Class<T> clazz, boolean deep) {
        MultipartData result = new MultipartData();
        String table = this.getTable(clazz);

        result.parties(this.get(table, "", clazz, true));

        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            Class<?> type = field.getType();
            TableField tableField = field.getDeclaredAnnotation(TableField.class);
            if (tableField == null) {
                if (!BASIC_WRAPPED_TYPES.contains(type)) {
                    String prefix = this.getTable(type);
                    if (deep) {
                        result.include(field.getName(), this.reflex(type, true));
                    } else {
                        result.include(field.getName(), this.get(prefix, "", type, true));
                    }
                }
            }
        }

        return result.get(clazz, true);
    }


    public <T> T reflex(Class<T> clazz) {
        return reflex(clazz, false);
    }

    private <T> String getTable(Class<T> clazz) {
        if (null == clazz) {
            return "";
        }

        TableName tableName = clazz.getDeclaredAnnotation(TableName.class);

        if (null != tableName && !Strings.isNullOrEmpty(tableName.value())) {
            return tableName.value().concat("_");
        }

        return KeyWeapons.convertLine(clazz.getSimpleName()).toLowerCase().concat("_");
    }
}
