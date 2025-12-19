package com.disware.query.core.support;

import com.disware.query.core.layer.Callback;
import com.disware.query.core.layer.FunctionalFieldCollector;
import com.disware.query.core.layer.Joinable;
import lombok.NonNull;
import lombok.SneakyThrows;
import weapon.Strings;

import java.lang.invoke.SerializedLambda;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-10
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class QuerySession extends BaseSession implements Joinable {


    private QuerySession(Integer dialect) {
        super(dialect);
    }

    public static QuerySession create(Integer dialect) {
        return new QuerySession(dialect);
    }

    public static QuerySession create() {
        return new QuerySession(PSQL);
    }

    @SneakyThrows
    @SafeVarargs
    public final <T> QuerySession select(@NonNull FunctionalFieldCollector<T>... fieldCollector) {
        List<String> cols = new ArrayList<>();
        SerializedLambda lambda = (SerializedLambda) LambdaUtils.getSerializedLambda(fieldCollector[0]);

        Class<?> clazz = getClassFromSerializedLambda(lambda);

        DomainInfo domain = getDomainFromClass(clazz);

        String name = getNameFromDomain(domain);
        for (FunctionalFieldCollector<T> functionalFieldCollector : fieldCollector) {
            String column = LambdaUtils.fieldName(functionalFieldCollector);
            cols.add(getFieldWithTableName(name, column, this.dialect));
        }
        return this.select(cols.toArray(new String[]{}));
    }

    /**
     * select columns
     *
     * @param cols columns
     * @return self
     */
    public QuerySession select(String... cols) {
        SELECT(cols);
        return this;
    }

    /**
     * 连表
     *
     * @Author: clint
     * @Date: 2020/8/28 9:57
     */
    @Override
    public <T> Joinable join(Class<T> clazz) {
        if (null != this.joinedDomain)
            throw new IllegalStateException("there are unconditional join statements");
        this.joinedDomain = getDomainFromClass(clazz);
        this.joinedClass.add(clazz);
        return this;
    }

    /**
     * 连接条件
     *
     * @Author: clint
     * @Date: 2020/8/28 9:57
     */
    @Override
    public QuerySession on(Callback<GeniusQueryWrapper> callback) {
        // 拼接前，清空当前拼接结果(避免异常，可能不需要也行)
        this.wrapper.clearSegment();
        if (null != callback) {
            callback.call(this.wrapper);
        } else {
            this.joinedDomain = null;
            return this;
        }

        if (null != this.joinedDomain) {
            String joinedName = getNameFromDomain(this.joinedDomain);
            LEFT_OUTER_JOIN(joinedName.concat(" on ".concat(wrapper.getSqlSegment())));
            this.joinedDomain = null;
        }

        // 拼接完毕，清空当前拼接结果
        this.wrapper.clearSegment();

        return this;
    }


    @SneakyThrows
    @Override
    public <L, R> QuerySession on(@NonNull FunctionalFieldCollector<L> left, @NonNull FunctionalFieldCollector<R> right) {

        String leftFieldName = LambdaUtils.fieldName(left);
        String rightFieldName = LambdaUtils.fieldName(right);

        Class<?> leftClass = getClassFromSerializedLambda(LambdaUtils.getSerializedLambda(left));
        Class<?> rightClass = getClassFromSerializedLambda(LambdaUtils.getSerializedLambda(right));

        DomainInfo leftDomain = getDomainFromClass(leftClass);
        DomainInfo rightDomain = getDomainFromClass(rightClass);

        String leftField = getFieldWithTableName(getNameFromDomain(leftDomain), leftFieldName, this.dialect, false);
        String rightField = getFieldWithTableName(getNameFromDomain(rightDomain), rightFieldName, this.dialect, false);

        this.on(queryWrapper -> {
            queryWrapper.apply(StringWeapons.build("{} = {} ", leftField, rightField));
        });

        return this;
    }

    @SneakyThrows
    @Override
    public <R> QuerySession on(FunctionalFieldCollector<R> right) {
        if (null == this.joinedDomain) {
            return this;
        }
        Class<?> classFromSerializedLambda = getClassFromSerializedLambda(LambdaUtils.getSerializedLambda(right));
        this.on(wrapper -> {
            DomainInfo domainFromClass = getDomainFromClass(classFromSerializedLambda);
            String name = getNameFromDomain(domainFromClass);

            name = getFieldWithTableName(name, LambdaUtils.fieldName(right), this.dialect, false);

            String primaryKey = getPrimaryKey(this.joinedDomain);

            String table = getNameFromDomain(joinedDomain);

            String domain = getFieldWithTableName(table, primaryKey, this.dialect, false);

            wrapper.apply(StringWeapons.build(" {} = {} ",
                    domain, name));
        });
        return this;
    }


    public QuerySession schema(String schema) {
        if (schema != null)
            newSchema = schema;
        return this;
    }

    public QuerySession where(Callback<GeniusQueryWrapper> callback) {
        whereCondition(callback);
        return this;
    }

    @SneakyThrows
    public QuerySession where(Callable<String> callback) {
        if (null == callback)
            return this;
        String call = callback.call();
        if (!Strings.isNullOrEmpty(call))
            WHERE(call);
        return this;
    }

    public QuerySession orderBy(String... sars) {
        ORDER_BY(sars);
        return this;
    }

    /**
     * 入口类
     */
    public QuerySession from(@NonNull Class<?> clazz) {
        getDomain(clazz);
        return this;
    }

    /**
     * 构建 SQL
     *
     * @return SQL
     */
    public String elegant() {
        String sql = this.toString();
        if (Strings.isNullOrEmpty(sql)) {
            for (Class<?> clazz : joinedClass)
                select(getColsFromClass(clazz, true));
            return this.toString();
        }
        return this.toString();
    }
}
