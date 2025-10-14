package com.daon.pjt.core.config.jdbc.sqlsession;

import com.daon.pjt.core.config.exception.BizServiceException;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.daon.pjt.core.utils.logs.LogUtils;

import lombok.extern.slf4j.Slf4j;

@Slf4j
//@Component
public class GlobalSqlSession {

//    @Qualifier( "jdbcPostgresqlSessionFactory" )
//    @Autowired
    private SqlSessionFactory jdbcPostgresqlSessionFactory;

    /**
     *
     * @param bFlag
     * @return
     * 
     * @throws Exception
     */
    public SqlSession getPostgreSqlSqlSession(boolean bFlag) throws Exception
    {
        String sOperation = LogUtils.getOperation(GlobalSqlSession.class, "getPostgreSqlSqlSession");

        SqlSession cSqlSession = null;
        SqlSessionFactory cSqlSessionFactory = null;
        try {
            cSqlSessionFactory = this.jdbcPostgresqlSessionFactory;
            cSqlSession = cSqlSessionFactory.openSession( bFlag );
            cSqlSession.getConnection().setAutoCommit( bFlag );
        } catch (Exception e) {
            log.error( sOperation + e.getMessage() );
            throw new BizServiceException( sOperation + "SqlSession not connected." );
        }

        return cSqlSession;
    }
}
