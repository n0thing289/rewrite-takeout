## WebSocket

>使用场景：
>
>- 来单提醒
>- 催单

特性：浏览器与服务器持久性的全双工通信，双向数据传输

## 使用步骤

1. 导入依赖

   ```xml
    <!--websocket-->
    <dependency>
    	<groupId>org.springframework.boot</groupId>
    	<artifactId>spring-boot-starter-websocket</artifactId>
    </dependency>
   ```

2. 编写WebSocket服务类

   ```java
   @Slf4j
   @Component
   @ServerEndpoint("/ws/{sid}")
   public class WebSocketServer {
       private static final Map<String, Session> sessionMap = new HashMap<>();
   
       /**
        * 连接建立成功调用的方法
        * @param session
        * @param sid
        */
       @OnOpen
       public void onOpen(Session session, @PathParam("sid") String sid) {
           log.info("客户端: {}建立连接", sid);
           sessionMap.put(sid, session);
       }
   
       /**
        * 收到客户端消息后调用的方法
        * @param message
        * @param sid
        */
       @OnMessage
       public void onMessage(String message, @PathParam("sid") String sid){
           log.info("收到来自客户端: {}的消息:{}", sid, message);
       }
   
       /**
        * 连接关闭调用的方法
        * @param sid
        */
       @OnClose
       public void onClose(@PathParam("sid") String sid){
           log.info("连接断开: {}",sid);
           sessionMap.remove(sid);
       }
   
       /**
        * 服务器群发客户端消息
        * @param message
        */
       public void sendToAllClient(String message){
           Collection<Session> sessions = sessionMap.values();
           for (Session session : sessions) {
               try{
                   //服务器先客户端发送消息
                   session.getBasicRemote().sendText(message);
               }catch (Exception e){
                   throw new RuntimeException(e.getMessage());
               }
           }
       }
   }
   
   ```

3. 注册WebSocket，编写配饰类

   ```java
   /**
    * WebSocket配置类，用于注册WebSocket的Bean
    */
   @Configuration
   public class WebSocketConfig {
   
       @Bean
       public ServerEndpointExporter serverEndpointExporter(){
           return new ServerEndpointExporter();
       }
   }
   
   ```

   
