package com.sky.utils;

import com.aliyun.oss.*;
import com.aliyun.oss.common.auth.DefaultCredentialProvider;
import com.aliyun.oss.common.comm.SignVersion;
import com.aliyun.oss.model.Bucket;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import com.sky.exception.BaseException;
import com.sky.properties.OSSProperties;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.util.List;

@Slf4j
public class AliOSSUtils {

    private static final String accessKeyId = OSSProperties.ACCESS_KEY_ID;
    private static final String endpoint = OSSProperties.ENDPOINT;
    private static final String accessKeySecret = OSSProperties.ACCESS_KEY_SECRET;
    private static final String bucketName = OSSProperties.BUCKET_NAME;
    private static final String region = OSSProperties.REGION;

    static {
        OSS ossClient = null;
        try {
            //启动 检测oss服务
            ossClient = start(accessKeyId, accessKeySecret, region, endpoint);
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
            throw new BaseException("ALIOSS自检异常: "+ e.getMessage());
        }
        // 释放资源
        ossClient.shutdown();
        log.info("自检OSS客户端已关闭,对后续oss无影响");
    }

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
//        // 列出当前用户的所有Bucket
//        List<Bucket> buckets = ossClient.listBuckets();
//        System.out.println("成功连接到OSS服务，当前账号下的Bucket列表：");
//        if (buckets.isEmpty()) {
//            System.out.println("当前账号下暂无Bucket");
//        } else {
//            for (Bucket bucket : buckets) {
//                System.out.println("- " + bucket.getName());
//            }
//        }
//        // 释放资源
//        ossClient.shutdown();
//        System.out.println("OSS客户端已关闭");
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
            log.info("oss: 即将上传{}",objectName);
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
}
