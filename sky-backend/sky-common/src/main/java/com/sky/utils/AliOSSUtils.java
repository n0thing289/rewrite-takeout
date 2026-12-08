package com.sky.utils;

import com.aliyun.oss.ClientException;
import com.aliyun.oss.ClientBuilderConfiguration;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.OSSException;
import com.aliyun.oss.common.auth.DefaultCredentialProvider;
import com.aliyun.oss.common.comm.SignVersion;
import com.aliyun.oss.model.Bucket;
import com.aliyun.oss.model.PutObjectRequest;
import com.sky.exception.BaseException;
import com.sky.properties.OSSProperties;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.util.List;

/**
 * 封装好的阿里云oss工具类
 * 配置来自 OSSProperties（application-{profile}.yml 的 sky.aliyunOSS）
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AliOSSUtils {

    private final OSSProperties ossProperties;

    /**
     * 启动时检测一次 OSS 连通性；配置缺失或网络不通只告警，不阻断启动
     */
    @PostConstruct
    public void checkOss() {
        try {
            OSS ossClient = start();
            List<Bucket> buckets = ossClient.listBuckets();
            log.info("成功连接到OSS服务，当前账号下的Bucket列表：");
            if (buckets.isEmpty()) {
                log.info("当前账号下暂无Bucket");
            } else {
                buckets.forEach(bucket -> log.info("- {}", bucket.getName()));
            }
            ossClient.shutdown();
        } catch (Exception e) {
            log.warn("ALIOSS客户端构建异常（不影响启动）: {}", e.getMessage());
        }
    }

    /**
     * 根据配置创建oss客户端
     */
    public OSS start() {
        String accessKeyId = require("aliyunKeyId", ossProperties.getAliyunKeyId());
        String accessKeySecret = require("aliyunKeySecret", ossProperties.getAliyunKeySecret());
        String endpoint = require("endpoint", ossProperties.getEndpoint());
        String region = require("region", ossProperties.getRegion());
        // bucketName 在 upload / removeByImgUrl 中使用，一并提前校验
        require("bucketName", ossProperties.getBucketName());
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

    private static String require(String name, String value) {
        if (value == null || value.isBlank()) {
            throw new BaseException("缺少 OSS 配置：请检查 application-{profile}.yml 中的 sky.aliyunOSS." + name);
        }
        return value;
    }

    /**
     * 将文件上传至默认sky-take-out bucket
     *
     * @param bytes
     * @param objectName
     */
    public String upload(byte[] bytes, String objectName) {
        OSS oss = null;
        try {
            log.info("oss: 即将上传{}", objectName);
            oss = start();
            PutObjectRequest objectRequest = new PutObjectRequest(
                    ossProperties.getBucketName(), objectName, new ByteArrayInputStream(bytes));
            oss.putObject(objectRequest);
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
                .append(ossProperties.getBucketName())
                .append(".")
                .append(ossProperties.getEndpoint())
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
    public void removeByImgUrl(String imgUrl) {
        String objectName = imgUrl.substring(imgUrl.lastIndexOf("/") + 1);
        OSS ossClient = null;
        try {
            //构建客户端
            ossClient = start();
            // 删除文件或目录。如果要删除目录，目录必须为空。
            ossClient.deleteObject(ossProperties.getBucketName(), objectName);
            if (!ossClient.doesObjectExist(ossProperties.getBucketName(), objectName)) {
                log.info("{}删除成功", objectName);
            }
        } catch (OSSException oe) {
            log.error("Caught an OSSException, which means your request made it to OSS, "
                    + "but was rejected with an error response for some reason.");
            log.error("Error Message: {}", oe.getErrorMessage());
            log.error("Error Code: {}", oe.getErrorCode());
            log.error("Request ID: {}", oe.getRequestId());
            log.error("Host ID: {}", oe.getHostId());
        } catch (ClientException ce) {
            log.error("Caught an ClientException, which means the client encountered "
                    + "a serious internal problem while trying to communicate with OSS, "
                    + "such as not being able to access the network.");
            log.error("Error Message: {}", ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }
}
