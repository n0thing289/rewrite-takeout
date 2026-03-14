## 阿里云OSS

## 使用步骤

1. 引入依赖

   ```xml
   <!-- ali oss -->
   <dependency>
       <groupId>com.aliyun.oss</groupId>
       <artifactId>aliyun-sdk-oss</artifactId>
   </dependency>
   <dependency>
       <groupId>javax.xml.bind</groupId>
       <artifactId>jaxb-api</artifactId>
   </dependency>
   <dependency>
       <groupId>javax.activation</groupId>
       <artifactId>activation</artifactId>
   </dependency>
   <dependency>
       <!-- no more than 2.3.3-->
       <groupId>org.glassfish.jaxb</groupId>
       <artifactId>jaxb-runtime</artifactId>
   </dependency>
   ```

2. 使用封装好的工具类

   ```java
   @Slf4j
   public class AliOSSUtils {
   
       private static final String accessKeyId = OSSProperties.ACCESS_KEY_ID;
       private static final String endpoint = OSSProperties.ENDPOINT;
       private static final String accessKeySecret = OSSProperties.ACCESS_KEY_SECRET;
       private static final String bucketName = OSSProperties.BUCKET_NAME;
       private static final String region = OSSProperties.REGION;
   
       static {
           try {
               //启动 检测oss服务
               OSS ossClient = start(accessKeyId, accessKeySecret, region, endpoint);
               // 列出当前用户的所有Bucket
               List<Bucket> buckets = ossClient.listBuckets();
               log.info("成功连接到OSS服务，当前账号下的Bucket列表：");
               if (buckets.isEmpty()) {
                   System.out.println("当前账号下暂无Bucket");
               } else {
                   for (Bucket bucket : buckets) {
                       System.out.println("- " + bucket.getName());
                   }
               }
           } catch (Exception e) {
               throw new BaseException("ALIOSS客户端构建异常: " + e.getMessage());
           }
       }
   
       /**
        * 根据配置创建oss客户端
        *
        * @param accessKeyId
        * @param accessKeySecret
        * @param region
        * @param endpoint
        * @return oss客户端
        */
       public static OSS start(String accessKeyId, String accessKeySecret, String region, String endpoint) {
           DefaultCredentialProvider provider = new DefaultCredentialProvider(
                   accessKeyId, accessKeySecret
           );
           // 配置客户端参数
           ClientBuilderConfiguration clientBuilderConfiguration = new ClientBuilderConfiguration();
           // 显式声明使用V4签名算法
           clientBuilderConfiguration.setSignatureVersion(SignVersion.V4);
           // 初始化OSS客户端
           return OSSClientBuilder.create()
                   .credentialsProvider(provider)
                   .clientConfiguration(clientBuilderConfiguration)
                   .region(region)
                   .endpoint(endpoint)
                   .build();
       }
   
       /**
        * 将文件上传至默认sky-take-out bucket
        *
        * @param bytes
        * @param objectName
        */
       public static String upload(byte[] bytes, String objectName) {
           OSS oss = null;
           try {
               log.info("oss: 即将上传{}", objectName);
               oss = start(accessKeyId, accessKeySecret, region, endpoint);
               PutObjectRequest objectRequest = new PutObjectRequest(
                       bucketName, objectName, new ByteArrayInputStream(bytes));
               PutObjectResult result = oss.putObject(objectRequest);
           } catch (OSSException oe) {
               String builder = "Caught an OSSException, which means your request made it to OSS, \n" +
                       "but was rejected with an error response for some reason.\n" +
                       "Error Message:" + oe.getErrorMessage() + "\n" +
                       "Error Code:" + oe.getErrorCode() + "\n" +
                       "Request ID:" + oe.getRequestId() + "\n" +
                       "Host ID:" + oe.getHostId() + "\n";
               throw new BaseException(builder);
           } catch (ClientException ce) {
               String builder = "Caught an ClientException, which means the client encountered "
                       + "a serious internal problem while trying to communicate with OSS, "
                       + "such as not being able to access the network.\n" +
                       "Error Message:" + ce.getMessage() + "\n";
               throw new BaseException(builder);
           } finally {
               if (oss != null) {
                   oss.shutdown();
               }
           }
   
           //文件访问路径规则 https://BucketName.Endpoint/ObjectName
           StringBuilder stringBuilder = new StringBuilder("https://");
           stringBuilder
                   .append(bucketName)
                   .append(".")
                   .append(endpoint)
                   .append("/")
                   .append(objectName);
   
           log.info("文件上传到:{}", stringBuilder.toString());
   
           return stringBuilder.toString();
       }
   
       /**
        * 根据OSS的访问链接删除
        *
        * @param imgUrl
        */
       public static void removeByImgUrl(String imgUrl) {
           String objectName = imgUrl.substring(imgUrl.lastIndexOf("/") + 1);
           OSS ossClient = null;
           try {
               //构建客户端
               ossClient = start(accessKeyId, accessKeySecret, region, endpoint);
               // 删除文件或目录。如果要删除目录，目录必须为空。
               ossClient.deleteObject(bucketName, objectName);
               if (!ossClient.doesObjectExist(bucketName, objectName)) {
                   System.out.println(objectName + "删除成功");
               }
           } catch (OSSException oe) {
               System.out.println("Caught an OSSException, which means your request made it to OSS, "
                       + "but was rejected with an error response for some reason.");
               System.out.println("Error Message:" + oe.getErrorMessage());
               System.out.println("Error Code:" + oe.getErrorCode());
               System.out.println("Request ID:" + oe.getRequestId());
               System.out.println("Host ID:" + oe.getHostId());
           } catch (ClientException ce) {
               System.out.println("Caught an ClientException, which means the client encountered "
                       + "a serious internal problem while trying to communicate with OSS, "
                       + "such as not being able to access the network.");
               System.out.println("Error Message:" + ce.getMessage());
           } finally {
               if (ossClient != null) {
                   ossClient.shutdown();
               }
           }
       }
   }
   ```

## 付费规则

流量要钱

存储的空间要钱
