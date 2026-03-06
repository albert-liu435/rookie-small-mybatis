package com.rookie.mybatis.session;

/**
 * @Class SqlSession
 * @Description
 * @Author rookie
 * @Date 2026/3/6 10:31
 * @Version 1.0
 */
public interface SqlSession {


    <T> T selectOne(String statement);

    <T> T selectOne(String statement, Object parameter);

    <T> T getMapper(Class<T> type);
}
