package com.dev.report.component;

public class FileDataViewModel {
    private String fileName; //ชื่อไฟล์
    private String fileContent; //base64
    private String fileType;//เช่น pdf excel

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileContent() {
        return fileContent;
    }

    public void setFileContent(String fileContent) {
        this.fileContent = fileContent;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }
}
