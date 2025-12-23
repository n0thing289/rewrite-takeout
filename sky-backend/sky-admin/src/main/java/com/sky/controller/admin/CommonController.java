package com.sky.controller.admin;

import com.sky.result.ApiResult;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/admin/common")
public class CommonController {

    @PostMapping("/upload")
    public ApiResult<?> upload(@RequestParam MultipartFile file){
        //TODO 上传到阿里云 oos
        ClassPathResource classPathResource = new ClassPathResource("");
        String path = classPathResource.getPath();

        return ApiResult.success();
    }
}
