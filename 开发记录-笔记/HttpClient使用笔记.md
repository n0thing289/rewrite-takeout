## HttpClient

## 核心API

HttpClient、HttpClients、CloseableHttpClient、HttpGet、HttpPost



## 核心编码步骤：

1. 创建HttpClient
2. 创建Http请求
3. 调用execute方法执行



## 使用方法

```java
		//调用wx接口服务获得当前用户的openid
        CloseableHttpClient client = null;
        CloseableHttpResponse response = null;
        WechatLoginVO loginVO = null;
        UserLoginVO vo = new UserLoginVO();
        try {
            client = HttpClientBuilder.create().build();
            String requestUrl = String.format("https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=%s",
                    WXProperties.appid, WXProperties.secret, code, "authorization_code");
            HttpGet request = new HttpGet(requestUrl);
            response = client.execute(request);
            InputStream content = response.getEntity().getContent();
            loginVO = new ObjectMapper().readValue(content, WechatLoginVO.class);
        } catch (Exception e) {
            throw new RuntimeException(MessageConstant.LOGIN_FAILED);
        }
        finally {
            if (client != null) {
                try {
                    client.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (response != null) {
                try {
                    response.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
```

