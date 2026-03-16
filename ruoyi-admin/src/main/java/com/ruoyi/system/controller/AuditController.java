package com.ruoyi.system.controller;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.Audit;
import com.ruoyi.system.service.IAuditService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审计Controller
 *
 * @author ruoyi
 * @date 2025-04-04
 */
@RestController
@RequestMapping("/system/audit")
public class AuditController extends BaseController
{
    @Autowired
    private IAuditService auditService;

    // 从配置文件中获取存储路径，默认是项目根目录下的uploads文件夹
    @Value("${file.upload-dir:uploads}")
    private String uploadDir;



    @GetMapping("/nextcontractid")
    public AjaxResult nextContractId()
    {
        Long id = auditService.nextContractId();
        return success(id + 1);
    }


    @PostMapping("/getContractPdf/contract/{id}")
    public void getContractPdfByContractNumber(@PathVariable("id") String id, HttpServletResponse response) throws Exception {
        // 1. 从文件系统或数据库获取PDF文件
        Audit audit = auditService.selectAuditByContractNumber(id);
        getContractPDF(audit,response);
    }

    public void getContractPDF(Audit audit, HttpServletResponse response) throws IOException {
        Path filePath = Paths.get(audit.getContractAddress()).toAbsolutePath();
        Resource resource = new UrlResource(filePath.toUri());

        // 2. 验证文件是否存在
        if (!resource.exists()) {
            response.sendError(HttpStatus.NOT_FOUND.value(), "PDF文件不存在");
            return;
        }

        // 3. 获取文件名
        String fileName = filePath.getFileName().toString();

        // 4. 设置响应头
        response.setContentType(MediaType.APPLICATION_PDF_VALUE);
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"");
        response.setContentLengthLong(resource.contentLength());

        // 5. 将文件内容写入响应输出流
        try (InputStream inputStream = resource.getInputStream();
             OutputStream outputStream = response.getOutputStream()) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            outputStream.flush();
        }
    }


    @PostMapping("/getContractPdf/{id}")
    public void getContractPdf(@PathVariable("id") Long id, HttpServletResponse response) throws Exception {
        // 1. 从文件系统或数据库获取 PDF 文件
        System.out.println(id);
        Audit audit = auditService.selectAuditById(id);
        getContractPDF(audit,response);

    }

    /**
     * 根据文件名下载 ZIP 压缩包
     * @param fileName 文件名称（zip 格式的压缩包）
     * @param response HTTP 响应
     * @throws Exception 异常
     */
    @PostMapping("/downloadZip/{fileName}")
    public void downloadZipFile(@PathVariable("fileName") String fileName, HttpServletResponse response) throws Exception {
        // 1. 构建文件路径（从固定上传目录读取）
        Path filePath = Paths.get(uploadDir, fileName).toAbsolutePath();
        Resource resource = new UrlResource(filePath.toUri());

        // 2. 验证文件是否存在
        if (!resource.exists()) {
            response.sendError(HttpStatus.NOT_FOUND.value(), "ZIP 文件不存在：" + fileName);
            return;
        }

        // 3. 验证文件是否为 ZIP 格式
        if (!fileName.toLowerCase().endsWith(".zip")) {
            response.sendError(HttpStatus.BAD_REQUEST.value(), "只支持 ZIP 格式的文件下载");
            return;
        }

        // 4. 设置响应头
        response.setContentType("application/zip");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"");
        response.setContentLengthLong(resource.contentLength());

        // 5. 将文件内容写入响应输出流
        try (InputStream inputStream = resource.getInputStream();
             OutputStream outputStream = response.getOutputStream()) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            outputStream.flush();
        }
    }

    /**
     * 查询审计列表
     */
    @PreAuthorize("@ss.hasPermi('system:audit:list')")
    @GetMapping("/list")
    public TableDataInfo list(Audit audit)
    {
        startPage();
        audit.setDelete(0);
        List<Audit> list = auditService.selectAuditList(audit);
        return getDataTable(list);
    }

    /**
     * 导出审计列表
     */
    @PreAuthorize("@ss.hasPermi('system:audit:export')")
    @Log(title = "审计", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Audit audit)
    {
        List<Audit> list = auditService.selectAuditList(audit);
        ExcelUtil<Audit> util = new ExcelUtil<Audit>(Audit.class);
        util.exportExcel(response, list, "审计数据");
    }

    /**
     * 获取审计详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:audit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(auditService.selectAuditById(id));
    }

    /**
     * 新增审计
     */
    @PreAuthorize("@ss.hasPermi('system:audit:add')")
    @Log(title = "审计", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Audit audit)
    {
        return toAjax(auditService.insertAudit(audit));
    }

    /**
     * 修改审计
     */
    @PreAuthorize("@ss.hasPermi('system:audit:edit')")
    @Log(title = "审计", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Audit audit)
    {
        return toAjax(auditService.updateAudit(audit));
    }




    @Log(title = "审计通过", businessType = BusinessType.DELETE)
    @DeleteMapping("/accept/{ids}")
    public AjaxResult accept(@PathVariable Long[] ids)
    {
        return toAjax(auditService.accept(ids));
    }

    /**
     * 删除审计-发送到审计结果
     */
    @PreAuthorize("@ss.hasPermi('system:audit:remove')")
    @Log(title = "审计", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(auditService.deleteAuditByIds(ids));
    }
}
