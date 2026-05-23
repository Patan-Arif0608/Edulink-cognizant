package com.edulink.courseservice.service;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import com.mongodb.client.gridfs.model.GridFSFile;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.gridfs.GridFsOperations;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Service
public class GridFsService {

    @Autowired
    private GridFsTemplate gridFsTemplate;

    @Autowired
    private GridFsOperations gridFsOperations;

    public String uploadFile(MultipartFile file, String courseId) throws IOException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File cannot be empty");
        }

        try (InputStream inputStream = file.getInputStream()) {
            return gridFsTemplate.store(
                inputStream,
                file.getOriginalFilename(),
                file.getContentType(),
                new Document("courseId", courseId)
            ).toHexString();
        }
    }

    public byte[] downloadFile(String fileId) throws IOException {
        try {
            ObjectId objectId = new ObjectId(fileId);
            GridFSFile gridFSFile = gridFsTemplate.findOne(new Query(Criteria.where("_id").is(objectId)));
            
            if (gridFSFile == null) {
                throw new IllegalArgumentException("File not found with ID: " + fileId);
            }

            try (InputStream inputStream = gridFsOperations.getResource(gridFSFile).getInputStream()) {
                return IOUtils.toByteArray(inputStream);
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid file ID format: " + fileId, e);
        }
    }

    public void deleteFile(String fileId) {
        try {
            ObjectId objectId = new ObjectId(fileId);
            gridFsTemplate.delete(new Query(Criteria.where("_id").is(objectId)));
        } catch (IllegalArgumentException e) {
        }
    }

    public GridFSFile getFileMetadata(String fileId) {
        try {
            ObjectId objectId = new ObjectId(fileId);
            return gridFsTemplate.findOne(new Query(Criteria.where("_id").is(objectId)));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }


    public long getFileSize(String fileId) {
        GridFSFile gridFSFile = getFileMetadata(fileId);
        return gridFSFile != null ? gridFSFile.getLength() : 0;
    }

    public String getFileName(String fileId) {
        GridFSFile gridFSFile = getFileMetadata(fileId);
        return gridFSFile != null ? gridFSFile.getFilename() : null;
    }

    public String getContentType(String fileId) {
        GridFSFile gridFSFile = getFileMetadata(fileId);
        if (gridFSFile != null && gridFSFile.getMetadata() != null) {
            String contentType = gridFSFile.getMetadata().getString("_contentType");
            return contentType != null ? contentType : "application/octet-stream";
        }
        return "application/octet-stream";
    }
}
