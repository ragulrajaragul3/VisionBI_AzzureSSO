package com.vision.util;

import java.io.File;
import java.io.FileOutputStream;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;  
public class TableExample {  
    public static void main(String[] args)throws Exception {  
          XWPFDocument document= new XWPFDocument();  
          try(FileOutputStream out = new FileOutputStream(new File("C:\\xluploadlogs\\Javatpoint.docx"))){  
        	  System.out.println("Start Wrting Data");
        	  // Creating Table  
              XWPFTable tab = document.createTable();  
              XWPFTableRow row = tab.getRow(0); // First row
              // Columns  
              row.getCell(0).setText("Sl. No.");
              row.getCell(0).setColor("Blue");
              row.addNewTableCell().setText("Name");  
              row.addNewTableCell().setText("Email");  
              row = tab.createRow(); // Second Row  
              row.getCell(0).setText("1.");  
              row.getCell(1).setText("Irfan");  
              row.getCell(2).setText("irfan@gmail.com");  
              row = tab.createRow(); // Third Row  
              row.getCell(0).setText("2.");  
              row.getCell(1).setText("Mohan");  
              row.getCell(2).setText("mohan@gmail.com");        
              document.write(out);
              System.out.println("Successfully written");  
          }catch(Exception e) {  
              System.out.println(e);  
          }  
       }  
} 