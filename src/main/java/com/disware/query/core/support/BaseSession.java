package com.disware.query.core.support;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.disware.query.core.layer.Callback;
import com.disware.query.core.layer.DialectProcessor;
import lombok.Data;
import lombok.NonNull;
import lombok.SneakyThrows;
import org.apache.ibatis.jdbc.SQL;
import weapon.EntityWeapons;
import weapon.KeyWeapons;
import weapon.Strings;

import java.lang.invoke.SerializedLambda;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BaseSession extends SQL implements DialectProcessor {

    static final Integer MYSQL = 0x12;

    static final Integer PSQL = 0x13;

    private static final String DEFAULT_PRIMARY_KEY = "id";

    Integer dialect;

    List<Class<?>> joinedClass = new ArrayList<>();

    Object object;

    GeniusQueryWrapper wrapper = new GeniusQueryWrapper();

    String newSchema;

    DomainInfo joinedDomain;


    BaseSession(Integer dialect) {
        this.dialect = dialect;
    }


    /**
     * @param field   字段名称
     * @param dialect 目标方言
     */
    @Override
    public String getAlias(String field, Integer dialect) {
        if (MYSQL.equals(dialect)) {
            return StringWeapons.build("`{}`", KeyWeapons.convertLine(field).toLowerCase());
        } else if (PSQL.equals(dialect)) {
            return StringWeapons.build("\"{}\"", KeyWeapons.convertLine(field).toLowerCase());
        }
        return null;
    }

    @Data
    class DomainInfo {
        private String schema;
        private String name;
        private Class<?> origin;
    }


    /**
     * 从 DomainInfo 中 获取表名称
     *
     * @param info DomainInfo
     * @return 表名称
     */
    String getNameFromDomain(BaseSession.DomainInfo info) {
        String joinedName = info.getName();
        String schema = info.getSchema();

        if (!Strings.isNullOrEmpty(schema)) {
            joinedName = schema.concat(".").concat(joinedName);
        }
        return joinedName;
    }


    /**
     * 获取领域的基本信息
     *
     * @param clazz 类
     * @return DomainInfo
     */
    DomainInfo getDomainFromClass(Class<?> clazz) {

        DomainInfo domainInfo = new DomainInfo();

        domainInfo.setOrigin(clazz);

        TableName tableName = clazz.getDeclaredAnnotation(TableName.class);

        if (null != tableName) {
            if (!Strings.isNullOrEmpty(tableName.schema())) {
                domainInfo.setSchema(tableName.schema());
            }
            if (newSchema != null) {
                domainInfo.setSchema(newSchema);
            }

            if (!Strings.isNullOrEmpty(tableName.value())) {
                domainInfo.setName(tableName.value());
            } else {
                domainInfo.setName(KeyWeapons.convertLine(clazz.getSimpleName()).toLowerCase());
            }

        } else {
            domainInfo.setName(KeyWeapons.convertLine(clazz.getSimpleName()).toLowerCase());
        }

        return domainInfo;

    }

    String getPrimaryKey(BaseSession.DomainInfo info) {
        Class<?> origin = info.getOrigin();
        if (null == origin) {
            return DEFAULT_PRIMARY_KEY;
        }

        Field[] fields = EntityWeapons.getAllDeclaredFields(origin);

        for (Field field : fields) {
            TableId tableId = field.getDeclaredAnnotation(TableId.class);

            if (null != tableId) {
                String id = tableId.value();
                if (!Strings.isNullOrEmpty(id)) {
                    return KeyWeapons.convertLine(id);
                } else {
                    return KeyWeapons.convertLine(field.getName()).toLowerCase();
                }
            }

        }

        return DEFAULT_PRIMARY_KEY;
    }


    /**
     * 获取对象列名称
     *
     * @Author: clint
     * @Date: 2020/8/28 11:58
     */
    <T> String[] getColsFromClass(Class<T> clazz, boolean as) {
        BaseSession.DomainInfo info = getDomainFromClass(clazz);
        String table = getNameFromDomain(info);
        List<String> cols = new ArrayList<>();
        Field[] fields = EntityWeapons.getAllDeclaredFields(clazz);
        for (Field field : fields) {
            TableField tableField = field.getDeclaredAnnotation(TableField.class);
            if (null != tableField) {
                if (tableField.exist() && !Strings.isNullOrEmpty(tableField.value())) {
                    cols.add(getFieldWithTableName(table, tableField.value(), this.dialect, as));
                }
            } else {
                String name = field.getName();
                cols.add(this.getFieldWithTableName(table, name, this.dialect, as));
            }
        }

        return cols.toArray(new String[]{});
    }


    /**
     * 配置 mybatis-plus 拼接的结果，参数会从 wrapper 字段中获得，所以此处设置一个 wrapper
     *
     * @return GeniusQueryWrapper
     */
    private GeniusQueryWrapper getWrapper() {
        return wrapper;
    }

    public Map<String, Object> getParamNameValuePairs() {
        return this.getWrapper().getParamNameValuePairs();
    }

    Class<?> getClassFromSerializedLambda(SerializedLambda lambda) throws ClassNotFoundException {
        String clazzName = lambda.getImplClass().replaceAll("/", ".");
        return Class.forName(clazzName);
    }

    void getDomain(@NonNull Class<?> clazz) {
        joinedClass.add(clazz);
        BaseSession.DomainInfo domain = getDomainFromClass(clazz);
        String name;
        if (Strings.isNullOrEmpty(domain.getSchema())) {
            name = domain.getName();
        } else {
            name = domain.getSchema().concat(".").concat(domain.getName());
        }
        FROM(name);
    }

    void whereCondition(Callback<GeniusQueryWrapper> callback) {
        if (null != callback) {
            wrapper.clearSegment();
            callback.call(wrapper);
            WHERE(wrapper.getSqlSegment());
            wrapper.clearSegment();
        }
    }

    @SneakyThrows
    <T> void setClazz(T t) {
        object = t;
    }

    /**
     * 获取对象列属性值
     *
     * @Author: clint
     * @Date: 2020/8/28 11:58
     */
    @SneakyThrows
    String[] getColumnsFromClass(boolean as) {
        Class<?> clazz = object.getClass();
        Field[] fields = clazz.getDeclaredFields();
        List<String> columns = new ArrayList<>();
        for (Field field : fields) {
            field.setAccessible(true);
            Object value = field.get(object);
            if (value != null) {
                TableField declaredAnnotation = field.getDeclaredAnnotation(TableField.class);
                if (declaredAnnotation == null) {
                    columns.add(getFieldWithTableName(field.getName(), this.dialect, as));
                }
            }
            field.setAccessible(false);

        }
        return columns.toArray(new String[]{});
    }

    /**
     * 获取对象列名称
     *
     * @Author: clint
     * @Date: 2020/8/28 11:58
     */
    @SneakyThrows
    String[] getValuesFromClass() {
        Class<?> clazz = object.getClass();
        Field[] fields = clazz.getDeclaredFields();
        List<String> values = new ArrayList<>();
        for (Field field : fields) {
            field.setAccessible(true);
            Object value = field.get(object);
            if (value != null) {
                TableField declaredAnnotation = field.getDeclaredAnnotation(TableField.class);
                if (declaredAnnotation == null) {
                    values.add("'" + value.toString() + "'");
                }
            }
            field.setAccessible(false);
        }
        return values.toArray(new String[]{});
    }

    String getTableName(Class<?> aClass) {
        BaseSession.DomainInfo domain = getDomainFromClass(aClass);
        String tableName;
        if (Strings.isNullOrEmpty(domain.getSchema())) {
            tableName = domain.getName();
        } else {
            tableName = domain.getSchema().concat(".").concat(domain.getName());
        }
        return tableName;
    }

}
