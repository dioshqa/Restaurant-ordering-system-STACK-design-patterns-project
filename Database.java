package restaurantorderingsystems;
import java.sql.*;
import java.nio.file.*;
class Database {
 static Connection db;
 static void open() throws Exception {
  Class.forName("org.hsqldb.jdbcDriver"); Files.createDirectories(Path.of("database"));
  db=DriverManager.getConnection("jdbc:hsqldb:file:database/restaurant;shutdown=true","sa","");
  try(ResultSet r=db.getMetaData().getTables(null,null,"ORDERS",null)){if(!r.next())try(Statement s=db.createStatement()){for(String sql:Files.readString(Path.of("database/schema.sql")).split(";"))if(!sql.isBlank())s.executeUpdate(sql);}}
  Catalog.init();
  try(Statement s=db.createStatement();ResultSet r=s.executeQuery("SELECT * FROM orders ORDER BY id")){while(r.next()){
   int id=r.getInt("id"); WebServer.Entry e=new WebServer.Entry(); e.payment=r.getString("payment");e.customer=r.getString("customer");e.phone=r.getString("phone");e.fulfilment=r.getString("fulfilment");e.address=r.getString("address");
   try(PreparedStatement p=db.prepareStatement("SELECT * FROM order_items WHERE order_id=? ORDER BY line_no")){p.setInt(1,id);try(ResultSet a=p.executeQuery()){while(a.next()){String[] f={a.getString("menu_id"),a.getString("quantity"),a.getString("cheese"),a.getString("sauce"),a.getString("removed")}; String savedName=a.getString("item_name"); double savedPrice=a.getDouble(9); int qty=a.getInt("quantity"); MenuItemAPI snapshot=new MenuItemAPI(){{name=savedName;price=savedPrice;}public void prepare(){}}; for(int k=0;k<qty;k++)e.order.addItemToOrder(snapshot); e.lines.add(f);e.prices.add(savedPrice);e.names.add(savedName+" × "+qty);}}}
   e.total=r.getDouble("total");e.order.placeOrder(); if(r.getBoolean("cancelled")){e.history.saveMemento(e.order.saveToMemento());e.order.cancelOrder();} e.order.addObserver(new KitchenStaff());e.order.addObserver(new WaitStaff());WebServer.orders.put(id,e);WebServer.next=Math.max(WebServer.next,id+1);
  }}
  Runtime.getRuntime().addShutdownHook(new Thread(()->{try{db.createStatement().execute("SHUTDOWN");}catch(Exception ignored){}}));
 }
 static void event(int id,String action)throws SQLException{try(PreparedStatement p=db.prepareStatement("INSERT INTO order_history(order_id,action) VALUES (?,?)")){p.setInt(1,id);p.setString(2,action);p.executeUpdate();}}
 static void insert(int id,WebServer.Entry e)throws SQLException{db.setAutoCommit(false);try{
  try(PreparedStatement p=db.prepareStatement("INSERT INTO orders(id,payment,customer,phone,fulfilment,address,total,cancelled) VALUES (?,?,?,?,?,?,?,?)")){p.setInt(1,id);p.setString(2,e.payment);p.setString(3,e.customer);p.setString(4,e.phone);p.setString(5,e.fulfilment);p.setString(6,e.address);p.setDouble(7,e.total);p.setBoolean(8,false);p.executeUpdate();}
  try(PreparedStatement p=db.prepareStatement("INSERT INTO order_items VALUES (?,?,?,?,?,?,?,?,?)")){for(int i=0;i<e.lines.size();i++){String[] f=e.lines.get(i);p.setInt(1,id);p.setInt(2,i);for(int j=0;j<4;j++)p.setInt(j+3,Integer.parseInt(f[j]));p.setString(7,f[4]);p.setString(8,e.names.get(i).substring(0,e.names.get(i).lastIndexOf(" × ")));p.setDouble(9,e.prices.get(i));p.executeUpdate();}}
  event(id,"PLACED");db.commit();}catch(SQLException ex){db.rollback();throw ex;}finally{db.setAutoCommit(true);}}
 static void status(int id,boolean cancelled)throws SQLException{db.setAutoCommit(false);try{try(PreparedStatement p=db.prepareStatement("UPDATE orders SET cancelled=? WHERE id=?")){p.setBoolean(1,cancelled);p.setInt(2,id);p.executeUpdate();}event(id,cancelled?"CANCELLED":"RESTORED");db.commit();}catch(SQLException ex){db.rollback();throw ex;}finally{db.setAutoCommit(true);}}
}
