/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poly.java2.services;

import com.poly.java2.config.DatabaseConnection;
import com.poly.java2.entities.DocumentCopy;
import com.poly.java2.enums.DocumentCopyStatus;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author trongnghia
 */
public class DocumentCopyService {
    
    public static int countByDocumentId(int documentId){
        try{
            Connection conn = DatabaseConnection.getConnection();
            
            String sql = "SELECT COUNT(id) AS copy_count FROM document_copies "
                    + "WHERE document_id=?";
            
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, documentId);
            
            ResultSet resultSet = statement.executeQuery();
            
            if(resultSet.next()){
                return resultSet.getInt("copy_count");
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return 0;
    }
    
    public static boolean deleteByDocumentId(int documentId){
        try{
            Connection conn = DatabaseConnection.getConnection();
            
            String sql = "DELETE FROM document_copies WHERE document_id=?";
            
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, documentId);
            
            int rowUpdate = statement.executeUpdate();
            
            return rowUpdate != 0;
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return false;
    }
    
    public static boolean insertDocumentCopy(DocumentCopy documentCopy){
        try{
            Connection conn = DatabaseConnection.getConnection();
            
            String sql = "INSERT INTO document_copies(document_id, status)"
                    + " VALUES(?, ?)";
            
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, documentCopy.getDocument().getId());
            statement.setString(2, documentCopy.getStatus().getValue());
            
            int rowUpdate = statement.executeUpdate();
            
            return rowUpdate != 0;
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    
    public static List<DocumentCopy> getByDocumentId(int documentId){
        List<DocumentCopy> documentCopies = new ArrayList<DocumentCopy>();
        try{
            Connection conn = DatabaseConnection.getConnection();
            
            String sql = "SELECT * FROM document_copies "
                    + "WHERE document_id=?";
            
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, documentId);
            
            ResultSet resultSet = statement.executeQuery();
            
            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String status = resultSet.getString("status");
                
                DocumentCopy documentCopy = new DocumentCopy();
                documentCopy.setId(id);
                documentCopy.setStatus(DocumentCopyStatus
                        .getDocumentCopyStatus(status));
                
                documentCopy
                        .setDocument(DocumentServices
                                .findById(documentId));
                
                documentCopies.add(documentCopy);
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return documentCopies;
    }
    
    public static boolean updateStatus(int id, DocumentCopyStatus status){
        try{
            Connection conn = DatabaseConnection.getConnection();
            
//            Cập nhật trạng thái của bản sau
            String sql = "UPDATE document_copies SET status=? WHERE id=?";
            
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1, status.getValue());
            statement.setInt(2, id);
            
            int rowUpdate = statement.executeUpdate();
            
//            Nếu rowUpdate > 0 => Cập nhật được số lượng hàng tưng ứng với số trả về 
//            Nếu rowUpdate == 0 => Không cập nhật được hàng nào
            return rowUpdate > 0;
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return false;
    }
    
    public static boolean deleteDocumentCopy(int id){
        try{
            Connection conn = DatabaseConnection.getConnection();
            
//            Cập nhật trạng thái của bản sau
            String sql = "DELETE FROM document_copies WHERE id=?";
            
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, id);
            
            int rowUpdate = statement.executeUpdate();
            
//            Nếu rowUpdate > 0 => Cập nhật được số lượng hàng tưng ứng với số trả về 
//            Nếu rowUpdate == 0 => Không cập nhật được hàng nào
            return rowUpdate > 0;
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return false;
    }
    
//    Cần thêm một phương thức lấy thông tin bản copy từ id
//    Dùng để kiểm tra bản copy cần thay đổi có tồn tại trong DB hay không?
    
    public static DocumentCopy findById(int id){
        try{
            Connection conn = DatabaseConnection.getConnection();
            
            String sql = "SELECT * FROM document_copies WHERE id=?";
            
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, id);
            
//            Do đang where theo id nên chắc chắn chỉ có 1 hoặc không có dòng nào ở sql
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()){
                String status = resultSet.getString("status");
                int documentId = resultSet.getInt("document_id");
                
                DocumentCopy documentCopy = new DocumentCopy();
                documentCopy.setId(id);
                documentCopy.setStatus(DocumentCopyStatus
                        .getDocumentCopyStatus(status));
                
                documentCopy
                        .setDocument(DocumentServices
                                .findById(documentId));
                
                return documentCopy;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return null;
    }
}


//CREATE TABLE [dbo].[document_copies] (
//    [id]          INT          IDENTITY (1, 1) NOT NULL,
//    [document_id] INT          NOT NULL,
//    [status]      VARCHAR (20) CONSTRAINT [DF_document_copies_status] DEFAULT ('GOOD') NOT NULL,
//    CONSTRAINT [PK_document_copies] PRIMARY KEY CLUSTERED ([id] ASC),
//    CONSTRAINT [CK_document_copies_status] CHECK ([status]='LOST' OR [status]='DAMAGED' OR [status]='GOOD'),
//    CONSTRAINT [FK_document_copies_documents] FOREIGN KEY ([document_id]) REFERENCES [dbo].[documents] ([id]) ON DELETE CASCADE
//);
//
//
//GO
//CREATE NONCLUSTERED INDEX [IX_document_copies_document_id]
//    ON [dbo].[document_copies]([document_id] ASC);
//
