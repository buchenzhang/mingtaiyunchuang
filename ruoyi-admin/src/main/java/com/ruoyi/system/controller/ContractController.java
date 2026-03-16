package com.ruoyi.system.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.system.domain.Audit;
import com.ruoyi.system.domain.ContractData;
import com.ruoyi.system.service.IAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @Author: Zing
 * @Date: 2025/04/03/23:01
 * @Description:
 */
@RestController
@RequestMapping("/contract")
public class ContractController {
    @Autowired
    private IAuditService auditService;

    // 从配置文件中获取存储路径，默认是项目根目录下的uploads文件夹
    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    @Autowired
    private ResourceLoader resourceLoader;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadPdf(MultipartFile file, @RequestParam("contractDataJson") String contractDataJson) {

        // 1. 检查文件是否为空
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("请选择要上传的文件");
        }

        // 2. 检查文件类型是否为PDF
        if (!"application/pdf".equals(file.getContentType())) {
            return ResponseEntity.badRequest().body("只支持PDF文件上传");
        }

        try {

            // 3. 创建上传目录（如果不存在）
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 手动解析 JSON
            ObjectMapper objectMapper = new ObjectMapper();
            ContractData contractData = objectMapper.readValue(contractDataJson, ContractData.class);

            String newFilename = contractData.getContractNumber()+".pdf";

            // 5. 保存文件
            System.out.println(contractData);
            Path filePath = uploadPath.resolve(newFilename);
            file.transferTo(filePath.toFile());
            Audit audit = new Audit();
            audit.setCustomerName(contractData.getDemandCompany());
            audit.setContractCode(contractData.getContractNumber());
            audit.setContractTime(contractData.getSignDate());
            audit.setContractAddress(filePath.toString());
            auditService.insertAudit(audit);

            // 7. 返回成功响应
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "文件上传成功");
            response.put("filename", newFilename);
            response.put("filePath", filePath.toString());

            return ResponseEntity.ok(response);

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("文件上传失败: " + e.getMessage());
        }
    }

    public String getProjectPath() throws IOException {
        Resource resource = resourceLoader.getResource("classpath:");
        return resource.getFile().getAbsolutePath();
    }

    // 生成唯一文件名（日期+UUID）
    private String generateUniqueFilename() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
        String dateStr = dateFormat.format(new Date());
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return "contract_" + dateStr + "_" + uuid;
    }
}
