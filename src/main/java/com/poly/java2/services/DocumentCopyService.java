/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poly.java2.services;

import com.poly.java2.config.DatabaseConnection;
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
}
