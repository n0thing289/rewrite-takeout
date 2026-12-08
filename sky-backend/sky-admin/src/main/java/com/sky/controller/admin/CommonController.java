package com.sky.controller.admin;

import com.sky.exception.BaseException;
import com.sky.result.Result;
import com.sky.utils.AliOSSUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/admin/common")
@Slf4j
@Tag(name = "通用接口", description = "文件上下传")
public class CommonController {

    @Resource
    private AliOSSUtils aliOSSUtils;

    /**
     * 文件上传
     *
     * @param file
     * @return
     */
    @PostMapping("/upload")
    @Operation(summary = "文件上传", responses = @ApiResponse(description = "返回文件上传路径"))
    public Result<String> upload(@RequestParam MultipartFile file) {
        try {
            //read file
            String filename = file.getOriginalFilename();
            String extra = filename.substring(filename.lastIndexOf("."));
            String finalName = UUID.randomUUID() + extra;
            //上传到阿里云 oos
            String upload = aliOSSUtils.upload(file.getBytes(), finalName);
            return Result.success(null, upload);
        } catch (Exception e) {
            throw new BaseException("文件上传异常: " + e.getMessage());
        }
    }
}
