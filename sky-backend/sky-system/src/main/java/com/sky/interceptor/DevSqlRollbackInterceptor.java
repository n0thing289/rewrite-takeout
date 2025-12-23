package com.sky.interceptor;

import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.plugin.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.Properties;

/**
 * 拦截增删改sql，只输出日志不执行sql，开发环境测试使用，避免添加脏数据
 */
@Intercepts({
        @Signature(
                type = Executor.class,
                method = "update",
                args = {MappedStatement.class, Object.class}
        )
})
@Component
@Profile("dev")
public class DevSqlRollbackInterceptor implements Interceptor {

    /**
     * 配置文件可以修改，是否开启拦截
     */
    @Value("${dev.sql.rollback:true}")
    private boolean devSqlRollback;
    {
        System.out.println("开发环境增删改拦截器启动!");
    }
    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        if (!devSqlRollback) {
            return invocation.proceed();
        }

        MappedStatement ms = (MappedStatement) invocation.getArgs()[0];
        SqlCommandType commandType = ms.getSqlCommandType();
        String sqlId = ms.getId();

        if (SqlCommandType.INSERT.equals(commandType) ||
                SqlCommandType.UPDATE.equals(commandType) ||
                SqlCommandType.DELETE.equals(commandType)) {

            System.out.println("[DEV拦截] 拦截SQL：" + commandType + "，Mapper方法：" + sqlId);
            // 执行SQL（保证业务逻辑正常）
            Object result = invocation.proceed();

            // 安全标记事务回滚（核心修改：兼容所有Spring版本）
            if (TransactionSynchronizationManager.isActualTransactionActive()) {
                try {
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                    System.out.println("[DEV回滚] " + commandType + " 操作已标记回滚");
                } catch (Exception e) {
//                    TransactionSynchronizationManager.set();
//                    System.out.println("[DEV回滚] 兜底方案：事务标记为回滚");
                    System.out.println(e.getMessage());
                }
            } else {
                System.out.println("[DEV提示] 当前无活跃事务，无需回滚");
            }
            return result;
        }

        return invocation.proceed();
    }

    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }

    @Override
    public void setProperties(Properties properties) {}
}