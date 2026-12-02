/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.poly.java2.enums;

/**
 *
 * @author trongnghia
 */

// Tạo 3 enum tương ứng
// - LOST: Thất lạc
// - DAMAGED: Hư hỏng
// - GOOD: Tốt

// Demo enum có 3 nội dung
// - Key word: LOST, DAMEGED
// - Value: 1, 2, 3
// - Description: Thất lạc,...


// Đối với enum này chỉ có 2 giá trị
// - Key word: LOST, DAMEGED
// - Value <=> Key word
// - Description: Thất lạc,...
public enum DocumentCopyStatus {
    LOST("Thất lạc"),
    DAMEGED("Hư hỏng"),
    GOOD("Tốt");
    
    private final String desc;

    private DocumentCopyStatus(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }
    
//  Dùng để lấy giá trị của keyword 
    public String getValue(){
        return this.name();
    }
    
//    trim() => Tránh viết dư khoản trắng "GOOD "
//    toUpperCase() => Viết hoa tránh TH nhập "good"
    public static DocumentCopyStatus getDocumentCopyStatus(String status){
        if(status == null) return null;
        
        try{
            return DocumentCopyStatus
                    .valueOf(status.trim().toUpperCase());
        }catch(Exception e){
            return null;
        }
    }
}


//CONSTRAINT [CK_document_copies_status] CHECK ([status]='LOST' OR [status]='DAMAGED' OR [status]='GOOD'),