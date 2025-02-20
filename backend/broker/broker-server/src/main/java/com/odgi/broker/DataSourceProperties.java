package com.odgi.broker;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.datasource")
public class DataSourceProperties {

  private String url;
  private String username;
  private String password;
  private String driverClassName;
  private boolean cachePrepStmts;
  private int prepStmtCacheSize;
  private int prepStmtCacheSqlLimit;

  // Getters & setters
  public String getUrl() {
    return url;
  }

  public void setUrl(String jdbcUrl) {
    this.url = jdbcUrl;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getDriverClassName() {
    return driverClassName;
  }

  public void setDriverClassName(String driverClassName) {
    this.driverClassName = driverClassName;
  }

  public boolean isCachePrepStmts() {
    return cachePrepStmts;
  }

  public void setCachePrepStmts(boolean cachePrepStmts) {
    this.cachePrepStmts = cachePrepStmts;
  }

  public int getPrepStmtCacheSize() {
    return prepStmtCacheSize;
  }

  public void setPrepStmtCacheSize(int prepStmtCacheSize) {
    this.prepStmtCacheSize = prepStmtCacheSize;
  }

  public int getPrepStmtCacheSqlLimit() {
    return prepStmtCacheSqlLimit;
  }

  public void setPrepStmtCacheSqlLimit(int prepStmtCacheSqlLimit) {
    this.prepStmtCacheSqlLimit = prepStmtCacheSqlLimit;
  }
}
