/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poly.java2.services;

import com.poly.java2.config.DatabaseConnection;
import com.poly.java2.entities.DocumentCopy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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
