package by.rabenok.web.pool;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ConnectionPool {
//  private static ConnectionPool instance;
//  private static final String DRIVER = "org.postgresql.Driver";
//  private static final int CAPACITY = 8;
//  private BlockingQueue<ProxyConnection> free = new LinkedBlockingQueue<>(CAPACITY);
//  private BlockingQueue<ProxyConnection> used = new LinkedBlockingQueue<>(CAPACITY);
//
//  static {
//    try {
//      Class.forName(DRIVER);
//    } catch (ClassNotFoundException e) {
//      throw new ExceptionInInitializerError(e);
//    }
//  }
//
//  private ConnectionPool() {
//    String url = "jdbc:postgresql://localhost:5432/salon";/////////////////
//    String username = "postgres";////////////////property
//    String password = "963Luda963";
//    for (int i = 0; i < CAPACITY; i++) {
//      Connection connection = createConnection(url, username, password);
//      free.add((ProxyConnection) connection);
//    }
//  }
//
//  public static ConnectionPool getInstance() {
//    //lock обьявить локи в полях для создания блока здесь
//    //что за doubleCheck соответствующий
//    instance = new ConnectionPool();
//    //unlock
//    return instance;
//  }
//
//  public Connection getConnection() {
//    ProxyConnection connection = null;
//    try {
//      connection = free.take();
//      used.put(connection);
//    } catch (InterruptedException e) {
//      //log
//      Thread.currentThread().interrupt();
//    }
//    return connection;
//  }
//
//  public boolean releaseConnection(Connection connection) {
//    boolean match = true;
//    try {
//      match = used.remove(connection);//todo
//      if (match) {
//        free.put((ProxyConnection) connection);
//      }
//    } catch (InterruptedException e) {
//      //log
//      Thread.currentThread().interrupt();
//    }
//    return match;
//  }
//
//  public void destroyPool() {
//    for (int i = 0; i < CAPACITY; i++) {
//      try {
//        free.take().reallyClose();
//      } catch (InterruptedException e) {
//        //log e.printSackTrace();
//      }
//    }
//    DriverManager.getDrivers().asIterator().forEachRemaining(driver -> {
//      try {
//        DriverManager.deregisterDriver(driver);
//      } catch (SQLException e) {
//        e.printStackTrace();
//      }
//    });
//  }
//
//  private Connection createConnection(String url, String username, String password) {
//    Connection proxyConnection;
//    try {
//      proxyConnection = new ProxyConnection(DriverManager.getConnection(url, username, password));
//    } catch (SQLException e) {
//      throw new ExceptionInInitializerError(e);
//    }
//    return proxyConnection;
//  }
}
