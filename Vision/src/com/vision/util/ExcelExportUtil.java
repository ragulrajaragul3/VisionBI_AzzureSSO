package com.vision.util;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.commons.net.util.Base64;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.BuiltinFormats;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.ss.util.SheetUtil;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.Units;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFPicture;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.util.StringUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.RCReportFieldsVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.TemplateNameVb;
import com.vision.vb.VcRGColumnMetadataVb;
import com.vision.vb.VcReportGenDataDisplayVb;
import com.vision.vb.VcReportGenerationVb;
import com.vision.vb.WidgetVb;


public class ExcelExportUtil {
	
	public static Logger logger = Logger.getLogger(ExcelExportUtil.class);

	public static int MAX_FETCH_RECORDS = 3000;
	public static int CELL_STYLE_HEADER_CAP_COL = 0; //csHeaderCaptionCol
	public static int CELL_STYLE_MID_HEADER_CAP_COL = 1; //csMidHeaderCaptionCol
	public static int CELL_STYLE_HEADER_DATA_COL = 2; //csHeaderDataCol
	public static int CELL_STYLE_DETAILS_CAP_COL = 3; //csDataAlt1 - White back ground
	public static int CELL_STYLE_DETAILS_CAP_COL_ALT = 4; //csDataAlt2 -Cream back Ground
	public static int CELL_STYLE_DETAILS_DATA_COL = 5; //csDataAlt1Data - White back ground - For Numeric Fields
	public static int CELL_STYLE_DETAILS_DATA_COL_ALT = 6; //csDataAlt2Data -Cream back Ground - For Numeric Fields
	public static int CELL_STYLE_SUMMERY_CAP_COL = 7; //csSumary 
	public static int CELL_STYLE_SUMMERY_DATA_COL = 8; //csSumaryData - For Numeric Fields
	public static int CELL_STYLE_SUMMERY_CAP_COL_ALT = 9; //csSumaryAlt2 - Cream back Ground 
	public static int CELL_STYLE_SUMMERY_DATA_COL_ALT = 10; //csSumaryData - Cream back Ground  - For Numeric Fields
	public static int CELL_STYLE_TITLE_CAP = 11; // csTitleCaption - require for Scheduler
	public static int CELL_STYLE_PROMPTS = 12; // csPrompt - require for Scheduler
	public static int CELL_STYLE_HEADER_CAP_COL_TOP = 13; //csHeaderCaptionColTop
	
	public static int CELL_STYLE_DETAILS_DATA_COL_COUNT = 14; //csDataAlt1Data - White back ground - For Numeric Fields (Non Decimals)
	public static int CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT = 15; //csDataAlt2Data -Cream back Ground - For Numeric Fields (Non Decimals)
	public static int CELL_STYLE_SUMMERY_DATA_COL_COUNT = 16; //csSumaryData - For Numeric Fields (Non Decimals)
	public static int CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT = 17; //csSumaryData - Cream back Ground  - For Numeric Fields  (Non Decimals)
	public static int CELL_STYLE_TITLES = 18; //csSumaryData
	
	public static int CATPTION_DATA = 19;
	public static int NUMBERS_DATA = 20;
	public static int DATA_IN_RED_COLOR = 21;
	public static int DATA_IN_GREEN_COLOR = 22;
	public static int DATA_IN_YELLOW_COLOR = 23;
	public static int CATPTION_DATA_SPAN = 24;
	public static int CELL_STYLE_NEGATIVE_DATA_COL = 27; //csSumaryData - For Numeric Negative Fields
	public static int CELL_STYLE_NEGATIVE_DATA_COL_BOLD = 28; //csSumaryData - For Numeric Negative Fields
	
	public static final String CAP_COL = "captionColumn";
	public static final String DATA_COL = "dataColumn";
	
	public static XSSFCellStyle createStyle1(Workbook workBook, XSSFColor color, short allign, Font font, 
			String formatString, short borderBottom, XSSFColor borderBottomColor){
		XSSFCellStyle style = (XSSFCellStyle)workBook.createCellStyle();
		style.setFillForegroundColor(color);
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    style.setAlignment(allign);
	    style.setVerticalAlignment(VerticalAlignment.CENTER);
	    style.setFont(font);
	    if(formatString != null){
	    	style.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));	
	    }
	    style.setBorderTop(CellStyle.BORDER_THIN);
	    style.setBorderBottom(CellStyle.BORDER_THIN);
	    style.setBorderLeft(CellStyle.BORDER_THIN);
	    style.setBorderRight(CellStyle.BORDER_THIN);
	    return style;
	}
	
	public static XSSFCellStyle createStyle(Workbook workBook, XSSFColor color, short allign, Font font, 
			String formatString, short borderBottom, XSSFColor borderBottomColor){
		XSSFCellStyle style = (XSSFCellStyle)workBook.createCellStyle();
		style.setFillForegroundColor(color);
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    style.setAlignment(allign);
	    style.setFont(font);
	    if(formatString != null){
	    	style.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));	
	    }
	    style.setBorderTop(CellStyle.BORDER_THIN);
	    style.setBorderBottom(CellStyle.BORDER_THIN);
	    style.setBorderLeft(CellStyle.BORDER_THIN);
	    style.setBorderRight(CellStyle.BORDER_THIN);
	    return style;
	}
	
	public static Font createFont(Workbook workBook, short colorIdx, short fontWeight, String fontName, int heightInPoints){
		Font font = workBook.createFont();
		font.setColor(colorIdx);
		font.setBoldweight(fontWeight);
		font.setFontName(fontName);
		font.setFontHeightInPoints((short)heightInPoints);
		return font;
	}
	public static Map<Integer, XSSFCellStyle> createStyles(Workbook workBook){
        Map<Integer, XSSFCellStyle> styles = new HashMap<Integer, XSSFCellStyle>();
		Font fontHeader = createFont(workBook, IndexedColors.WHITE.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		Font fontData  = createFont(workBook, IndexedColors.BLACK.index, Font.BOLDWEIGHT_NORMAL, "Verdana", 10);
		Font fontSummary = createFont(workBook, IndexedColors.BLACK.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		Font fontHeaderTitle = createFont(workBook, IndexedColors.GREEN.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		
		byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
		XSSFColor greenXClor = new XSSFColor(greenClr);
		
		byte[] pinkClr = {(byte) 230, (byte) 184, (byte) 183};
		XSSFColor pinkXClor = new XSSFColor(pinkClr);
		
		XSSFColor whiteClr = new XSSFColor();
	    whiteClr.setIndexed(IndexedColors.WHITE.index);
	    
	    byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
		XSSFColor creemXClor = new XSSFColor(creemClr);
		
		byte[] darkPinkClr = {(byte) 177, (byte) 19, (byte) 27};
		XSSFColor blackClr = new XSSFColor(darkPinkClr);
		
		byte[] DgreenClr = {(byte) 54, (byte) 67, (byte) 27};
		XSSFColor DgreenXClor = new XSSFColor(DgreenClr);
		
		
		byte[] GreenClr = {(byte) 0, (byte) 176, (byte) 80};
		XSSFColor greenColor = new XSSFColor(GreenClr);
		
		byte[] RedClr = {(byte) 255, (byte) 0, (byte) 0};
		XSSFColor redClr = new XSSFColor(RedClr);
		
		byte[] YellowClr = {(byte) 255, (byte) 192, (byte) 0};
		XSSFColor yellowClr = new XSSFColor(YellowClr);
		
		Font fontRed = createFont(workBook, IndexedColors.RED.index, Font.BOLDWEIGHT_NORMAL, "verdana", 10);
		Font fontRedBold = createFont(workBook, IndexedColors.RED.index, Font.BOLDWEIGHT_BOLD, "verdana", 10);
		
		XSSFCellStyle csHeaderCaptionColTop = createStyle(workBook, greenXClor, CellStyle.ALIGN_CENTER, fontHeader, null, CellStyle.BORDER_NONE , null); //For Multi headers reports
		XSSFCellStyle csHeaderCaptionCol =  createStyle(workBook, greenXClor, CellStyle.ALIGN_CENTER, fontHeader, null, CellStyle.BORDER_NONE , null);// For header
		XSSFCellStyle csMidHeaderCaptionCol =  createStyle(workBook, DgreenXClor, CellStyle.ALIGN_LEFT, fontHeader, null, CellStyle.BORDER_NONE , null);// For Mid header
	    XSSFCellStyle csDataAlt1 = createStyle(workBook, whiteClr, CellStyle.ALIGN_GENERAL,fontData, BuiltinFormats.getBuiltinFormat(0), CellStyle.BORDER_MEDIUM, pinkXClor); //For Caption With background
	    XSSFCellStyle csDataAlt1Data =  createStyle(workBook, whiteClr, CellStyle.ALIGN_RIGHT, fontData, BuiltinFormats.getBuiltinFormat(4), CellStyle.BORDER_MEDIUM, pinkXClor); //For Data With background
	    XSSFCellStyle csDataAlt2 =  createStyle(workBook, creemXClor, CellStyle.ALIGN_GENERAL, fontData, BuiltinFormats.getBuiltinFormat(0), CellStyle.BORDER_MEDIUM, pinkXClor);//For Caption With out background
	    XSSFCellStyle csDataAlt2Data =  createStyle(workBook, creemXClor, CellStyle.ALIGN_RIGHT, fontData, BuiltinFormats.getBuiltinFormat(4), CellStyle.BORDER_MEDIUM, pinkXClor);//For Data With out background
		XSSFCellStyle csHeaderDataCol = createStyle(workBook, greenXClor, CellStyle.ALIGN_RIGHT, fontHeader, null, CellStyle.BORDER_NONE , null);// For header Right Align
		XSSFCellStyle csSumary = createStyle(workBook, whiteClr, CellStyle.ALIGN_GENERAL, fontSummary, null, CellStyle.BORDER_THIN, blackClr );
		XSSFCellStyle csReportTitle =  createStyle(workBook, whiteClr, CellStyle.ALIGN_CENTER, fontHeaderTitle, null, CellStyle.BORDER_NONE , greenXClor); //For Headings
		csSumary.setBorderTop(CellStyle.BORDER_THIN);
		csSumary.setTopBorderColor(blackClr);
		
		XSSFCellStyle csNegativeDataAlt =  createStyle(workBook, creemXClor, CellStyle.ALIGN_RIGHT, fontRed, BuiltinFormats.getBuiltinFormat(3), CellStyle.BORDER_MEDIUM, pinkXClor);//For Data With out background
		XSSFCellStyle csNegativeDataAltBold =  createStyle(workBook, creemXClor, CellStyle.ALIGN_RIGHT, fontRedBold, BuiltinFormats.getBuiltinFormat(3), CellStyle.BORDER_MEDIUM, pinkXClor);//For Bold Data With out background 
		
		XSSFCellStyle csSumaryData = createStyle(workBook, whiteClr, CellStyle.ALIGN_RIGHT, fontSummary, BuiltinFormats.getBuiltinFormat(4), CellStyle.BORDER_THIN, blackClr); //For Data Summary
		csSumaryData.setBorderTop(CellStyle.BORDER_THIN);
		csSumaryData.setTopBorderColor(blackClr);
		
		XSSFCellStyle csSumaryAlt2 = createStyle(workBook, creemXClor, CellStyle.ALIGN_GENERAL, fontSummary, null,CellStyle.BORDER_THIN, blackClr);
		csSumaryAlt2.setBorderTop(CellStyle.BORDER_THIN);
		csSumaryAlt2.setTopBorderColor(blackClr);
	
		XSSFCellStyle csSumaryDataAlt2 = createStyle(workBook, creemXClor, CellStyle.ALIGN_RIGHT, fontSummary, BuiltinFormats.getBuiltinFormat(4), CellStyle.BORDER_THIN, blackClr); //For Data Summary with Alt clr
		csSumaryDataAlt2.setBorderTop(CellStyle.BORDER_THIN);
		csSumaryDataAlt2.setTopBorderColor(blackClr);

		XSSFCellStyle csDataAlt1DataForCount =  createStyle(workBook, whiteClr, CellStyle.ALIGN_RIGHT, fontData, BuiltinFormats.getBuiltinFormat(3), CellStyle.BORDER_MEDIUM, pinkXClor); //For Data With background
		XSSFCellStyle csDataAlt2DataForCount =  createStyle(workBook, creemXClor, CellStyle.ALIGN_RIGHT, fontData, BuiltinFormats.getBuiltinFormat(3), CellStyle.BORDER_MEDIUM, pinkXClor);//For Data With out background
		XSSFCellStyle csSumaryDataForCount = createStyle(workBook, whiteClr, CellStyle.ALIGN_RIGHT, fontSummary, BuiltinFormats.getBuiltinFormat(3), CellStyle.BORDER_THIN, blackClr); //For Data Summary
		csSumaryDataForCount.setBorderTop(CellStyle.BORDER_THIN);
		csSumaryDataForCount.setTopBorderColor(blackClr);
		XSSFCellStyle csSumaryDataAlt2ForCount = createStyle(workBook, creemXClor, CellStyle.ALIGN_RIGHT, fontSummary, BuiltinFormats.getBuiltinFormat(3), CellStyle.BORDER_THIN, blackClr); //For Data Summary with Alt clr
		csSumaryDataAlt2ForCount.setBorderTop(CellStyle.BORDER_THIN);
		csSumaryDataAlt2ForCount.setTopBorderColor(blackClr);
		
		styles.put(CELL_STYLE_HEADER_CAP_COL_TOP, csHeaderCaptionColTop);
		styles.put(CELL_STYLE_HEADER_CAP_COL,csHeaderCaptionCol);
		styles.put(CELL_STYLE_MID_HEADER_CAP_COL,csMidHeaderCaptionCol);
		styles.put(CELL_STYLE_HEADER_DATA_COL, csHeaderDataCol);
		styles.put(CELL_STYLE_DETAILS_CAP_COL,csDataAlt1);
		styles.put(CELL_STYLE_DETAILS_CAP_COL_ALT,csDataAlt2);
		styles.put(CELL_STYLE_DETAILS_DATA_COL,csDataAlt1Data);
		styles.put(CELL_STYLE_DETAILS_DATA_COL_ALT,csDataAlt2Data);
		styles.put(CELL_STYLE_SUMMERY_CAP_COL,csSumary);
		styles.put(CELL_STYLE_SUMMERY_DATA_COL,csSumaryData);
		styles.put(CELL_STYLE_SUMMERY_CAP_COL_ALT,csSumaryAlt2);
		styles.put(CELL_STYLE_SUMMERY_DATA_COL_ALT,csSumaryDataAlt2);
		
		styles.put(CELL_STYLE_DETAILS_DATA_COL_COUNT,csDataAlt1DataForCount);
		styles.put(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT,csDataAlt2DataForCount);
		styles.put(CELL_STYLE_SUMMERY_DATA_COL_COUNT,csSumaryDataForCount);
		styles.put(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT,csSumaryDataAlt2ForCount);
		styles.put(CELL_STYLE_TITLES,csReportTitle);
		
		styles.put(CELL_STYLE_NEGATIVE_DATA_COL,csNegativeDataAlt);
		styles.put(CELL_STYLE_NEGATIVE_DATA_COL_BOLD,csNegativeDataAltBold);
		
		
		/* Added By Prakash for the Alco Dashboard - Start */
		XSSFCellStyle dataWithRedColor =  createStyle(workBook, redClr, CellStyle.ALIGN_RIGHT, fontData, BuiltinFormats.getBuiltinFormat(4), CellStyle.BORDER_MEDIUM , blackClr);
		dataWithRedColor.setBorderTop(CellStyle.BORDER_THIN);
		dataWithRedColor.setTopBorderColor(blackClr);
		
		XSSFCellStyle dataWithGreenColor =  createStyle(workBook, greenColor, CellStyle.ALIGN_RIGHT, fontData, BuiltinFormats.getBuiltinFormat(4), CellStyle.BORDER_MEDIUM , blackClr);
		dataWithGreenColor.setBorderTop(CellStyle.BORDER_THIN);
		dataWithGreenColor.setTopBorderColor(blackClr);
		
		XSSFCellStyle dataWithYellowColor =  createStyle(workBook, yellowClr, CellStyle.ALIGN_RIGHT, fontData, BuiltinFormats.getBuiltinFormat(4), CellStyle.BORDER_MEDIUM , blackClr);
		dataWithYellowColor.setBorderTop(CellStyle.BORDER_THIN);
		dataWithYellowColor.setTopBorderColor(blackClr);
		
		styles.put(DATA_IN_RED_COLOR, dataWithRedColor);
		styles.put(DATA_IN_GREEN_COLOR, dataWithGreenColor);
		styles.put(DATA_IN_YELLOW_COLOR, dataWithYellowColor);
		
		XSSFCellStyle reportsCaptionColumns = createStyle(workBook, whiteClr, CellStyle.ALIGN_GENERAL, fontData, null, CellStyle.BORDER_THIN, blackClr );
		reportsCaptionColumns.setBorderTop(CellStyle.BORDER_THIN);
		reportsCaptionColumns.setTopBorderColor(blackClr);
		styles.put(CATPTION_DATA, reportsCaptionColumns);
		
		XSSFCellStyle reportsCaptionColumnsRowSpan = createStyle1(workBook, greenXClor, CellStyle.ALIGN_CENTER, fontData, null, CellStyle.BORDER_THIN, blackClr );
		reportsCaptionColumnsRowSpan.setBorderTop(CellStyle.BORDER_THIN);
		reportsCaptionColumnsRowSpan.setTopBorderColor(blackClr);
		styles.put(CATPTION_DATA_SPAN, reportsCaptionColumnsRowSpan);
		
		XSSFCellStyle reportDataColumns = createStyle(workBook, whiteClr, CellStyle.ALIGN_RIGHT, fontData, BuiltinFormats.getBuiltinFormat(4), CellStyle.BORDER_THIN, blackClr); //For Data Summary
		reportDataColumns.setBorderTop(CellStyle.BORDER_THIN);
		reportDataColumns.setTopBorderColor(blackClr);
		styles.put(NUMBERS_DATA, reportDataColumns);
		
		/* End */
		
        return styles;
	}

	public static void createTemplateFile(File lFile){
		FileOutputStream  fileOS = null;
		try{
			if(lFile.exists()){
				lFile.delete();
			}
			lFile.createNewFile();
			SXSSFWorkbook workBook = new SXSSFWorkbook();
			workBook.createSheet();
			fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			fileOS = null;
			workBook = null;
		}catch(Exception e){
			if(fileOS != null){
				try{fileOS.close();}catch(Exception ex){}
			}
		}
	}
	
	public static void writeHeadersForListData(Sheet sheet, List<ColumnHeadersVb> columnHeaders, 
			Map<Integer, XSSFCellStyle> styles, int rowNum, Map<Integer,Integer> columnWidths){
			int colNum =0;
			Row row = null;
			Cell cell = null;
		row = sheet.createRow(rowNum);
		try{
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
				cell = row.createCell(colNum);
				String caption = columnHeadersVb.getCaption() == null ? " ": columnHeadersVb.getCaption();
				if(caption.contains(",")){
					String[] parts = caption.split(",");
					caption=parts[1];
				}
				cell.setCellValue(caption.replaceAll("_", " "));
				cell.setCellStyle(styles.get(CELL_STYLE_HEADER_CAP_COL));
				columnWidths.put(colNum,(int)getColumnWidth(cell, (styles.get(CELL_STYLE_HEADER_CAP_COL)).getFont(), true, columnWidths.get(colNum)));
				++colNum;
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}	
	
	public static int writeHeadersForListData(Workbook workBooktemp2, String color, ReportsWriterVb reportWriterVb, Sheet sheet, List<ColumnHeadersVb> columnHeaders, 
			Map<Integer, XSSFCellStyle> styles, int rowNum, Map<Integer,Integer> columnWidths){

		Font fontHeaderC = createFont(workBooktemp2, IndexedColors.WHITE.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
		XSSFColor rowClr = new XSSFColor(greenClr);
		if(ValidationUtil.isValid(color)){
			if(!color.contains("#")){
				color ="#"+color;
			}
			rowClr = new XSSFColor(CommonUtils.hex2Rgb(color));
		}
		XSSFCellStyle csHeaderCaptionColC = createStyle(workBooktemp2, rowClr, CellStyle.ALIGN_CENTER, fontHeaderC, null, CellStyle.BORDER_NONE , null); //For Multi headers reports
	
		XSSFColor greenXClor = new XSSFColor(greenClr);
		Font fontHeader = createFont(workBooktemp2, IndexedColors.WHITE.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		XSSFCellStyle csHeaderCaptionColTop = createStyle(workBooktemp2, greenXClor, CellStyle.ALIGN_CENTER, fontHeader, null, CellStyle.BORDER_NONE , null); //For Multi headers reports
		XSSFCellStyle csHeaderCaptionCol =  createStyle(workBooktemp2, greenXClor, CellStyle.ALIGN_LEFT, fontHeader, null, CellStyle.BORDER_NONE , null);// For header

		if(rowNum == 0 || rowNum == 1){
			rowNum = 5;
		}
		int colNum = 0; 
		Row row = null;
		Row row1 = null;
		Row row2 = null;
		Row row3 = null;
		Row row4 = null;
		Row row5 = null;
		Row row6 = null;
		Row row7 = null;
		Cell cell = null;
		int firstHeaderRowno = rowNum;
		for(int rowIndex = 1; rowIndex <= reportWriterVb.getLabelRowCount(); rowIndex++){
			if(rowIndex == 1){
				row1 = sheet.createRow(rowNum);
			}else if(rowIndex == 2){
				row2 = sheet.createRow(rowNum);
			}else if(rowIndex == 3){
				row3 = sheet.createRow(rowNum);
			}else if(rowIndex == 4){
				row4 = sheet.createRow(rowNum);
			}else if(rowIndex == 5){
				row5 = sheet.createRow(rowNum);
			}else if(rowIndex == 6){
				row6 = sheet.createRow(rowNum);
			}else if(rowIndex == 7){
				row7 = sheet.createRow(rowNum);
			}			
			for(int colIndex = 0; colIndex<reportWriterVb.getLabelColCount(); colIndex++){
				if(rowIndex == 1){
					cell = row1.createCell(colIndex);
				}else if(rowIndex == 2){
					cell = row2.createCell(colIndex);
				}else if(rowIndex == 3){
					cell = row3.createCell(colIndex);
				}else if(rowIndex == 4){
					cell = row4.createCell(colIndex);
				}else if(rowIndex == 5){
					cell = row5.createCell(colIndex);
				}else if(rowIndex == 6){
					cell = row6.createCell(colIndex);
				}else if(rowIndex == 7){
					cell = row7.createCell(colIndex);
				}
				if(ValidationUtil.isValid(workBooktemp2)){
					cell.setCellStyle(csHeaderCaptionColC);
				}else{
					cell.setCellStyle(csHeaderCaptionColTop);
				}
			}
			rowNum++;
		}		
		for(ColumnHeadersVb columnHeadersVb:columnHeaders){
			int rowStart = firstHeaderRowno+columnHeadersVb.getLabelRowNum()-1;
			int rowEnd = rowStart+(columnHeadersVb.getRowspan() != 0 ?columnHeadersVb.getRowspan()-1:0);
			int columnStart = columnHeadersVb.getLabelColNum()-1;
			int columnEnd = ((columnHeadersVb.getColspan()-1) == -1 ? 0 : columnHeadersVb.getColspan()-1);
			if(columnHeadersVb.getLabelRowNum() == 1){
				row = row1;
			}else if(columnHeadersVb.getLabelRowNum() == 2){
				row = row2;
			}else if(columnHeadersVb.getLabelRowNum() == 3){
				row = row3;
			}else if(columnHeadersVb.getLabelRowNum() == 4){
				row = row4;
			}else if(columnHeadersVb.getLabelRowNum() == 5){
				row = row5;
			}else if(columnHeadersVb.getLabelRowNum() == 6){
				row = row6;
			}else if(columnHeadersVb.getLabelRowNum() == 7){
				row = row7;
			}
			cell = row.getCell(columnStart);
			if(columnHeadersVb.getColspan() != 0 || columnHeadersVb.getRowspan() != 0){
				int end = columnStart+columnEnd;
				sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, columnStart, end));
			}
			if(ValidationUtil.isValid(workBooktemp2)){
				cell.setCellStyle(csHeaderCaptionColC);
			}else{
				cell.setCellStyle(csHeaderCaptionColTop);
			}
			cell.setCellValue(columnHeadersVb.getCaption().replaceAll("_", " "));
			if(columnHeadersVb.getCaption().contains("<br/>")){
				columnHeadersVb.setCaption(columnHeadersVb.getCaption().replaceAll("<br/>","\n"));
				cell.setCellValue(columnHeadersVb.getCaption().replaceAll("_", " "));
		        cell.getCellStyle().setWrapText(true);
			}
			columnWidths.put(colNum,(int)getColumnWidth(cell, csHeaderCaptionCol.getFont(), true, columnWidths.get(colNum)));
			if(columnHeadersVb.getColspan() == 0){
				//columnWidths.put(colNum,(int)getColumnWidth(cell, csHeaderCaptionCol.getFont(), true, columnWidths.get(colNum)));
				++colNum;
			}
		}
		return rowNum;
	}	
	
	private static double getColumnWidth(Cell cell, boolean useMergedCells, double width){
        DataFormatter formatter = new DataFormatter();
        int defaultCharWidth = 5 ;//(int)layout.getAdvance();
        double cellWidth = SheetUtil.getCellWidth(cell, defaultCharWidth, formatter, useMergedCells);
        if (cellWidth != -1) {
        	cellWidth *= 256;
		    int maxColumnWidth = 255*256; // The maximum column width for an individual cell is 255 characters
		    if (cellWidth > maxColumnWidth) {
		    	cellWidth = maxColumnWidth;
		    }
		    width = Math.max(width, cellWidth);
		}
        return width;
    }
	public static double getColumnWidth(Cell cell, Font font, boolean useMergedCells, double width){
        DataFormatter formatter = new DataFormatter();
        int defaultCharWidth = 5 ;//(int)layout.getAdvance();
        double cellWidth = SheetUtil.getCellWidth(cell, defaultCharWidth, formatter, useMergedCells);
        if (cellWidth != -1) {
        	cellWidth *= 256;
		    int maxColumnWidth = 255*256; // The maximum column width for an individual cell is 255 characters
		    if (cellWidth > maxColumnWidth) {
		    	cellWidth = maxColumnWidth;
		    }
		    width = Math.max(width, cellWidth);
		}
        return width;
    }	
	
	public static void addImageAndAutoSizeColsForListData(Workbook workBook, Sheet sheet, String imageData, int headerCnt, 
				int rowNum, Map<Integer,Integer> columnWidths){
		for(int loopCount=0; loopCount<headerCnt;loopCount++){
			sheet.setColumnWidth(loopCount, columnWidths.get(loopCount));
		}
		if(imageData != null){
			ClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,headerCnt), (short)4);
			anchor.setAnchorType(3);
			int colorIndex = workBook.addPicture(Base64.decodeBase64(imageData),Workbook.PICTURE_TYPE_PNG);
			Drawing drawing = sheet.createDrawingPatriarch();
			drawing.createPicture(anchor, colorIndex);
		}
		workBook.setPrintArea(workBook.getSheetIndex(sheet), 0, headerCnt + 1, 0, rowNum + 1);
	}
	
	private static int getColumnNoForWidth(Sheet sheet, int headerCnt) {
		float width = 0;
		for(int loopCnt =0 ; loopCnt<headerCnt; loopCnt++){
			width += sheet.getColumnWidth(loopCnt);
			if(width >=32000){
				return loopCnt;
			}
		}
		return headerCnt;
	}
	
	public static int writeListData(Sheet sheet, List<String> colTyps, Map<Integer, XSSFCellStyle> styls, String xmlData, 
			int rowNum, Map<Integer,Integer> columnWidths){
		Row row = null;
		Cell cell = null;
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Using factory get an instance of document builder
			DocumentBuilder db = dbf.newDocumentBuilder();
			InputStream is = new ByteArrayInputStream(xmlData.getBytes(Charset.forName("UTF-8")));
			//parse using builder to get DOM representation of the XML file
			org.w3c.dom.Document dom = db.parse(is);
			org.w3c.dom.Element docEle = dom.getDocumentElement();
			NodeList nl = docEle.getElementsByTagName("tableRow");
			if(nl != null && nl.getLength() > 0) {
				for(int loopCnt = 0 ; loopCnt < nl.getLength();loopCnt++) {
					row = sheet.createRow(rowNum);
					//get the employee element
					Element el = (Element)nl.item(loopCnt);
					NodeList ncl  = el.getChildNodes();
					NodeList formatTypeNodes = el.getElementsByTagName("formatType");
					NodeList headerTextNodes = el.getElementsByTagName("headerText"); 

					String formatType = "";
					String headerText = "";
				
					 if(headerTextNodes != null && headerTextNodes.item(0) != null)
						 headerText = headerTextNodes.item(0) == null || headerTextNodes.item(0).getFirstChild() == null? "":headerTextNodes.item(0).getFirstChild().getNodeValue();
					 if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
						 formatType = formatTypeNodes.item(0) == null || formatTypeNodes.item(0).getFirstChild() == null? "":formatTypeNodes.item(0).getFirstChild().getNodeValue();
				
					for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
						cell = row.createCell(loopCount);
						Font font = null;
						Element el1= (Element)ncl.item(loopCount);
						if(el1 != null && "formatType".equalsIgnoreCase(el1.getNodeName())){
							continue; 
						}
						if(el1 != null && "headerText".equalsIgnoreCase(el1.getNodeName())){
							continue; 
						}
						
						if("N".equalsIgnoreCase(colTyps.get(loopCount))){
							String cellValue = el1 != null && el1.getFirstChild() != null? ValidationUtil.replaceComma(el1.getFirstChild().getNodeValue().trim()):"";
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT).getFont();
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL).getFont();
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL).getFont();
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT).getFont();
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
							}
							if(ValidationUtil.isNumericDecimal(cellValue)){
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell.setCellValue(Double.valueOf(cellValue));
							}else{
								cell.setCellValue(cellValue);
							}
						}else if("C".equalsIgnoreCase(colTyps.get(loopCount))){
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT).getFont();
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT).getFont();
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL).getFont();
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT).getFont();
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT).getFont();
							}
							String cellValue = el1 != null && el1.getFirstChild() != null? ValidationUtil.replaceComma(el1.getFirstChild().getNodeValue()):"";
							if(ValidationUtil.isValidId(cellValue)){
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell.setCellValue(Double.valueOf(cellValue));
							}else{
								cell.setCellValue(cellValue);
							}
						}else{
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT).getFont();
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));
								font = styls.get(CELL_STYLE_SUMMERY_CAP_COL).getFont();
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL).getFont();
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT).getFont();
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL).getFont();
							}
							
							String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
							cell.setCellValue(cellValue);
						}
						columnWidths.put(loopCount,(int)getColumnWidth(cell, font, true, columnWidths.get(loopCount)));
					}
					rowNum++;
				}
			}
		} catch (TransformerFactoryConfigurationError e) {
			e.printStackTrace();
		}catch(ParserConfigurationException pce) {
			pce.printStackTrace();
		}catch(SAXException se) {
			se.printStackTrace();
		}catch(IOException ioe) {
			ioe.printStackTrace();
		}
		return rowNum;
	}
	public static int writeListDataModify(ReportsWriterVb reportsWriterVb, Sheet sheet, List<String> colTyps, Map<Integer, XSSFCellStyle> styls, String xmlData, 
			int rowNum, Map<Integer,Integer> columnWidths, List<ColumnHeadersVb> columnHeaders,XSSFWorkbook workBooktemp2 ){
		Row row = null;
		Cell cell = null;
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Using factory get an instance of document builder
			DocumentBuilder db = dbf.newDocumentBuilder();
			InputStream is = new ByteArrayInputStream(xmlData.getBytes(Charset.forName("UTF-8")));
			//parse using builder to get DOM representation of the XML file
			Document dom = db.parse(is);
			Element docEle = dom.getDocumentElement();
			NodeList nl = docEle.getElementsByTagName("tableRow");
			if(nl != null && nl.getLength() > 0) {
				for(int loopCnt = 0 ; loopCnt < nl.getLength();loopCnt++) {
					row = sheet.createRow(rowNum);
					//get the employee element
					Element el = (Element)nl.item(loopCnt);
					int internalStatus = 0;
					try{
						NodeList internalStatusNode = el.getElementsByTagName("INTERNAL_STATUS");
						internalStatus = Integer.parseInt(internalStatusNode.item(0).getFirstChild().getTextContent());
					}catch(NullPointerException npe){
						internalStatus = 0;
					}catch(Exception e){
						internalStatus = 0;
					}
					NodeList ncl  = el.getChildNodes();
					NodeList formatTypeNodes = el.getElementsByTagName("formatType");
					NodeList headerTextNodes = el.getElementsByTagName("headerText"); 

					String formatType = "";
					String headerText = "";
					if(headerTextNodes != null && headerTextNodes.item(0) != null)
						headerText = headerTextNodes.item(0) == null || headerTextNodes.item(0).getFirstChild() == null? "":headerTextNodes.item(0).getFirstChild().getNodeValue();
					if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
						formatType = formatTypeNodes.item(0) == null || formatTypeNodes.item(0).getFirstChild() == null? "":formatTypeNodes.item(0).getFirstChild().getNodeValue();
				
					if("HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){
						int colNum =0;
						//Plain Data to be displayed.
						for(ColumnHeadersVb columnHeadersVb:columnHeaders){
							if(columnHeadersVb.getColSpanNum()==0){
								cell = row.createCell(colNum);
								String caption = ""; 
								if(colNum == 0){
									caption = headerText == null ? " ": headerText;	
								}
								cell.setCellValue(caption.replaceAll("_", " "));
								cell.setCellStyle(styls.get(CELL_STYLE_MID_HEADER_CAP_COL));
								columnWidths.put(colNum,(int)getColumnWidth(cell, (styls.get(CELL_STYLE_MID_HEADER_CAP_COL)).getFont(), true, columnWidths.get(colNum)));
								++colNum;
							}
						}
						rowNum = rowNum + 1;
						row = sheet.createRow(rowNum);
					}
					if("H".equalsIgnoreCase(formatType) || "HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){
						rowNum =writeHeadersForListData(workBooktemp2,"", reportsWriterVb, sheet, columnHeaders, styls, rowNum, columnWidths);
					}
					
					for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
						cell = row.createCell(loopCount);
						Font font = null;
						Element el1= (Element)ncl.item(loopCount);
						if(!"INTERNAL_STATUS".equalsIgnoreCase(el1.getTagName())
								&& !("EFFECTIVE_DATE".equalsIgnoreCase(el1.getTagName()) && internalStatus==0)){
							if(el1 != null && "formatType".equalsIgnoreCase(el1.getNodeName())){
								continue; 
							}
							if(el1 != null && "headerText".equalsIgnoreCase(el1.getNodeName())){
								continue; 
							}
							if("N".equalsIgnoreCase(colTyps.get(loopCount))){
								String cellValue = el1 != null && el1.getFirstChild() != null? ValidationUtil.replaceComma(el1.getFirstChild().getNodeValue().trim()):"";
								if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
									cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));
									font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT).getFont();
								}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
									cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));
									font = styls.get(CELL_STYLE_SUMMERY_DATA_COL).getFont();
								}else if("B".equalsIgnoreCase(formatType)){
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
									font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
								}else if(loopCnt == 0 || loopCnt%2==0){
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));
									font = styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT).getFont();
								}else{
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
									font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
								}
								if(ValidationUtil.isNumericDecimal(cellValue)){
									cell.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell.setCellValue(Double.valueOf(cellValue));
								}else{
									cell.setCellValue(cellValue);
								}
							}else if("C".equalsIgnoreCase(colTyps.get(loopCount))){
								if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
									cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));
									font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT).getFont();
								}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
									cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));
									font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT).getFont();
								}else if("B".equalsIgnoreCase(formatType)){
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
									font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
								}else if(loopCnt == 0 || loopCnt%2==0){
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));
									font = styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT).getFont();
								}else{
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));
									font = styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT).getFont();
								}
								String cellValue = el1 != null && el1.getFirstChild() != null? ValidationUtil.replaceComma(el1.getFirstChild().getNodeValue()):"";
								if(ValidationUtil.isValidId(cellValue)){
									cell.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell.setCellValue(Double.valueOf(cellValue));
								}else{
									cell.setCellValue(cellValue);
								}
							}else{
								if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
									cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));
									font = styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT).getFont();
								}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
									cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));
									font = styls.get(CELL_STYLE_SUMMERY_CAP_COL).getFont();
								}else if("B".equalsIgnoreCase(formatType)){
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
									font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
								}else if(loopCnt == 0 || loopCnt%2==0){
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));
									font = styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT).getFont();
								}else{
									cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
									font = styls.get(CELL_STYLE_DETAILS_CAP_COL).getFont();
								}
								String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
								cell.setCellValue(cellValue);
							}
							columnWidths.put(loopCount,(int)getColumnWidth(cell, font, true, columnWidths.get(loopCount)));
						}
					}
					rowNum++;
				}
			}
		}catch (TransformerFactoryConfigurationError e) {
			e.printStackTrace();
		}catch(ParserConfigurationException pce) {
			pce.printStackTrace();
		}catch(SAXException se) {
			se.printStackTrace();
		}catch(IOException ioe) {
			ioe.printStackTrace();
		}
		return rowNum;
	}
	
	private static void createStylesForPrompts(Workbook workBook,  Map<Integer, XSSFCellStyle> styles){
		XSSFCellStyle csTitleCaption = (XSSFCellStyle)  workBook.createCellStyle();
		XSSFCellStyle csPrompt = (XSSFCellStyle)  workBook.createCellStyle();
		
		Font fontHeader1 = workBook.createFont();
		fontHeader1.setColor(IndexedColors.BLACK.index);
		fontHeader1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fontHeader1.setFontName("Verdana");
		fontHeader1.setFontHeightInPoints((short)10);
		
		Font fontHeader = workBook.createFont();
		fontHeader.setColor(IndexedColors.BLACK.index);
		fontHeader.setFontName("Verdana");
		fontHeader.setFontHeightInPoints((short)8);
		
		byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};	
		XSSFColor creemXClor = new XSSFColor(creemClr);		
	    csTitleCaption.setFillForegroundColor(creemXClor);
	    csTitleCaption.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    csTitleCaption.setAlignment(CellStyle.ALIGN_CENTER);
	    csTitleCaption.setFont(fontHeader1);
	    
	    csPrompt.setFillForegroundColor(creemXClor);
	    csPrompt.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    csPrompt.setAlignment(CellStyle.ALIGN_CENTER);
	    csPrompt.setFont(fontHeader);
	    
	    styles.put(CELL_STYLE_TITLE_CAP, csTitleCaption);
	    styles.put(CELL_STYLE_PROMPTS, csPrompt);
	}
	
	public static int createPrompts(ReportsWriterVb reportWriterVb, List<PromptIdsVb>prompts, Sheet sheet,
			 Workbook workBook, String assetFolderUrl, Map<Integer, XSSFCellStyle> styles, int headerCnt){
		int intRow = 1;
		Row row = null;
		Cell cell = null;
		createStylesForPrompts(workBook, styles);
	    try{
				int intCol = 0;
				row = sheet.createRow(intRow);
				intRow++;
				intCol++;
				int loopCount = 5;//getColumnWidth(sheet, headerCnt);
				sheet.setColumnWidth(0, 6000);
				FileInputStream is = new FileInputStream(assetFolderUrl+"/Vision_Excel.PNG");
				byte[] bytes = IOUtils.toByteArray(is);
				int pictureIdx = workBook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
				is.close();
				Drawing drawing = sheet.createDrawingPatriarch();
				XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,1), (short)4);
				anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor.setCol1(0);
				anchor.setRow1(2);
		
				Picture pict = drawing.createPicture(anchor, pictureIdx);
				pict.resize(1);
				
				cell = row.createCell(intCol);
				cell.setCellValue(reportWriterVb.getReportTitle());
				cell.setCellStyle(styles.get(CELL_STYLE_TITLE_CAP));
				intCol++;
				sheet.setColumnWidth(loopCount+1, 6000);
				FileInputStream is1 = new FileInputStream(assetFolderUrl+"/Sunoida_Excel.PNG");
				byte[] bytes1 = IOUtils.toByteArray(is1);
				int pictureIdx1 = workBook.addPicture(bytes1, Workbook.PICTURE_TYPE_PNG);
				is1.close();
				Drawing drawing1 = sheet.createDrawingPatriarch();
				XSSFClientAnchor anchor1 = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,loopCount+2), (short)4);
				anchor1.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor1.setCol1(loopCount+1);
				anchor1.setRow1(2);
				Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
				pict1.resize(1);
				int cnt = 1;
				String prvCtrl = "";
				String lbl = "";
				if(prompts != null && prompts.size()>0){
					for (PromptIdsVb promptIdsVbTemp12:prompts){
						row = sheet.createRow(intRow);
						intCol = 1;
						if(cnt==3){
							cnt = 1;
							intCol = 1;
							lbl = StringUtils.trimTrailingWhitespace(lbl);
							cell =row.createCell(intCol);
							cell.setCellValue(lbl);
							cell.setCellStyle(styles.get(CELL_STYLE_PROMPTS));
							intRow++;
							lbl = "";
							row = sheet.createRow(intRow);
						}
						if("COMBO".equalsIgnoreCase(promptIdsVbTemp12.getPromptType()) || 
							"TREE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType()) ||
							promptIdsVbTemp12.getPromptType().contains("TEXT")){
							if((lbl +  promptIdsVbTemp12.getPromptString() + " : " +promptIdsVbTemp12.getSelectedValue1().getField2()).length() < 50)
								lbl = lbl +"                ";
							if((lbl +  promptIdsVbTemp12.getPromptString() + " : " +promptIdsVbTemp12.getSelectedValue1().getField2()).length() < 100)
								lbl = lbl +"        ";
							String promptStrData = "";
							if(promptIdsVbTemp12.getPromptType().contains("TEXT")){
								promptStrData = promptIdsVbTemp12.getSelectedValue1().getField1();
							}else{
								promptStrData = promptIdsVbTemp12.getSelectedValue1().getField2();
							}
							lbl = StringUtils.trimLeadingWhitespace(lbl) +  promptIdsVbTemp12.getPromptString() + " : " +promptStrData +"	";
							prvCtrl = promptIdsVbTemp12.getPromptType();
						}else if("RANGE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())){
							if(ValidationUtil.isValid(prvCtrl)){
								lbl = StringUtils.trimWhitespace(lbl);
								cell = row.createCell(intCol);
								cell.setCellValue(lbl);
								cell.setCellStyle(styles.get(CELL_STYLE_PROMPTS));
								intRow++;
								lbl = "";
								row = sheet.createRow(intRow);								
							}
							String tabs = "                ";
							if((promptIdsVbTemp12.getPromptString() + "     From : " +promptIdsVbTemp12.getSelectedValue1().getField1() 
									+","+" To : "+ promptIdsVbTemp12.getSelectedValue2().getField1()).length() <100){
								tabs = "                ";
							}
							lbl = promptIdsVbTemp12.getPromptString() + "     From : " +promptIdsVbTemp12.getSelectedValue1().getField1() +","+tabs+" To : "
								+ promptIdsVbTemp12.getSelectedValue2().getField1();
							lbl = StringUtils.trimTrailingWhitespace(lbl);
							cell = row.createCell(intCol);
						}else{
							if(promptIdsVbTemp12.getSelectedValue1()!=null){
								if((lbl +  promptIdsVbTemp12.getPromptString() + " : " +promptIdsVbTemp12.getSelectedValue1().getField2()).length() < 50)
									lbl = lbl +"                ";
								if((lbl +  promptIdsVbTemp12.getPromptString() + " : " +promptIdsVbTemp12.getSelectedValue1().getField2()).length() < 100)
									lbl = lbl +"        ";
								String promptStrData = "";
								promptStrData = promptIdsVbTemp12.getSelectedValue1().getField1();
								if("MULTIVALUES".equalsIgnoreCase(promptIdsVbTemp12.getPromptType()) && !ValidationUtil.isValid(promptStrData)){
									promptStrData = promptIdsVbTemp12.getSelectedValue1().getField2();	
								}
								lbl = StringUtils.trimLeadingWhitespace(lbl) +  promptIdsVbTemp12.getPromptString() + " : " +promptStrData +"    ";
								prvCtrl = promptIdsVbTemp12.getPromptType();
							}
						}
						cnt++;
					}
				}
				lbl = StringUtils.trimTrailingWhitespace(lbl);
				cell = row.createCell(intCol);
				intCol++;
				cell.setCellValue(lbl);
				cell.setCellStyle(styles.get(CELL_STYLE_PROMPTS));

				intRow = intRow + 2;
				row = sheet.createRow(intRow);
				cell = row.createCell(1);
		    	SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy - hh:mm:ss a");
		    	String text = reportWriterVb.getMakerName()+"                "+dateFormat.format(new Date());				
				cell.setCellValue(text);
				cell.setCellStyle(styles.get(CELL_STYLE_PROMPTS));
				
				if("R".equalsIgnoreCase(reportWriterVb.getReportType())){
					intRow++;
					row = sheet.createRow(intRow);
					cell = row.createCell(1);
					cell.setCellValue("Scaling Factor :"+reportWriterVb.getScalingFactor());
					cell.setCellStyle(styles.get(CELL_STYLE_PROMPTS));
				}
				for(int i = 1; i<=intRow; i++){
					sheet.addMergedRegion(new CellRangeAddress(i,i,1,loopCount));
				}				
	    }catch (FileNotFoundException e) {
	    	e.printStackTrace();
		}
	    catch (IOException e) {
			e.printStackTrace();
	    }
	    return intRow;
	}
	public static void addImagesToExcel(Sheet sheet, Workbook workBook, String assetFolderUrl){
	    try{
				int loopCount = 5;//getColumnWidth(sheet, headerCnt);
				sheet.setColumnWidth(0, 6000);
				FileInputStream is = new FileInputStream(assetFolderUrl+"/Vision_Excel.PNG");
				byte[] bytes = IOUtils.toByteArray(is);
				int pictureIdx = workBook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
				is.close();
				Drawing drawing = sheet.createDrawingPatriarch();
				XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,1), (short)4);
				anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor.setCol1(0);
				anchor.setRow1(2);
				Picture pict = drawing.createPicture(anchor, pictureIdx);
				pict.resize(1);
				
				sheet.setColumnWidth(loopCount+1, 6000);
				FileInputStream is1 = new FileInputStream(assetFolderUrl+"/Sunoida_Excel.PNG");
				byte[] bytes1 = IOUtils.toByteArray(is1);
				int pictureIdx1 = workBook.addPicture(bytes1, Workbook.PICTURE_TYPE_PNG);
				is1.close();
				Drawing drawing1 = sheet.createDrawingPatriarch();
				XSSFClientAnchor anchor1 = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,loopCount+2), (short)4);
				anchor1.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor1.setCol1(loopCount+1);
				anchor1.setRow1(2);
				Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
				pict1.resize(1);
	    }catch (FileNotFoundException e) {
	    	e.printStackTrace();
		}
	    catch (IOException e) {
			e.printStackTrace();
	    }
	}	
	public static int writeHeaders(ReportsWriterVb reportWriterVb, List<ColumnHeadersVb> columnHeaders,
			int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, List<String> colTypes, Map<Integer,Integer> columnWidths){
		Row row = null;
		Row row1 = null;
		Row row2 = null;
		Row row3 = null;
		Row row4 = null;
		Row row5 = null;
		Row row6 = null;
		Row row7 = null;
		Cell cell = null;
		int firstHeaderRowno = rowNum;
		for(int rowIndex = 1; rowIndex <= reportWriterVb.getLabelRowCount(); rowIndex++){
			if(rowIndex == 1){
				row1 = sheet.createRow(rowNum);
			}else if(rowIndex == 2){
				row2 = sheet.createRow(rowNum);
			}else if(rowIndex == 3){
				row3 = sheet.createRow(rowNum);
			}else if(rowIndex == 4){
				row4 = sheet.createRow(rowNum);
			}else if(rowIndex == 5){
				row5 = sheet.createRow(rowNum);
			}else if(rowIndex == 6){
				row6 = sheet.createRow(rowNum);
			}else if(rowIndex == 7){
				row7 = sheet.createRow(rowNum);
			}			
			for(int colIndex = 0; colIndex<reportWriterVb.getLabelColCount(); colIndex++){
				if(rowIndex == 1){
					cell = row1.createCell(colIndex);
				}else if(rowIndex == 2){
					cell = row2.createCell(colIndex);
				}else if(rowIndex == 3){
					cell = row3.createCell(colIndex);
				}else if(rowIndex == 4){
					cell = row4.createCell(colIndex);
				}else if(rowIndex == 5){
					cell = row5.createCell(colIndex);
				}else if(rowIndex == 6){
					cell = row6.createCell(colIndex);
				}else if(rowIndex == 7){
					cell = row7.createCell(colIndex);
				}
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
			}
			rowNum++;
		}
		for(ColumnHeadersVb columnHeadersVb:columnHeaders){
			int rowStart = firstHeaderRowno+columnHeadersVb.getLabelRowNum()-1;
			int rowEnd = rowStart+(columnHeadersVb.getRowspan() != 0 ?columnHeadersVb.getRowspan()-1:0);
			int columnStart = columnHeadersVb.getLabelColNum()-1;
			
			int columnEnd = (columnHeadersVb.getColspan() != 0 ?columnHeadersVb.getColspan()-1:0);
			if(columnHeadersVb.getLabelRowNum() == 1){
				row = row1;
			}else if(columnHeadersVb.getLabelRowNum() == 2){
				row = row2;
			}else if(columnHeadersVb.getLabelRowNum() == 3){
				row = row3;
			}else if(columnHeadersVb.getLabelRowNum() == 4){
				row = row4;
			}else if(columnHeadersVb.getLabelRowNum() == 5){
				row = row5;
			}else if(columnHeadersVb.getLabelRowNum() == 6){
				row = row6;
			}else if(columnHeadersVb.getLabelRowNum() == 7){
				row = row7;
			}			
			cell = row.getCell(columnStart);
			if(columnHeadersVb.getColspan() != 0 || columnHeadersVb.getRowspan() != 0){
				int end = columnStart+columnEnd;
				sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, columnStart, end));
			}
			cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
			cell.setCellValue(columnHeadersVb.getCaption());
			if(columnHeadersVb.getCaption().contains("<br/>")){
				columnHeadersVb.setCaption(columnHeadersVb.getCaption().replaceAll("<br/>","\n"));
				cell.setCellValue(columnHeadersVb.getCaption().replaceAll("_", " "));
		        cell.getCellStyle().setWrapText(true);
			}
		}
		return rowNum;
	}
	public static int writeReportData(List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, SXSSFSheet sheet,
			int rowNum, int headerCnt, Map<Integer, XSSFCellStyle>  styls, List<String> columnTypes, Map<Integer,Integer> columnWidths){
		Row row = null;
		Cell cell = null;
		for(ReportStgVb reportStgVb:reportsStgs){
			row = sheet.createRow(rowNum);
			for(int loopCount =0; loopCount < reportWriterVb.getLabelColCount(); loopCount++){
				cell = row.createCell(loopCount);
				int index = 0;
				String colType= columnTypes.size() > loopCount && columnTypes.get(loopCount) != null ? columnTypes.get(loopCount) : "T";
				String type = "";
				if(loopCount <reportWriterVb.getCaptionLabelColCount())
					type = CAP_COL;
				else
					type = DATA_COL;
				
				if(CAP_COL.equalsIgnoreCase(type)){
					index = (loopCount+1);
					switch(getStyle(reportStgVb,rowNum, "T")){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
					}
					XSSFRichTextString string = new XSSFRichTextString(findValue(reportStgVb, type, index));
					cell.setCellValue(string);
					columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
				}else{
					index = ((loopCount+1) - reportWriterVb.getCaptionLabelColCount());
					switch(getStyle(reportStgVb,rowNum, colType)){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));break;

						case 5:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));break;
						case 6:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));break;
						case 7:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));break;
						case 8:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));break;

						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
					}
					String cellValue = ValidationUtil.replaceComma(findValue(reportStgVb, type, index));
					if("C".equalsIgnoreCase(colType) && ValidationUtil.isValidId(cellValue)){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Long.parseLong(cellValue));
					}else if(ValidationUtil.isNumericDecimal(cellValue)){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.valueOf(cellValue));
					}else {
						cell.setCellValue(cellValue);
					}
				}
			}
			rowNum++;
		}
		return rowNum;
	}
	
	public static String findValue(ReportStgVb reportsStgs, String type, int index){
		if(CAP_COL.equalsIgnoreCase(type)){
			switch(index){
				case 1: return reportsStgs.getCaptionColumn1() == null ? "" : reportsStgs.getCaptionColumn1();
				case 2: return reportsStgs.getCaptionColumn2() == null ? "" : reportsStgs.getCaptionColumn2();
				case 3: return reportsStgs.getCaptionColumn3() == null ? "" : reportsStgs.getCaptionColumn3();
				case 4: return reportsStgs.getCaptionColumn4() == null ? "" : reportsStgs.getCaptionColumn4();
				case 5: return reportsStgs.getCaptionColumn5() == null ? "" : reportsStgs.getCaptionColumn5();
			}
		}else if (DATA_COL.equalsIgnoreCase(type)){
			switch(index){
				case 1 : return reportsStgs.getDataColumn1()  == null? "": reportsStgs.getDataColumn1() ;
				case 2 : return reportsStgs.getDataColumn2()  == null? "": reportsStgs.getDataColumn2() ;
				case 3 : return reportsStgs.getDataColumn3()  == null? "": reportsStgs.getDataColumn3() ;
				case 4 : return reportsStgs.getDataColumn4()  == null? "": reportsStgs.getDataColumn4() ;
				case 5 : return reportsStgs.getDataColumn5()  == null? "": reportsStgs.getDataColumn5() ;
				case 6 : return reportsStgs.getDataColumn6()  == null? "": reportsStgs.getDataColumn6() ;
				case 7 : return reportsStgs.getDataColumn7()  == null? "": reportsStgs.getDataColumn7() ;
				case 8 : return reportsStgs.getDataColumn8()  == null? "": reportsStgs.getDataColumn8() ;
				case 9 : return reportsStgs.getDataColumn9()  == null? "": reportsStgs.getDataColumn9() ;
				case 10: return reportsStgs.getDataColumn10() == null? "": reportsStgs.getDataColumn10(); 
				case 11: return reportsStgs.getDataColumn11() == null? "": reportsStgs.getDataColumn11(); 
				case 12: return reportsStgs.getDataColumn12() == null? "": reportsStgs.getDataColumn12(); 
				case 13: return reportsStgs.getDataColumn13() == null? "": reportsStgs.getDataColumn13(); 
				case 14: return reportsStgs.getDataColumn14() == null? "": reportsStgs.getDataColumn14(); 
				case 15: return reportsStgs.getDataColumn15() == null? "": reportsStgs.getDataColumn15(); 
				case 16: return reportsStgs.getDataColumn16() == null? "": reportsStgs.getDataColumn16(); 
				case 17: return reportsStgs.getDataColumn17() == null? "": reportsStgs.getDataColumn17(); 
				case 18: return reportsStgs.getDataColumn18() == null? "": reportsStgs.getDataColumn18(); 
				case 19: return reportsStgs.getDataColumn19() == null? "": reportsStgs.getDataColumn19(); 
				case 20: return reportsStgs.getDataColumn20() == null? "": reportsStgs.getDataColumn20(); 
				case 21: return reportsStgs.getDataColumn21() == null? "": reportsStgs.getDataColumn21(); 
				case 22: return reportsStgs.getDataColumn22() == null? "": reportsStgs.getDataColumn22(); 
				case 23: return reportsStgs.getDataColumn23() == null? "": reportsStgs.getDataColumn23(); 
				case 24: return reportsStgs.getDataColumn24() == null? "": reportsStgs.getDataColumn24(); 
				case 25: return reportsStgs.getDataColumn25() == null? "": reportsStgs.getDataColumn25(); 
				case 26: return reportsStgs.getDataColumn26() == null? "": reportsStgs.getDataColumn26(); 
				case 27: return reportsStgs.getDataColumn27() == null? "": reportsStgs.getDataColumn27(); 
				case 28: return reportsStgs.getDataColumn28() == null? "": reportsStgs.getDataColumn28(); 
				case 29: return reportsStgs.getDataColumn29() == null? "": reportsStgs.getDataColumn29(); 
				case 30: return reportsStgs.getDataColumn30() == null? "": reportsStgs.getDataColumn30(); 
				case 31: return reportsStgs.getDataColumn31() == null? "": reportsStgs.getDataColumn31(); 
				case 32: return reportsStgs.getDataColumn32() == null? "": reportsStgs.getDataColumn32(); 
				case 33: return reportsStgs.getDataColumn33() == null? "": reportsStgs.getDataColumn33(); 
				case 34: return reportsStgs.getDataColumn34() == null? "": reportsStgs.getDataColumn34(); 
				case 35: return reportsStgs.getDataColumn35() == null? "": reportsStgs.getDataColumn35(); 
				case 36: return reportsStgs.getDataColumn36() == null? "": reportsStgs.getDataColumn36(); 
				case 37: return reportsStgs.getDataColumn37() == null? "": reportsStgs.getDataColumn37(); 
				case 38: return reportsStgs.getDataColumn38() == null? "": reportsStgs.getDataColumn38(); 
				case 39: return reportsStgs.getDataColumn39() == null? "": reportsStgs.getDataColumn39(); 
				case 40: return reportsStgs.getDataColumn40() == null? "": reportsStgs.getDataColumn40();
			}
		}
		return "";
	}
	protected static int getStyle(ReportStgVb reportStgVb, int rowNum, String colType){
		if((rowNum %2) == 0 && ("S".equalsIgnoreCase(reportStgVb.getFormatType()) || "G".equalsIgnoreCase(reportStgVb.getFormatType()))){
			if("C".equalsIgnoreCase(colType))return 5;
			return 1; //Summary with Background 
		}else if((rowNum %2) == 0){
			if("C".equalsIgnoreCase(colType))return 6;
			return 2; //Non Summary with background.
		}else if("S".equalsIgnoreCase(reportStgVb.getFormatType()) || "G".equalsIgnoreCase(reportStgVb.getFormatType())){
			if("C".equalsIgnoreCase(colType))return 7;
			return 3;//Summary with out Background
		}else{
			if("C".equalsIgnoreCase(colType))return 8;
			return 4;//Non Summary With out background
		}
	}
	
	public static int createPromptsWidget(WidgetVb widgetVb, Sheet sheet,
			 Workbook workBook, String assetFolderUrl, Map<Integer, XSSFCellStyle> styles, int headerCnt){
		int intRow = 1;
		Row row = null;
		Cell cell = null;
		createStylesForPrompts(workBook, styles);
	    try{
				int intCol = 0;
				row = sheet.createRow(intRow);
				intRow++;
				intCol++;
				int loopCount = 5;//getColumnWidth(sheet, headerCnt);
				sheet.setColumnWidth(0, 6000);
				FileInputStream is = new FileInputStream(assetFolderUrl+"/Vision_Excel.PNG");
				byte[] bytes = IOUtils.toByteArray(is);
				int pictureIdx = workBook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
				is.close();
				Drawing drawing = sheet.createDrawingPatriarch();
				XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,1), (short)4);
				anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor.setCol1(0);
				anchor.setRow1(2);
				
				Picture pict = drawing.createPicture(anchor, pictureIdx);
				pict.resize(1);
				
				cell = row.createCell(intCol);
				cell.setCellValue(widgetVb.getReportTitle());
				cell.setCellStyle(styles.get(CELL_STYLE_TITLE_CAP));
				intCol++;
				sheet.setColumnWidth(loopCount+1, 6000);
				FileInputStream is1 = new FileInputStream(assetFolderUrl+"/Sunoida_Excel.PNG");
				byte[] bytes1 = IOUtils.toByteArray(is1);
				int pictureIdx1 = workBook.addPicture(bytes1, Workbook.PICTURE_TYPE_PNG);
				is1.close();
				Drawing drawing1 = sheet.createDrawingPatriarch();
				XSSFClientAnchor anchor1 = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,loopCount+2), (short)4);
				anchor1.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor1.setCol1(loopCount+1);
				anchor1.setRow1(2);
				Picture pict1 = drawing1.createPicture(anchor1, pictureIdx1);
				pict1.resize(1);
				String lbl = "";
				lbl = StringUtils.trimTrailingWhitespace(lbl);
				cell = row.createCell(intCol);
				intCol++;
				cell.setCellValue(lbl);
				cell.setCellStyle(styles.get(CELL_STYLE_PROMPTS));

				intRow = intRow + 2;
				row = sheet.createRow(intRow);
				cell = row.createCell(1);
		    	SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy - hh:mm:ss a");
		    	String text = widgetVb.getMakerName()+"                "+dateFormat.format(new Date());				
				cell.setCellValue(text);
				cell.setCellStyle(styles.get(CELL_STYLE_PROMPTS));
				
				for(int i = 1; i<=intRow; i++){
					sheet.addMergedRegion(new CellRangeAddress(i,i,1,loopCount));
				}				
	    }catch (FileNotFoundException e) {
	    	e.printStackTrace();
		}
	    catch (IOException e) {
			e.printStackTrace();
	    }
	    return intRow;
	}
	
	public static int writeHeadersOld(ReportsWriterVb reportWriterVb, List<ColumnHeadersVb> columnHeaders,
			int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, List<String> colTypes, Map<Integer,Integer> columnWidths){
		int colNum = 0; 
		Row row = null;
		Cell cell = null;
		if(reportWriterVb.getLabelRowCount() >= 2){
			//Where Grouped Columns to be displayed.
			Map<String, List<String>> groupCols = new LinkedHashMap<String, List<String>>();
			Map<String, List<String>> groupColTypes = new LinkedHashMap<String, List<String>>();
			row = sheet.createRow(rowNum);
			rowNum++;
			Row row1 = sheet.createRow(rowNum);
			for(ColumnHeadersVb columnHeadersVb1:columnHeaders){
				if((columnHeadersVb1.getLabelColNum() - reportWriterVb.getLabelColCount()) >0 &&  columnHeadersVb1.getLabelRowNum() <=1){
					//These are dataColumns which needs to be grouped.
					groupCols.put(columnHeadersVb1.getCaption(),new ArrayList<String>(5));
					groupColTypes.put(columnHeadersVb1.getCaption(),new ArrayList<String>(5));
				}else if(columnHeadersVb1.getLabelRowNum() <=1){
					//These are captionColumns
					cell = row.createCell(colNum);
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
					cell = row1.createCell(colNum);
					cell.setCellValue(columnHeadersVb1.getCaption());
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL));
					colTypes.add(columnHeadersVb1.getColType());
					++colNum;
				}else{
					//Need to add these columns to the groups added above.
					for(String colGrp11: groupCols.keySet()){
						groupCols.get(colGrp11).add(columnHeadersVb1.getCaption());
						groupColTypes.get(colGrp11).add(columnHeadersVb1.getColType());
					}
				}
			}
			for(String colGrp11: groupCols.keySet()){
				cell = row.createCell(colNum);
				cell.setCellValue(colGrp11);
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				CellRangeAddress cellrange = new CellRangeAddress(rowNum-1,rowNum-1,colNum, colNum+groupCols.get(colGrp11).size()-1); 
				sheet.addMergedRegion(cellrange);
				for(String colCap:groupCols.get(colGrp11)){
					cell = row1.createCell(colNum);
					cell.setCellValue(colCap);
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_DATA_COL));
					++colNum;
				}
				for(String colType:groupColTypes.get(colGrp11)){
					colTypes.add(colType);
				}
			}
		}else{
			//Plain Data to be displayed.
			row = sheet.createRow(rowNum);
			//Add headers
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
				cell = row.createCell(colNum);
				cell.setCellValue(columnHeadersVb.getCaption());
				String type = (reportWriterVb.getLabelColCount() - (colNum+1)) >= 0 ? CAP_COL : DATA_COL;
				if(CAP_COL.equalsIgnoreCase(type)){
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL));
				}else{
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_DATA_COL));
				}
				columnWidths.put(colNum,(int)getColumnWidth(cell, true, columnWidths.get(colNum)));
				colTypes.add(columnHeadersVb.getColType());
				++colNum;
			}
		}
		return colNum;
	}
	public static int writeReportDataOld(List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, SXSSFSheet sheet,
			int rowNum, int headerCnt, Map<Integer, XSSFCellStyle>  styls, List<String> columnTypes, Map<Integer,Integer> columnWidths){
		Row row = null;
		Cell cell = null;
		for(ReportStgVb reportStgVb:reportsStgs){
			row = sheet.createRow(rowNum);
			for(int loopCount =0; loopCount < headerCnt; loopCount++){
				cell = row.createCell(loopCount);
				int index = 0;
				String type = (reportWriterVb.getLabelColCount() - (loopCount+1)) >= 0 ? CAP_COL : DATA_COL;
				String colType= columnTypes.size() > loopCount &&
					columnTypes.get(loopCount) != null ? columnTypes.get(loopCount) : "T";
				if(CAP_COL.equalsIgnoreCase(type)){
					index = (loopCount+1);
					switch(getStyle(reportStgVb,rowNum, "T")){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
					}
					XSSFRichTextString string = new XSSFRichTextString(findValue(reportStgVb, type, index));
					cell.setCellValue(string);
					columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
				}else{
					index = ((loopCount+1) - reportWriterVb.getLabelColCount());
					switch(getStyle(reportStgVb,rowNum, colType)){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));break;

						case 5:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));break;
						case 6:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));break;
						case 7:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));break;
						case 8:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));break;

						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
					}
					String cellValue = ValidationUtil.replaceComma(findValue(reportStgVb, type, index));
					if("C".equalsIgnoreCase(colType) && ValidationUtil.isValidId(cellValue)){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Integer.parseInt(cellValue));
					}else if(ValidationUtil.isNumericDecimal(cellValue)){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.valueOf(cellValue));
					}else{
						cell.setCellValue(cellValue);
					}
					if(reportWriterVb.getLabelRowCount() < 2)
						columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));					
				}
			}
			rowNum++;
		}
		return rowNum;
	}
	public static int createTemplateDesignPrompts(TemplateNameVb templateNameVb,ReportsWriterVb reportWriterVb, List<PromptIdsVb> prompts, Sheet sheet,
			 Workbook workBook, String assetFolderUrl, Map<Integer, XSSFCellStyle> styles, int headerCnt){
		int intRow = 1;
		Row row = null;
		createStylesForPrompts(workBook, styles);
		ResourceBundle rsb=CommonUtils.getResourceManger();
		
	    CellStyle styleFillColor = workBook.createCellStyle();
	    styleFillColor.setFillForegroundColor(IndexedColors.WHITE.index);
	    styleFillColor.setFillPattern(CellStyle.SOLID_FOREGROUND);
		    
	    Font fontTemplateData1 = createFont(workBook, IndexedColors.DARK_BLUE.index, Font.BOLDWEIGHT_BOLD, "garamond", 48);
	    CellStyle style2 = workBook.createCellStyle();
	    style2.setWrapText(true); 
	    style2.setFont(fontTemplateData1);
	    style2.setAlignment(CellStyle.ALIGN_CENTER);
	     
	    try{
				int intCol = 0;
				row = sheet.createRow(intRow);
				sheet.getRow(intRow).setRowStyle(styleFillColor);
				CellRangeAddress region = CellRangeAddress.valueOf("$A$"+ (2) + ":$N$+" + (5));
				frame(region, sheet, workBook,""); 

				intRow++;
				intCol++;
				int loopCount = 5;//getColumnWidth(sheet, headerCnt);
				FileInputStream is = new FileInputStream(assetFolderUrl+"/Vision_Excel.PNG");
				is.close();
				XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,1), (short)4);
				anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor.setCol1(0);
				anchor.setRow1(2);
				anchor.setCol2(2);
				anchor.setRow2(4);
				
				FileInputStream is1 = new FileInputStream(assetFolderUrl+"/Login_28_06.PNG");
				is1.close();
				XSSFClientAnchor anchor1 = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,11), (short)4);
				anchor1.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor1.setCol1(11);
				anchor1.setRow1(2);
				anchor1.setCol2(13);
				anchor1.setRow2(4);
				
				FileInputStream is2 = new FileInputStream(assetFolderUrl+"/Vision_Excel.PNG");
				is2.close();
				XSSFClientAnchor anchor2 = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,loopCount+3), (short)4);
				anchor2.setAnchorType(ClientAnchor.MOVE_AND_RESIZE);
				anchor2.setCol1(5);
				anchor2.setRow1(10);
				anchor2.setCol2(8);
				anchor2.setRow2(14);
				
				XSSFRow row3 = (XSSFRow) sheet.createRow(15);
				sheet.getRow(15).setRowStyle(styleFillColor);
				 XSSFCell cell3 = row3.createCell((short) 0);
				cell3.setCellStyle(style2);
				sheet.addMergedRegion(new CellRangeAddress(15, 17, 0, 13));
			    cell3.setCellValue(rsb.getString("alertAdfTemplates"));
								
				FileInputStream is3 = new FileInputStream(assetFolderUrl+"/Sunoida_Excel.PNG");
				is3.close();
				XSSFClientAnchor anchor3 = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,loopCount+3), (short)4);
				anchor3.setAnchorType(ClientAnchor.MOVE_AND_RESIZE);
				anchor3.setCol1(5);
				anchor3.setRow1(21);
				anchor3.setCol2(8);
				anchor3.setRow2(31);
				intRow = 32;
				CellRangeAddress region1 = CellRangeAddress.valueOf("$F$"+ (21) + ":$H$+" + (32));
				frame(region1, sheet, workBook,"logo"); 
							
	    }catch (FileNotFoundException e) {
	    	e.printStackTrace();
		}
	    catch (IOException e) {
			e.printStackTrace();
	    }
	    return intRow;
	}
	
	private static void frame(CellRangeAddress region,Sheet sheet, Workbook wb,String type){
	    sheet.addMergedRegion(region);
    	short borderMediumDashed = CellStyle.BORDER_THICK;

	    if("logo".equalsIgnoreCase(type)){
	    	borderMediumDashed = CellStyle.BORDER_THIN;
	    }
	    if("text".equalsIgnoreCase(type)){
	    	borderMediumDashed = CellStyle.BORDER_THICK;
	   	    RegionUtil.setBorderBottom(borderMediumDashed, region, sheet, wb);
	   	    RegionUtil.setBottomBorderColor(IndexedColors.DARK_BLUE.index,region, sheet, wb);

	    }else{
	    	RegionUtil.setBorderBottom(borderMediumDashed, region, sheet, wb);
	   	    RegionUtil.setBorderTop(borderMediumDashed, region, sheet, wb);
	   	    RegionUtil.setBorderLeft(borderMediumDashed, region, sheet, wb);
	   	    RegionUtil.setBorderRight(borderMediumDashed, region, sheet, wb);
	    }
	}
	
	public static int writeBNRTemplateData(TemplateNameVb templateNameVb,ReportsWriterVb reportsWriterVb, Sheet sheet1,   Map<Integer, XSSFCellStyle> styles, 
			int rowNum, Workbook workBook){
		ResourceBundle rsb=CommonUtils.getResourceManger();
		rowNum++;
		CellRangeAddress region = CellRangeAddress.valueOf("$A$"+ (rowNum) + ":$N$+" + (rowNum));
		frame(region, sheet1, workBook,"text");
		
		XSSFColor whiteClr = new XSSFColor();
	    whiteClr.setIndexed(IndexedColors.WHITE.index);

	    CellStyle styleFillColor = workBook.createCellStyle();
	    styleFillColor.setFillForegroundColor(IndexedColors.WHITE.index);
	    styleFillColor.setFillPattern(CellStyle.SOLID_FOREGROUND); 
		
	    Font fontTemplateData = createFont(workBook, IndexedColors.BLACK.index, Font.BOLDWEIGHT_NORMAL, "garamond", 12);
        CellStyle style1 = workBook.createCellStyle();
        style1.setWrapText(true); 
        style1.setFont(fontTemplateData);
        
        Font fontTemplateData1 = createFont(workBook, IndexedColors.BLACK.index, Font.BOLDWEIGHT_BOLD, "garamond", 12);
        CellStyle style2 = workBook.createCellStyle();
        style2.setWrapText(true); 
        style2.setFont(fontTemplateData1);
        
		 XSSFRow row4 = (XSSFRow) sheet1.createRow(rowNum);
		 XSSFCell cell4 = row4.createCell((short) 0);
	     cell4.setCellStyle(style2);
	     cell4.setCellValue(rsb.getString("alertTrademarks"));
		 sheet1.getRow(rowNum).setRowStyle(styleFillColor);
		 sheet1.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 13));
		 rowNum++;
	     rowNum++;

		 XSSFRow row3 = (XSSFRow) sheet1.createRow(rowNum);
		 XSSFCell cell3 = row3.createCell((short) 0);
		 cell3.setCellStyle(style1);
	     cell3.setCellValue(rsb.getString("alertAllIdentitiesAreTheTrademarksOfTheRespectiveOwners"));
		 sheet1.getRow(rowNum).setRowStyle(styleFillColor);
		 sheet1.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 13));
		 rowNum++;
	     rowNum++;

		 XSSFRow row2 = (XSSFRow) sheet1.createRow(rowNum);
		 XSSFCell cell2 = row2.createCell((short) 0);
		 cell2.setCellStyle(style2);
         cell2.setCellValue("Â© "+rsb.getString("alertCopyrightSunoidaSolutions"));
		 sheet1.getRow(rowNum).setRowStyle(styleFillColor);
		 sheet1.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 13));
	     rowNum++;
	     rowNum++;
       
		 XSSFRow row = (XSSFRow) sheet1.createRow(rowNum);
		 XSSFCell cell = row.createCell((short) 0);
         cell.setCellStyle(style1);
	     cell.setCellValue(rsb.getString("alertCopyrightSunoidaSolutionsDesc1"));
	     int rowNumInc =rowNum+2;
		 sheet1.getRow(rowNum).setRowStyle(styleFillColor);
		 sheet1.getRow(rowNumInc).setRowStyle(styleFillColor);
		 sheet1.addMergedRegion(new CellRangeAddress(rowNum, rowNumInc, 0, 13));
		 rowNumInc++;
		 rowNumInc++;

		 XSSFRow row9 = (XSSFRow) sheet1.createRow(rowNumInc);
		 XSSFCell cell9 = row9.createCell((short) 0);
         cell9.setCellStyle(style1); 
	     int rowNumIncD =rowNumInc+1;
	     sheet1.getRow(rowNumInc).setRowStyle(styleFillColor);
		 sheet1.getRow(rowNumIncD).setRowStyle(styleFillColor);
		 sheet1.addMergedRegion(new CellRangeAddress(rowNumInc, rowNumIncD, 0, 13));
	     cell9.setCellValue(rsb.getString("alertCopyrightSunoidaSolutionsDesc2"));
	     rowNumIncD++;
	     rowNumIncD++;
		    
	    XSSFRow row5 = (XSSFRow) sheet1.createRow(rowNumIncD);
		XSSFCell cell5 = row5.createCell((short) 0);
		cell5.setCellStyle(style2);
        cell5.setCellValue(rsb.getString("alertRevisionHistory"));
        sheet1.getRow(rowNumIncD).setRowStyle(styleFillColor);
		sheet1.addMergedRegion(new CellRangeAddress(rowNumIncD, rowNumIncD, 0, 13));
		rowNumIncD++;
		rowNumIncD++;  
			
		/*Table Structure*/
		XSSFRow row6 = (XSSFRow) sheet1.createRow(49);
		row6.setHeightInPoints((2 * sheet1.getDefaultRowHeightInPoints()));

		sheet1.getRow(49).setRowStyle(styleFillColor);
		XSSFCell cell6 = row6.createCell((short) 1);
		cell6.setCellStyle(style2);
		sheet1.addMergedRegion(new CellRangeAddress(49, 49, 1, 3));
		cell6.setCellValue(rsb.getString("SlNo"));
		
		XSSFRow slNo = (XSSFRow) sheet1.createRow(50);
		sheet1.getRow(50).setRowStyle(styleFillColor);
		XSSFCell cellSlNo = slNo.createCell((short) 1);
		cellSlNo.setCellStyle(style1);
		sheet1.addMergedRegion(new CellRangeAddress(50, 50, 1, 3));
		cellSlNo.setCellValue("1");
			
		XSSFRow row7 = (XSSFRow) sheet1.getRow(49);
		sheet1.getRow(49).setRowStyle(styleFillColor);
		XSSFCell cell7 = row7.createCell((short) 4);
		cell7.setCellStyle(style2);
		sheet1.addMergedRegion(new CellRangeAddress(49, 49, 4, 6));
		cell7.setCellValue(rsb.getString("alertCreatedModifiedBy"));
		
		XSSFRow maker = (XSSFRow) sheet1.getRow(50);
		sheet1.getRow(50).setRowStyle(styleFillColor);
		XSSFCell cellMaker = maker.createCell((short) 4);
		cellMaker.setCellStyle(style1);
		sheet1.addMergedRegion(new CellRangeAddress(50, 50, 4, 6));
		cellMaker.setCellValue(templateNameVb.getMakerName());
		
		XSSFRow row8 = (XSSFRow) sheet1.getRow(49);
		sheet1.getRow(49).setRowStyle(styleFillColor);
		XSSFCell cell8 = row8.createCell((short) 7);
		cell8.setCellStyle(style2);
		sheet1.addMergedRegion(new CellRangeAddress(49, 49, 7, 9));
		cell8.setCellValue(rsb.getString("alertApprovedBy"));
		
		XSSFRow verifier = (XSSFRow) sheet1.getRow(50);
		sheet1.getRow(50).setRowStyle(styleFillColor);
		XSSFCell cellVerifier = verifier.createCell((short) 7);
		cellVerifier.setCellStyle(style1);
		sheet1.addMergedRegion(new CellRangeAddress(50, 50, 7, 9));
		cellVerifier.setCellValue(templateNameVb.getVerifierName());
		
		XSSFRow row12 = (XSSFRow) sheet1.getRow(49);
		sheet1.getRow(49).setRowStyle(styleFillColor);
		XSSFCell cell12 = row12.createCell((short) 10);
		cell12.setCellStyle(style2);
		sheet1.addMergedRegion(new CellRangeAddress(49, 49, 10, 11));
		cell12.setCellValue(rsb.getString("alertVersionNo"));
		
		XSSFRow verNo = (XSSFRow) sheet1.getRow(50);
		sheet1.getRow(50).setRowStyle(styleFillColor);
		XSSFCell cellVerNo = verNo.createCell((short) 10);
		cellVerNo.setCellStyle(style1);
		sheet1.addMergedRegion(new CellRangeAddress(50, 50, 10, 11));
		cellVerNo.setCellValue(templateNameVb.getCurrVersionNo());
		
		XSSFRow row13 = (XSSFRow) sheet1.getRow(49);
		sheet1.getRow(49).setRowStyle(styleFillColor);
		XSSFCell cell13 = row13.createCell((short) 12);
  	    cell13.setCellStyle(style2);
		sheet1.addMergedRegion(new CellRangeAddress(49, 49, 12, 13));
		cell13.setCellValue(rsb.getString("date"));
		
		XSSFRow date = (XSSFRow) sheet1.getRow(50);
		sheet1.getRow(50).setRowStyle(styleFillColor);
		XSSFCell cellDate = date.createCell((short) 12);
		cellDate.setCellStyle(style1);
		sheet1.addMergedRegion(new CellRangeAddress(50, 50, 12, 13));
		cellDate.setCellValue(templateNameVb.getDateLastModified());
		
		CellRangeAddress region1 = CellRangeAddress.valueOf("$B$"+ (50) + ":$N$+" + (51));
		frame(region1, sheet1, workBook,"logo");

		return rowNumIncD;
	}
	
	public static int writeDataForVisionTables(Sheet sheet, List<ColumnHeadersVb> columnHeaders, 
		Map<Integer, XSSFCellStyle> styles, int rowNum, Map<Integer,Integer> columnWidths){
		int colNum =0;
		Row row = null;
		Cell cell = null;
		//	Plain Data to be displayed.
		row = sheet.createRow(rowNum);
		//Add headers
		for(ColumnHeadersVb columnHeadersVb:columnHeaders){
			cell = row.createCell(colNum);
			String caption = columnHeadersVb.getDbColumnName() == null ? " ": columnHeadersVb.getDbColumnName();
			caption = caption.replaceAll("_", " ");
			cell.setCellValue(caption);
			columnWidths.put(colNum,(int)getColumnWidth(cell, (styles.get(CELL_STYLE_HEADER_CAP_COL)).getFont(), true, columnWidths.get(colNum)));
			++colNum;
		}
		return colNum;
	}
	
	public static int writeHeadersDashBoard(ReportsWriterVb reportWriterVb, List<ColumnHeadersVb> columnHeaders,
			int rowNum, int columnNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, List<String> colTypes){
		int colNum = columnNum; 
		Row row = null;
		Cell cell = null;
		int titleRowNum = rowNum-1;
		int titleColumnNum = colNum;
		row = sheet.getRow(titleRowNum);
		if(row ==null)
			row =sheet.createRow(titleRowNum);
		cell = row.createCell(colNum);
		cell.setCellValue(reportWriterVb.getReportDescription());
		cell.setCellStyle(styls.get(CELL_STYLE_TITLES));
		
		if(reportWriterVb.getLabelRowCount() >= 2){
			//Where Grouped Columns to be displayed.
			Map<String, List<String>> groupCols = new LinkedHashMap<String, List<String>>();
			Map<String, List<String>> groupColTypes = new LinkedHashMap<String, List<String>>();
			row = sheet.getRow(rowNum);
			if(row ==null)
				row =sheet.createRow(rowNum);
			
			rowNum++;
			Row row1 = sheet.getRow(rowNum);
			if(row1 ==null)
				row1 =sheet.createRow(rowNum);
			
			cell = row.createCell(colNum);
			
			for(ColumnHeadersVb columnHeadersVb1:columnHeaders){
				if((columnHeadersVb1.getLabelColNum() - reportWriterVb.getLabelColCount()) >0 &&  columnHeadersVb1.getLabelRowNum() <=1){
					//These are dataColumns which needs to be grouped.
					groupCols.put(columnHeadersVb1.getCaption(),new ArrayList<String>(5));
					groupColTypes.put(columnHeadersVb1.getCaption(),new ArrayList<String>(5));
				}else if(columnHeadersVb1.getLabelRowNum() <=1){
					//These are captionColumns
					cell = row.createCell(colNum);
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
					cell = row.createCell(colNum);
					cell.setCellValue(columnHeadersVb1.getCaption());
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL));
					Row row2 = sheet.getRow(rowNum);
					if(row2 ==null)
						row2=sheet.createRow(rowNum);
					Cell cell2 = null;
					cell2 = row2.createCell(colNum);
					cell2.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL));
					colTypes.add(columnHeadersVb1.getColType());
					++colNum;
				}else{
					//Need to add these columns to the groups added above.
					for(String colGrp11: groupCols.keySet()){
						groupCols.get(colGrp11).add(columnHeadersVb1.getCaption());
						groupColTypes.get(colGrp11).add(columnHeadersVb1.getColType());
					}
				}
			}
			for(String colGrp11: groupCols.keySet()){
				cell = row.createCell(colNum);
				cell.setCellValue(colGrp11);
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				CellRangeAddress cellrange = new CellRangeAddress(rowNum-1,rowNum-1,colNum, colNum+groupCols.get(colGrp11).size()-1); 
				sheet.addMergedRegion(cellrange);
				for(String colCap:groupCols.get(colGrp11)){
					cell = row1.createCell(colNum);
					cell.setCellValue(colCap);
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_DATA_COL));
					++colNum;
				}
				for(String colType:groupColTypes.get(colGrp11)){
					colTypes.add(colType);
				} 
			}
		}else{
			//Plain Data to be displayed.
			row = sheet.getRow(rowNum);
			if(row==null)
				row=sheet.createRow(rowNum);
			//Add headers
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
				cell = row.createCell(colNum);
				cell.setCellValue(columnHeadersVb.getCaption());
				String type = (reportWriterVb.getLabelColCount() - (colNum+1)) >= 0 ? CAP_COL : DATA_COL;
				if(CAP_COL.equalsIgnoreCase(type)){
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				}else{
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				}
				colTypes.add(columnHeadersVb.getColType());
				++colNum;
			}
		}
		sheet.addMergedRegion(new CellRangeAddress(titleRowNum,titleRowNum,titleColumnNum,colNum-1));
		return colNum;
	}
	
	public static int writeHeadersForVisionTables(Sheet sheet, List<ColumnHeadersVb> columnHeaders, 
			Map<Integer, XSSFCellStyle> styles, int rowNum, Map<Integer,Integer> columnWidths){
		int colNum =0;
		Row row = null;
		Cell cell = null;
		//	Plain Data to be displayed.
		row = sheet.createRow(rowNum);
		//Add headers
		for(ColumnHeadersVb columnHeadersVb:columnHeaders){
			cell = row.createCell(colNum);
			String caption = columnHeadersVb.getCaption() == null ? " ": columnHeadersVb.getCaption();
			if(!"INTERNAL_STATUS".equalsIgnoreCase(caption)){
				if(caption.contains(","))
				{
					String[] parts = caption.split(",");
					caption=parts[1];
				}
				caption = caption.replaceAll("_", " ");
				cell.setCellValue(caption);
				cell.setCellStyle(styles.get(CELL_STYLE_HEADER_CAP_COL));
				columnWidths.put(colNum,(int)getColumnWidth(cell, (styles.get(CELL_STYLE_HEADER_CAP_COL)).getFont(), true, columnWidths.get(colNum)));
				++colNum;
			}
		}
		return colNum;
	}
	
	public static int writeReportDataDashBoard(List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, SXSSFSheet sheet,
			int rowNum, int columnNum, int headerCnt, Map<Integer, XSSFCellStyle>  styls, List<String> columnTypes){
		Row row = null;
		Cell cell = null;
		for(ReportStgVb reportStgVb:reportsStgs){
			row = sheet.getRow(rowNum);
			if(row==null)
				row=sheet.createRow(rowNum);
			
			for(int loopCount =0; loopCount < headerCnt; loopCount++){
				cell = row.createCell(loopCount+columnNum);
				int index = 0;
				String type = (reportWriterVb.getLabelColCount() - (loopCount+1)) >= 0 ? CAP_COL : DATA_COL;
				String colType= columnTypes.size() > loopCount && columnTypes.get(loopCount) != null ? columnTypes.get(loopCount) : "T";
				if(CAP_COL.equalsIgnoreCase(type)){
					index = (loopCount+1);
					switch(getStyle(reportStgVb,rowNum, "T")){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
					}
					XSSFRichTextString string = new XSSFRichTextString(findValue(reportStgVb, type, index));
					cell.setCellValue(string);
				}else{
					index = ((loopCount+1) - reportWriterVb.getLabelColCount());
					switch(getStyle(reportStgVb,rowNum, colType)){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));break;

						case 5:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));break;
						case 6:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));break;
						case 7:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));break;
						case 8:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));break;

						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
					}
					String cellValue = ValidationUtil.replaceComma(findValue(reportStgVb, type, index));
					if("C".equalsIgnoreCase(colType) && ValidationUtil.isValidId(cellValue)){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Long.parseLong(cellValue));
					}else if(ValidationUtil.isNumericDecimal(cellValue)){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(cellValue));
					}else{ 
						cell.setCellValue(cellValue);
					}
				}
			}
			rowNum++;
		}
		return rowNum;
	}
	
	/*	Grid Export*/
	public static void createRowAndColumnsForGridReport(int rowNum, SXSSFSheet sheet, int rowEnd, int columnEnd){
		Row r = null;
		Cell c = null;
		for(int rowIndex = rowNum; rowIndex <= rowEnd; rowIndex++){
			r = sheet.getRow(rowIndex);
			if (r == null) {
			    r = sheet.createRow(rowIndex);
			}
			for(int cellIndex = 0; cellIndex <= columnEnd; cellIndex++){
				c = r.getCell(cellIndex);
				if (c == null) {
				    c = r.createCell(cellIndex);
				    c.setCellValue("");
				}
			}
		}
	}
	public static int writeHeadersForSingleGridReport(ReportsWriterVb reportWriterVb, ExceptionCode gridDataExceptionCode,
			int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, ArrayList reportMasterAl, int headerCount){
		Row row = null;
		Cell cell = null;
		int firstHeaderRowno = rowNum;
		List<ColumnHeadersVb> columnHeadersList = null;
		columnHeadersList =(List<ColumnHeadersVb>)gridDataExceptionCode.getRequest();
		int maxRowSpan = 0;
		for(ColumnHeadersVb columnHeadersVb:columnHeadersList){
				int rowStart = firstHeaderRowno+columnHeadersVb.getLabelRowNum();
				int rowEnd = rowStart+(columnHeadersVb.getRowSpanNum() != 0 ?columnHeadersVb.getRowSpanNum()-1:0);
				int columnStart = columnHeadersVb.getLabelColNum()-1;
				
				int columnEnd = (columnHeadersVb.getColSpanNum() != 0 ?columnHeadersVb.getColSpanNum()-1:0);
				int getRowNum = firstHeaderRowno+columnHeadersVb.getLabelRowNum();
				row = sheet.getRow(getRowNum);
				cell = row.createCell(columnStart);
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				cell.setCellValue(columnHeadersVb.getCaption());						
				if((columnHeadersVb.getColSpanNum() > 1) || columnHeadersVb.getRowSpanNum() > 1){
					int end = columnStart+columnEnd;
					sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, columnStart, end));
				}
				if(maxRowSpan < columnHeadersVb.getRowSpanNum()){
					maxRowSpan = columnHeadersVb.getRowSpanNum();
				}
			}
			headerCount++;
		rowNum = firstHeaderRowno+maxRowSpan;
		reportWriterVb.setDbStatus(headerCount);
		return rowNum+1;
	}	
	
	public static int writeDataForSingleGridReport(ReportsWriterVb reportWriterVb, ExceptionCode gridDataExceptionCode,
			int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, ArrayList reportMasterAl){
		Row row = null;
		Cell cell = null;
		int firstHeaderRowno = rowNum;
		ArrayList reportDisplayAl =new ArrayList();
		List<VcReportGenDataDisplayVb> dataList = new ArrayList<VcReportGenDataDisplayVb>();
		List<VcReportGenDataDisplayVb> baseDataList = new ArrayList<VcReportGenDataDisplayVb>();
		List<ColumnHeadersVb> columnHeadersList = null;
		columnHeadersList =(List<ColumnHeadersVb>)gridDataExceptionCode.getRequest();
		for(int idx =0;idx <reportMasterAl.size();idx++){
			if(reportMasterAl.get(idx)!=null){
				reportDisplayAl = (ArrayList) reportMasterAl.get(idx);
				baseDataList = (List<VcReportGenDataDisplayVb>) reportDisplayAl.get(3);
				dataList = (List<VcReportGenDataDisplayVb>) reportDisplayAl.get(2);
				Integer commonRowId = null;
				////</tr>
				for(VcReportGenDataDisplayVb baseDataVb:baseDataList){
					commonRowId = (commonRowId==null)?baseDataVb.getRowId():commonRowId;
					if(commonRowId!=baseDataVb.getRowId()){
						for(VcReportGenDataDisplayVb dataVb:dataList){
							if(commonRowId == dataVb.getRowId()){
								int rowStart = firstHeaderRowno+dataVb.getRowId();
								int rowEnd = rowStart+(dataVb.getRowSpan() != 0 ?dataVb.getRowSpan()-1:0);
								int colStart = dataVb.getColId()-1;
								
								int colEnd = (dataVb.getColSpan() != 0 ?dataVb.getColSpan()-1:0);
								row = sheet.getRow(firstHeaderRowno+dataVb.getRowId());
								cell = row.createCell(colStart);
								
								if((dataVb.getColSpan() > 1) || dataVb.getRowSpan() > 1){												
									sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colStart, colEnd));
								}											
								if("N".equalsIgnoreCase(dataVb.getColType())){
									if(ValidationUtil.isNumericDecimal(dataVb.getDataToDisplay())){
										cell.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell.setCellValue(Double.valueOf(dataVb.getDataToDisplay()));
									}else{
										cell.setCellValue(dataVb.getDataToDisplay());
									}												
								}else{
									cell.setCellValue(dataVb.getDataToDisplay());
								}
							}
						}
						commonRowId = baseDataVb.getRowId();
					}
					int rowNumer = firstHeaderRowno+baseDataVb.getRowId();
					int colNumer = baseDataVb.getColId()-1;
					row = sheet.getRow(rowNumer);
					cell = row.createCell(colNumer);
					int rowStart = firstHeaderRowno+baseDataVb.getRowId();
					int rowEnd = rowStart+(baseDataVb.getRowSpan() != 0 ?baseDataVb.getRowSpan()-1:0);
					int colStart = baseDataVb.getColId()-1;
					
					int colEnd = (baseDataVb.getColSpan() != 0 ?baseDataVb.getColSpan()-1:0);
					
					if((baseDataVb.getColSpan() > 1) || baseDataVb.getRowSpan() > 1){									
						sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colStart, colEnd));
					}
					
					if("N".equalsIgnoreCase(baseDataVb.getColType())){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(baseDataVb.getDataToDisplay());
					}else{
						cell.setCellValue(baseDataVb.getDataToDisplay());
					}
				}
				for(VcReportGenDataDisplayVb dataVb:dataList){
					if(commonRowId == dataVb.getRowId()){
						int rowNumer = firstHeaderRowno+dataVb.getRowId();
						int colNumer = dataVb.getColId()-1;
						row = sheet.getRow(rowNumer);
						cell = row.createCell(colNumer);
						int rowStart = firstHeaderRowno+dataVb.getRowId()-1;
						int rowEnd = rowStart+(dataVb.getRowSpan() != 0 ?dataVb.getRowSpan()-1:0);
						int colStart = dataVb.getColId()-1;
						
						int colEnd = (dataVb.getColSpan() != 0 ?dataVb.getColSpan()-1:0);
						
						if((dataVb.getColSpan() > 1) || dataVb.getRowSpan() > 1){
							sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colStart, colEnd));
						}									
						if("N".equalsIgnoreCase(dataVb.getColType())){
							if(ValidationUtil.isNumericDecimal(dataVb.getDataToDisplay())){
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell.setCellValue(Double.valueOf(dataVb.getDataToDisplay()));
							}else{
								cell.setCellValue(dataVb.getDataToDisplay());
							}
						}else{
							cell.setCellValue(dataVb.getDataToDisplay());
						}
					}
				}
			}
		}
		return rowNum;
	}

	public static int writeDataForGridReport(ReportsWriterVb reportWriterVb, 
			int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, ArrayList reportDisplayAl, int maxBaseColumns){
		Row row = null;
		Cell cell = null;
		int firstHeaderRowno = rowNum;
		String[] baseColHdrArray = (String[])reportDisplayAl.get(0);
		List<VcReportGenDataDisplayVb> baseDataList = (List<VcReportGenDataDisplayVb>) reportDisplayAl.get(3);
		List<VcReportGenDataDisplayVb> dataList = (List<VcReportGenDataDisplayVb>) reportDisplayAl.get(2);
		row = sheet.getRow(rowNum);
		int cellNumner = 0;
		int maxRowSapn = 0;
		for(String colHdr:baseColHdrArray){
			cell = row.createCell(cellNumner);
			if(!ValidationUtil.isValid(colHdr))
				colHdr = "";
			cell.setCellValue(colHdr);
			cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
			cellNumner++;
		}
		if(maxBaseColumns!=baseColHdrArray.length){
			for(int loopconut = cellNumner; loopconut < maxBaseColumns; loopconut++){
				cell = row.createCell(loopconut);
				cell.setCellValue("");
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
			}
			sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, cellNumner-1, maxBaseColumns-1));
		}
		for(VcReportGenDataDisplayVb baseDataVb:baseDataList){
			int rowStart = firstHeaderRowno+baseDataVb.getRowId();
			int rowEnd = rowStart+(baseDataVb.getRowSpan() != 0 ?baseDataVb.getRowSpan()-1:0);
			int colStart = baseDataVb.getColId()-1;
			
			int colEnd = (baseDataVb.getColSpan() != 0 ?baseDataVb.getColSpan()-1:0);
			row = sheet.getRow(rowStart);
			cell = row.createCell(colStart);
			
			if((baseDataVb.getColSpan() > 1) || baseDataVb.getRowSpan() > 1){
				int end = colStart+colEnd;
				sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colStart, end));
				if(maxRowSapn < baseDataVb.getRowSpan()){
					maxRowSapn = baseDataVb.getRowSpan();
				}
			}
			if("N".equalsIgnoreCase(baseDataVb.getColType())){
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(baseDataVb.getDataToDisplay());
			}else{
				cell.setCellValue(baseDataVb.getDataToDisplay());
			}
		}
		for(VcReportGenDataDisplayVb dataVb:dataList){
			int rowStart = firstHeaderRowno+dataVb.getRowId();
			int rowEnd = rowStart+(dataVb.getRowSpan() != 0 ?dataVb.getRowSpan()-1:0);
			int startDataColumn = dataVb.getColId();
			if(startDataColumn == reportWriterVb.getDbStatus()){
				startDataColumn = startDataColumn +1;	
			}
			int x = ((reportWriterVb.getDbStatus()-dataVb.getColId())*-1)*-1;
			int colStart = (startDataColumn+x)-1;
			
			int colEnd = (dataVb.getColSpan() != 0 ?dataVb.getColSpan()-1:0);
			
			if((dataVb.getColSpan() > 1) || dataVb.getRowSpan() > 1){
				int end = colStart+colEnd;
				sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colStart, end));
				if(maxRowSapn < dataVb.getRowSpan()){
					maxRowSapn = dataVb.getRowSpan();
				}
			}
			int rowNumer = firstHeaderRowno+dataVb.getRowId();
			row = sheet.getRow(rowNumer);
			cell = row.createCell(colStart);
			if("N".equalsIgnoreCase(dataVb.getColType())){
				if(ValidationUtil.isNumericDecimal(dataVb.getDataToDisplay())){
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.valueOf(dataVb.getDataToDisplay()));
				}else{
					cell.setCellValue(dataVb.getDataToDisplay());
				}
			}else{
				cell.setCellValue(dataVb.getDataToDisplay());
			}
		}
		rowNum = rowNum+maxRowSapn; 
		return rowNum;
	}
	public static int writeDataHeadersForGridMutilpleReport(ReportsWriterVb reportWriterVb, 
			int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls,List<ColumnHeadersVb> columnHeadersList){
		Row row = null;
		Cell cell = null;
		int firstHeaderRowno = rowNum;
		int maxRowSpan = 0;
		int dataColumnStart = 0;
		for(ColumnHeadersVb columnHeadersVb:columnHeadersList){
			if(!"T".equalsIgnoreCase(columnHeadersVb.getColType())){
				int rowStart = firstHeaderRowno+columnHeadersVb.getLabelRowNum();
				int rowEnd = rowStart+(columnHeadersVb.getRowSpanNum() != 0 ?columnHeadersVb.getRowSpanNum()-1:0);
				int columnStart = columnHeadersVb.getLabelColNum()-1;
				
				int columnEnd = (columnHeadersVb.getColSpanNum() != 0 ?columnHeadersVb.getColSpanNum()-1:0);
				int getRowNum = firstHeaderRowno+columnHeadersVb.getLabelRowNum();
				row = sheet.getRow(getRowNum);
				cell = row.createCell(columnStart);
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				cell.setCellValue(columnHeadersVb.getCaption());						
				if((columnHeadersVb.getColSpanNum() > 1) || columnHeadersVb.getRowSpanNum() > 1){
					int end = columnStart+columnEnd;
					sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, columnStart, end));
					if(maxRowSpan < columnHeadersVb.getRowSpanNum()){
						maxRowSpan = columnHeadersVb.getRowSpanNum();
					}
				}
				if(dataColumnStart == 0){
					dataColumnStart = columnHeadersVb.getLabelColNum();
				}
				if(dataColumnStart>columnHeadersVb.getLabelColNum()){
					dataColumnStart = columnHeadersVb.getLabelColNum();
				}
			}
		}
		rowNum = firstHeaderRowno+maxRowSpan;
		reportWriterVb.setDbStatus(dataColumnStart);
		return rowNum+1;
	}	
	
	public static int writeXmlDataToExcelForGridExport(ArrayList masterList,Map<Integer, XSSFCellStyle>  styles, int rowNum, SXSSFSheet sheet, boolean titleEnabled, String color, XSSFWorkbook workbook2, String breakStatus,XSSFCellStyle defStyleLeft, XSSFCellStyle defStyleRight, XSSFCellStyle defStyleCenter, XSSFCellStyle defStyleDate, String maxRecordCount, String colMetaDataXML, Integer maxColspan){
		try{
			boolean isMultiLevel = (masterList.size()==1)?false:true;
			rowNum = writeHeaderForGridExcelExport(rowNum, sheet, styles, ((ArrayList<String>)masterList.get(0)).get(0), isMultiLevel, titleEnabled, color, maxColspan);
			for(int masterListIndex = 0;masterListIndex<masterList.size();masterListIndex++){
				rowNum = writeDataForGridExcelExport(rowNum, sheet, styles, ((ArrayList<String>)masterList.get(masterListIndex)).get(0), ((ArrayList<String>)masterList.get(masterListIndex)).get(1), isMultiLevel,workbook2 ,"S",defStyleLeft, defStyleRight, defStyleCenter, defStyleDate,maxRecordCount, colMetaDataXML, maxColspan, ((ArrayList<String>)masterList.get(masterListIndex)).get(5));
			}
			return Constants.SUCCESSFUL_OPERATION;
		}catch(Exception e){
			e.printStackTrace();
			return Constants.ERRONEOUS_OPERATION;
		}
	}
	
	public static int writeHeaderForGridExcelExport(int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle> styles, String headerXml, boolean isMultiLevel, boolean titleEnabled, String color, Integer maxColspan){
		try{
			Workbook workbook = sheet.getWorkbook();
			byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
			XSSFColor rowClr = new XSSFColor(greenClr);
			if(titleEnabled==true){
				if(ValidationUtil.isValid(color)){
					if(!color.contains("#")){
						color ="#"+color;
					}
					rowClr = new XSSFColor(CommonUtils.hex2Rgb(color));
				}
			}
			Font fontHeader = createFont(workbook, IndexedColors.WHITE.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
			XSSFCellStyle csHeaderCaptionColTop = createStyle(workbook, rowClr, CellStyle.ALIGN_CENTER, fontHeader, null, CellStyle.BORDER_NONE , null); 
			styles.put(CELL_STYLE_HEADER_CAP_COL_TOP, csHeaderCaptionColTop);
			
			XSSFCellStyle localHeaderStyle=styles.get(CELL_STYLE_HEADER_CAP_COL_TOP);
			localHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			localHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			localHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			localHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
	    	DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
	    	InputStream is = new ByteArrayInputStream(headerXml.getBytes(Charset.forName("UTF-8")));
	    	Document doc = dBuilder.parse(new InputSource(is));
	    	doc.getDocumentElement().normalize();
			
	    	Element rootElement = doc.getDocumentElement();
	    	int maxColumnCount = 0;
	    	NodeList rowList = rootElement.getChildNodes();
	    	int hCnt=0;
	    	for(int rowIndex = 0;rowIndex<rowList.getLength();rowIndex++){
	    		Node rowNode = rowList.item(rowIndex);
	    		Element rowElement = (Element) rowNode;
	    		Row row = sheet.createRow((Integer.parseInt(rowElement.getAttribute("LABEL_ROW_NUM"))-1)+rowNum);
	    		NodeList colList = rowElement.getChildNodes();
				boolean colflag=false; 
	    		for(int colIndex = 0;colIndex<colList.getLength();colIndex++){
	    			Node colNode = colList.item(colIndex);
	    			Element colElement = (Element) colNode;
	    				int rowSpan = (ValidationUtil.isValid(colElement.getAttribute("ROW_SPAN")))?Integer.parseInt(colElement.getAttribute("ROW_SPAN")):1;
		    			int colSpan = (ValidationUtil.isValid(colElement.getAttribute("COL_SPAN")))?Integer.parseInt(colElement.getAttribute("COL_SPAN")):1;
		    			int colId = Integer.parseInt(colElement.getAttribute("LABEL_COL_NUM"))-1;
		    			
		    			Cell cell = null;
		    			if(row.getCell(colId)==null){
		    				cell = row.createCell(colId);	
		    			}else{
		    				colId=colId+1;
		    				cell = row.createCell(colId);	
		    			}
		    			String displayColumn = colElement.getTextContent().replaceAll("_", " ");

		    			CellRangeAddress cellRangeAddress = null;
		    			
						if("T".equalsIgnoreCase(colElement.getAttribute("COL_TYPE")) && isMultiLevel==true && colflag==false){
			    			cell.setCellValue("");
			    			cell.setCellStyle(localHeaderStyle);
			    			colSpan =maxColspan;
							colflag=true;
							if(rowSpan>1 && colSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),((rowIndex+rowNum)+(rowSpan-1)),colId,(colId+(colSpan-1)));
			    			else if(rowSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),((rowIndex+rowNum)+(rowSpan-1)),colId,colId);
			    			else if(colSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),(rowIndex+rowNum),colId,(colId+(colSpan-1)));
			    			if(cellRangeAddress!=null){
			    				sheet.addMergedRegion(cellRangeAddress);
			    				setBorderForCell(cell, cellRangeAddress, sheet, workbook);
			    			}
						}else if("T".equalsIgnoreCase(colElement.getAttribute("COL_TYPE")) && isMultiLevel==true && colflag==true){
						}else{
			    			cell.setCellValue(displayColumn);
			    			cell.setCellStyle(localHeaderStyle);
							if(rowSpan>1 && colSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),((rowIndex+rowNum)+(rowSpan-1)),colId,(colId+(colSpan-1)));
			    			else if(rowSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),((rowIndex+rowNum)+(rowSpan-1)),colId,colId);
			    			else if(colSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),(rowIndex+rowNum),colId,(colId+(colSpan-1)));
			    			if(cellRangeAddress!=null){
			    				sheet.addMergedRegion(cellRangeAddress);
			    				setBorderForCell(cell, cellRangeAddress, sheet, workbook);
			    			}
						}
	    			hCnt++;
	    		}
	    		maxColumnCount = maxColumnCount<colList.getLength()?colList.getLength():maxColumnCount;
	    	}
			rowNum = rowList.getLength()+rowNum;
			return rowNum;
		}catch(Exception e){
			e.printStackTrace();
			return rowNum;
		}
	}
	public static String toTitleCase(String plainText) {
    	StringBuilder titleCase = new StringBuilder();
    	boolean nextTitleCase = true;
    	for (char c : plainText.toLowerCase().toCharArray()) {
    		if (!Character.isLetterOrDigit(c)) {
    			nextTitleCase = true;
    		}else if(nextTitleCase){
    			c = Character.toTitleCase(c);
    			nextTitleCase = false;
    		}
    		titleCase.append(c);
    	}
    	return titleCase.toString();
    }
	public static int writeDataForGridExcelExport(int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle> styles, String headerXml, String dataXml, boolean isMultiLevel, XSSFWorkbook workbook2 , String breakStatus, XSSFCellStyle defStyleLeft, XSSFCellStyle defStyleRight,XSSFCellStyle defStyleCenter,XSSFCellStyle defStyleDate, String maxRecordStyleCount, String colMetaDataXML,Integer maxColspan, String maxColCnt){
		try{
			Workbook workbook = sheet.getWorkbook();
			byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
			XSSFColor greenXClor = new XSSFColor(greenClr);
			Font fontHeader = createFont(workbook, IndexedColors.WHITE.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
			XSSFCellStyle csHeaderCaptionColTop = createStyle(workbook, greenXClor, CellStyle.ALIGN_CENTER, fontHeader, null, CellStyle.BORDER_NONE , null); 
			styles.put(CELL_STYLE_HEADER_CAP_COL_TOP, csHeaderCaptionColTop);

			XSSFCellStyle localHeaderStyle=styles.get(CELL_STYLE_HEADER_CAP_COL_TOP);
			localHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			localHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			localHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			localHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			
			CellStyle style=sheet.getWorkbook().createCellStyle();
			style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
	    	DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
	    	
	    	if(isMultiLevel){
	    		InputStream is = new ByteArrayInputStream(headerXml.getBytes(Charset.forName("UTF-8")));
		    	Document doc = dBuilder.parse(new InputSource(is));
		    	doc.getDocumentElement().normalize();
				
		    	Element rootElement = doc.getDocumentElement();
		    	int maxColumnCount = 0;
		    	NodeList rowList = rootElement.getChildNodes();
				Integer addColSpan=0;
		    	for(int rowIndex = 0;rowIndex<rowList.getLength();rowIndex++){
		    		Node rowNode = rowList.item(rowIndex);
		    		Element rowElement = (Element) rowNode;
		    		Row row = sheet.createRow((Integer.parseInt(rowElement.getAttribute("LABEL_ROW_NUM"))-1)+rowNum);
		    		NodeList colList = rowElement.getChildNodes();
					int t=0;
		    		for(int colIndex = 0;colIndex<colList.getLength();colIndex++){
						t++;
		    			Node colNode = colList.item(colIndex);
		    			Element colElement = (Element) colNode;
		    			if("T".equalsIgnoreCase(colElement.getAttribute("COL_TYPE"))){
		    				int rowSpan = (ValidationUtil.isValid(colElement.getAttribute("ROW_SPAN")))?Integer.parseInt(colElement.getAttribute("ROW_SPAN")):1;
			    			int colSpan = (ValidationUtil.isValid(colElement.getAttribute("COL_SPAN")))?Integer.parseInt(colElement.getAttribute("COL_SPAN")):1;
			    			
			    			if("T".equalsIgnoreCase(colElement.getAttribute("COL_TYPE")) && isMultiLevel==true){
								if(colSpan==0){colSpan=1;}
								addColSpan =addColSpan+colSpan;
						        int len=Integer.parseInt(maxColCnt);
								if(len==t){
									if(addColSpan!=maxColspan){
										colSpan=maxColspan-addColSpan;
										colSpan=colSpan+addColSpan;
									}
								}
							}
			    			int colId = Integer.parseInt(colElement.getAttribute("LABEL_COL_NUM"))-1;
			    			Cell cell = row.createCell(colId);
			    			
			    			String displayColumn = colElement.getTextContent().replaceAll("_", " ");
			    			cell.setCellValue(displayColumn);
			    			cell.setCellStyle(localHeaderStyle);
			    			CellRangeAddress cellRangeAddress = null;
			    			if(rowSpan>1 && colSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),((rowIndex+rowNum)+(rowSpan-1)),colId,(colId+(colSpan-1)));
			    			else if(rowSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),((rowIndex+rowNum)+(rowSpan-1)),colId,colId);
			    			else if(colSpan>1)
			    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),(rowIndex+rowNum),colId,(colId+(colSpan-1)));
			    			if(cellRangeAddress!=null){
			    				sheet.addMergedRegion(cellRangeAddress);
			    				setBorderForCell(cell, cellRangeAddress, sheet, workbook);
			    			}
		    			}
		    		}
		    		maxColumnCount = maxColumnCount<colList.getLength()?colList.getLength():maxColumnCount;
		    	}
				rowNum = rowList.getLength()+rowNum;
	    	}
	    	
	    	InputStream is = new ByteArrayInputStream(dataXml.getBytes(Charset.forName("UTF-8")));
	    	Document doc = dBuilder.parse(new InputSource(is));
	    	doc.getDocumentElement().normalize();
			
	    	Element rootElement = doc.getDocumentElement();
	    	int maxColumnCount = 0;
	    	NodeList rowList = rootElement.getChildNodes();
	    	for(int rowIndex = 0;rowIndex<rowList.getLength();rowIndex++){
	    		Node rowNode = rowList.item(rowIndex);
	    		Element rowElement = (Element) rowNode;
	    		Row row = sheet.createRow((Integer.parseInt(rowElement.getAttribute("ROW_ID"))-1)+rowNum);
	    		NodeList colList = rowElement.getChildNodes();
	    		int t=0;
				Integer addColSpan=0;
	    		for(int colIndex = 0;colIndex<colList.getLength();colIndex++){
					t++;
	    			Node colNode = colList.item(colIndex);
	    			Element colElement = (Element) colNode;
	    			String caption = (ValidationUtil.isValid(colElement.getAttribute("CAPTION")))?colElement.getAttribute("CAPTION"):"";
    				int rowSpan = (ValidationUtil.isValid(colElement.getAttribute("ROW_SPAN")))?Integer.parseInt(colElement.getAttribute("ROW_SPAN")):1;
	    			int colSpan = (ValidationUtil.isValid(colElement.getAttribute("COL_SPAN")))?Integer.parseInt(colElement.getAttribute("COL_SPAN")):1;
	    			int colId = Integer.parseInt(colElement.getAttribute("COL_ID"))-1;
	    			Cell cell=null;
	    			if(row.getCell(colId)==null){
	    				cell = row.createCell(colId);	
	    			}else{
	    				colId=colId+1;
	    				cell = row.createCell(colId);	
	    			}
	    			String cellValue=colElement.getTextContent();
	    			
	    			if(ValidationUtil.isValid(cellValue)){
	    				cellValue=cellValue.trim();
	    			}else{
	    				cellValue="";
	    			}
	    			/*if(!caption.contains("DATA_COLUMN")){
						cellValue = cellValue.replaceAll("_", " ");
						cellValue = toTitleCase(cellValue.toLowerCase().trim());
					}*/
	    			cell.setCellValue(cellValue);
	    			String subGrandFormatType=colElement.getAttribute("FORMAT_TYPE");
	    			
	    			String colColor=(ValidationUtil.isValid(colElement.getAttribute("COLUMN_COLOR")))
							? "#"+colElement.getAttribute("COLUMN_COLOR") : "#000000";
							
					String colBgColor=(ValidationUtil.isValid(colElement.getAttribute("COLUMN_BGCOLOR")))
									? "#"+colElement.getAttribute("COLUMN_BGCOLOR") : "#FFFFFF";
					
					String colSize=(ValidationUtil.isValid(colElement.getAttribute("COLUMN_SIZE")))
											? colElement.getAttribute("COLUMN_SIZE") : "10PX";
											
					String align=(ValidationUtil.isValid(colElement.getAttribute("COLUMN_FORMAT")))
													? colElement.getAttribute("COLUMN_FORMAT") : "";
													
					String formatStyle="background-color:"+colBgColor+";color:"+colColor+";font-size:"+colSize+";";								
					if(ValidationUtil.isValid(align)){
						formatStyle="background-color:"+colBgColor+";color:"+colColor+";font-size:"+colSize+";text-align:"+align+";";
					}
					if("T".equalsIgnoreCase(colElement.getAttribute("COL_TYPE")) && isMultiLevel==true){
						if(colSpan==0){colSpan=1;}
						addColSpan =addColSpan+colSpan;
				        int len=Integer.parseInt(maxColCnt);
						if(len==t){
							if(addColSpan!=maxColspan){
								colSpan=maxColspan-addColSpan;
								colSpan=colSpan+addColSpan;
							}
						}
					}
					
					
	    			String dimension = "";//Dimension/Measure/Identifier
					String colType = "";//Text/Date/Number/Count
					String colDataFormat = "";//Date/Number/Count
					Matcher matcher2 = Pattern.compile("<column><name>"+caption+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>", Pattern.DOTALL).matcher(colMetaDataXML);
	    			while (matcher2.find()) {
	    				dimension =ValidationUtil.isValid(matcher2.group(1)) ? matcher2.group(1) : "D";
	    				colType =ValidationUtil.isValid(matcher2.group(3)) ? matcher2.group(3) : "";
	    				colDataFormat =ValidationUtil.isValid(matcher2.group(4)) ? matcher2.group(4) : "";
	    			}
					if(!ValidationUtil.isValid(colType)){
						if("T".equalsIgnoreCase(dimension) || "D".equalsIgnoreCase(dimension)){
							colType="T";
							colDataFormat="-1";
						}else if("M".equalsIgnoreCase(dimension) || "N".equalsIgnoreCase(dimension)){
							colType="N";
							colDataFormat="1";
						}
					}
					if(!ValidationUtil.isValid(align)){
						if(caption.contains("DATA_COLUMN")){
							align="right";
							dimension="M";
						}
					}
	    			boolean isStylechange=false;
					
					if("S".equalsIgnoreCase(breakStatus)){
			 			int rowDataCount =rowList.getLength();
			 			if(!ValidationUtil.isValid(maxRecordStyleCount)){
							maxRecordStyleCount ="5000";
						}
			 			if(rowDataCount > Integer.parseInt(maxRecordStyleCount)){
							isStylechange=false;
						}else{
							/************For Font Weight************/
							boolean fontvalueChanges=false;
							if(formatStyle != null && formatStyle.contains("font-weight:") ){
								String weight =CommonUtils.getDataBased(formatStyle, "font-style:",11);
								if("Bold".equalsIgnoreCase(weight.trim())) {
									isStylechange =true;
									fontvalueChanges=true;
									
								}
							}
							/************For Format Type************/
							if(subGrandFormatType.equalsIgnoreCase("S") || subGrandFormatType.equalsIgnoreCase("G")){
								isStylechange =true;
								fontvalueChanges=true;
							}
							/************For Background Color************/
							boolean colorvalueChanges=false;
							XSSFColor color = new XSSFColor();
							if(formatStyle != null && formatStyle.contains("background-color:") ){
								color = new XSSFColor(CommonUtils.hex2Rgb(CommonUtils.getcolorCode(formatStyle)));
				 				if(!color.getARGBHex().equals("FFFFFFFF") && !CommonUtils.getcolorCode(formatStyle).equalsIgnoreCase("#FFFFFF")){
									colorvalueChanges =true;
									isStylechange =true;
								}
							}
							/************For Text Color************/
							XSSFColor txtcolor = new XSSFColor();
							boolean txtColorvalueChanges=false;
							if(formatStyle != null && formatStyle.contains(";color:") ){
								String tmpString =formatStyle.substring(formatStyle.indexOf(";color:")+7);
								tmpString = tmpString.substring(0, tmpString.indexOf(";"));
								txtcolor = new XSSFColor(CommonUtils.hex2Rgb(tmpString));
								if(!tmpString.equals("#000000")) {
									txtColorvalueChanges =true;
									isStylechange =true;
								}
								if(tmpString.equals("#FFFFFF")) {
									txtcolor = new XSSFColor(CommonUtils.hex2Rgb("#000000"));	
								}
				 				
							}
							/************For Font Family************/
							boolean fontFamilyChanges=false;
							String fontName="Verdana";
							if(formatStyle != null && formatStyle.contains("font-family:") ){
								fontName =CommonUtils.getDataBased(formatStyle, "font-family:",12);
								if(!defStyleLeft.getFont().getFontName().equalsIgnoreCase(fontName)){
									fontFamilyChanges =true;
									isStylechange =true;
								}
							}
							/************For Font Weight************/
							if(formatStyle != null && formatStyle.contains("font-weight:") ){
								String weight =CommonUtils.getDataBased(formatStyle, "font-style:",11);
								if("Bold".equalsIgnoreCase(weight.trim())) {
									isStylechange =true;
									fontvalueChanges=true;
									
								}
							}
							/************For Font Height************/
							boolean fontHeightChanges=false;
							String siz ="10PX";
							if(formatStyle != null && formatStyle.contains("font-size:") ){
								siz =CommonUtils.getDataBased(formatStyle, "font-size:",10);
								siz=siz.replaceAll("px", "");
								siz=siz.replaceAll("PX", "");
								if(!"10".equalsIgnoreCase(siz)) {
									isStylechange =true;
									fontHeightChanges=true;
								}
							}
							/************For Font Alignment************/
							boolean fontalignmentChanges=false;
							if("M".equalsIgnoreCase(dimension)){
								formatStyle =formatStyle+"text-align:right;";
							}else{
								formatStyle = formatStyle+"text-align:left;";
							}
							align ="left";
							if(formatStyle != null && formatStyle.contains("text-align:") ){
								align =CommonUtils.getDataBased(formatStyle, "text-align:",11);
								if(!"left".equalsIgnoreCase(align)){
									fontalignmentChanges =true;
									isStylechange =true;
								}
							}
							if(isStylechange==true){
								if(colorvalueChanges ==false && fontvalueChanges==false && 
										fontFamilyChanges==false && fontHeightChanges==false
										&& txtColorvalueChanges==false && fontalignmentChanges==true){
									XSSFCellStyle defStyleNewA=ExcelExportUtil.getDefaultStyleLeft(workbook2);
									if("right".equalsIgnoreCase(align)) {
										defStyleNewA.setAlignment(CellStyle.ALIGN_RIGHT);
									}else if("center".equalsIgnoreCase(align)) {
										defStyleNewA.setAlignment(CellStyle.ALIGN_CENTER);
									}
									if(!"M".equalsIgnoreCase(dimension) && colType.equalsIgnoreCase("D")){
										XSSFCellStyle csHeaderCaptionColTop3 =createCellDataFormatList(cell,cellValue,defStyleDate,dimension,colType,colDataFormat,workbook2);
										cell.setCellStyle(csHeaderCaptionColTop3);
									}else{
										XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleNewA,dimension,colType,colDataFormat,workbook2);
										cell.setCellStyle(csHeaderCaptionColTop1);
									}
								}else{
									XSSFCellStyle defStyleNew=ExcelExportUtil.getDefaultStyleLeft(workbook2);
									if(colorvalueChanges ==true){
										defStyleNew.setFillForegroundColor(color);
									}
									if(fontvalueChanges==true){
										defStyleNew.getFont().setBold(true);
										defStyleNew.getFont().setBoldweight(Font.BOLDWEIGHT_BOLD);
									}
									if(fontFamilyChanges==true){
										defStyleNew.getFont().setFontName(fontName);
									}
									if(fontHeightChanges==true){
										defStyleNew.getFont().setFontHeightInPoints((short)new Short(siz));
									}
									if(txtColorvalueChanges==true){
										defStyleNew.getFont().setColor(txtcolor);
									}
									if(fontalignmentChanges==true){
										if("right".equalsIgnoreCase(align)) {
											defStyleNew.setAlignment(CellStyle.ALIGN_RIGHT);
										}else if("center".equalsIgnoreCase(align)) {
											defStyleNew.setAlignment(CellStyle.ALIGN_CENTER);
										}
									}
									if(!"M".equalsIgnoreCase(dimension) && colType.equalsIgnoreCase("D")){
										XSSFCellStyle csHeaderCaptionColTop3 =createCellDataFormatList(cell,cellValue,defStyleDate,dimension,colType,colDataFormat,workbook2);
										cell.setCellStyle(csHeaderCaptionColTop3);
									}else{
										XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleNew,dimension,colType,colDataFormat,workbook2);
										cell.setCellStyle(csHeaderCaptionColTop1);
									}
								}
							}else{
								if(!"M".equalsIgnoreCase(dimension) && colType.equalsIgnoreCase("D")){
									XSSFCellStyle csHeaderCaptionColTop3 =createCellDataFormatList(cell,cellValue,defStyleDate,dimension,colType,colDataFormat,workbook2);
									cell.setCellStyle(csHeaderCaptionColTop3);
								}else{
									XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleLeft,dimension,colType,colDataFormat,workbook2);
									cell.setCellStyle(csHeaderCaptionColTop1);
								}
							}
						}
					}
	    			CellRangeAddress cellRangeAddress = null;
	    			if(rowSpan>1 && colSpan>1)
	    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),((rowIndex+rowNum)+(rowSpan-1)),colId,(colId+(colSpan-1)));
	    			else if(rowSpan>1)
	    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),((rowIndex+rowNum)+(rowSpan-1)),colId,colId);
	    			else if(colSpan>1)
	    				cellRangeAddress = new CellRangeAddress((rowIndex+rowNum),(rowIndex+rowNum),colId,(colId+(colSpan-1)));
    				if(cellRangeAddress!=null){
	    				sheet.addMergedRegion(cellRangeAddress);
	    				setBorderForCell(cell, cellRangeAddress, sheet, workbook);
	    			}
	    		}
	    		maxColumnCount = maxColumnCount<colList.getLength()?colList.getLength():maxColumnCount;
	    	}
			rowNum = rowList.getLength()+rowNum;
			return rowNum;
		}catch(Exception e){
			e.printStackTrace();
			return rowNum;
		}
	}
	public static ExceptionCode writeXmlDataToExcelForChartExport(Workbook workBook,ExceptionCode chartDataExceptionCode,Map<Integer, XSSFCellStyle>  styles, int rowNum, SXSSFSheet sheet){
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			String chartXmlData = (String) chartDataExceptionCode.getResponse();
			int maxColCount = writeChartDataToExcel(workBook, sheet, styles, chartXmlData, rowNum);
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setResponse(maxColCount);
			return exceptionCode;
		}catch(Exception e){
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			return exceptionCode;
		}
	}
	public static int writeChartDataToExcel(Workbook workBook,SXSSFSheet sheet, Map<Integer, XSSFCellStyle> styles, String chartXmlData, int rowNum) throws Exception{
		Font fontHeader = createFont(workBook, IndexedColors.WHITE.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
		XSSFColor greenXClor = new XSSFColor(greenClr);
		XSSFCellStyle csHeaderCaptionColTop = createStyle(workBook, greenXClor, CellStyle.ALIGN_CENTER, fontHeader, null, CellStyle.BORDER_NONE , null); //For Multi headers reports
		styles.put(CELL_STYLE_HEADER_CAP_COL_TOP, csHeaderCaptionColTop);
		
		XSSFCellStyle localHeaderStyle=styles.get(CELL_STYLE_HEADER_CAP_COL_TOP);
		localHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		localHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		localHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		localHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		
		CellStyle style=sheet.getWorkbook().createCellStyle();
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		
		DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
    	DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
		InputStream is = new ByteArrayInputStream(chartXmlData.getBytes(Charset.forName("UTF-8")));
    	Document doc = dBuilder.parse(new InputSource(is));
    	doc.getDocumentElement().normalize();
		
    	Element rootElement = doc.getDocumentElement();
    	NodeList rowList = rootElement.getChildNodes();
    	int maxColumnLength = 0;
    	/* Write header with header style */
    	for(int rowIndex = 0;rowIndex<1;rowIndex++){
    		Node rowNode = rowList.item(rowIndex);
    		Element rowElement = (Element) rowNode;
    		Row row = sheet.createRow((Integer.parseInt(rowElement.getAttribute("ROW_ID"))-1)+rowNum);
    		NodeList colList = rowElement.getChildNodes();
    		for(int colIndex = 0;colIndex<colList.getLength();colIndex++){
    			Node colNode = colList.item(colIndex);
    			Element colElement = (Element) colNode;
    			int colId = Integer.parseInt(colElement.getAttribute("COL_ID"))-1;
    			Cell cell = row.createCell(colId);
    			cell.setCellValue(colElement.getTextContent());
    			cell.setCellStyle(localHeaderStyle);
    		}
    		maxColumnLength = (maxColumnLength<colList.getLength())?colList.getLength():maxColumnLength;
    	}
    	/* Write data with header style */
    	for(int rowIndex = 1;rowIndex<rowList.getLength();rowIndex++){
    		Node rowNode = rowList.item(rowIndex);
    		Element rowElement = (Element) rowNode;
    		Row row = sheet.createRow((Integer.parseInt(rowElement.getAttribute("ROW_ID"))-1)+rowNum);
    		NodeList colList = rowElement.getChildNodes();
    		for(int colIndex = 0;colIndex<colList.getLength();colIndex++){
    			Node colNode = colList.item(colIndex);
    			Element colElement = (Element) colNode;
    			int colId = Integer.parseInt(colElement.getAttribute("COL_ID"))-1;
    			Cell cell = row.createCell(colId);
    			cell.setCellValue(colElement.getTextContent());
    			cell.setCellStyle(style);
    		}
    		maxColumnLength = (maxColumnLength<colList.getLength())?colList.getLength():maxColumnLength;
    	}
    	return maxColumnLength;
	}
	
	public static void setBorderForCell(Cell cell, CellRangeAddress cellRangeAddress, Sheet sheet, Workbook workbook){
		try{
			RegionUtil.setBorderTop(cell.getCellStyle().getBorderTop(), cellRangeAddress, sheet, workbook);
			RegionUtil.setBorderLeft(cell.getCellStyle().getBorderLeft(), cellRangeAddress, sheet, workbook);
			RegionUtil.setBorderRight(cell.getCellStyle().getBorderRight(), cellRangeAddress, sheet, workbook);
			RegionUtil.setBorderBottom(cell.getCellStyle().getBorderBottom(), cellRangeAddress, sheet, workbook);
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public static XSSFCellStyle getDefaultStyleLeft(XSSFWorkbook workbook2){
		XSSFColor blackColor = new XSSFColor(CommonUtils.hex2Rgb("#000000"));
		Font defFont = createFont(workbook2,blackColor.getIndexed() ,Font.BOLDWEIGHT_NORMAL, "Verdana", 10);
		XSSFColor whiteClr = new XSSFColor(Color.WHITE);
		XSSFCellStyle defStyle = createStyle(workbook2, whiteClr, CellStyle.ALIGN_LEFT, defFont, null, CellStyle.BORDER_THIN, blackColor);
		defStyle.setTopBorderColor(blackColor.getIndexed());
		defStyle.setLeftBorderColor(blackColor.getIndexed());
		defStyle.setRightBorderColor(blackColor.getIndexed());
		return defStyle;
	}
	public static XSSFCellStyle getDefaultStyleRight(XSSFWorkbook workbook2){
		XSSFColor blackColor = new XSSFColor(CommonUtils.hex2Rgb("#000000"));
		Font defFont = createFont(workbook2,blackColor.getIndexed() ,Font.BOLDWEIGHT_NORMAL, "Verdana", 10);
		XSSFColor whiteClr = new XSSFColor(Color.WHITE);
		XSSFCellStyle defStyle = createStyle(workbook2, whiteClr, CellStyle.ALIGN_RIGHT, defFont, null, CellStyle.BORDER_THIN, blackColor);
		defStyle.setTopBorderColor(blackColor.getIndexed());
		defStyle.setLeftBorderColor(blackColor.getIndexed());
		defStyle.setRightBorderColor(blackColor.getIndexed());
		return defStyle;
	}
	public static XSSFCellStyle getDefaultStyleCenter(XSSFWorkbook workbook2){
		XSSFColor blackColor = new XSSFColor(CommonUtils.hex2Rgb("#000000"));
		Font defFont = createFont(workbook2,blackColor.getIndexed() ,Font.BOLDWEIGHT_NORMAL, "Verdana", 10);
		XSSFColor whiteClr = new XSSFColor(Color.WHITE);
		XSSFCellStyle defStyle = createStyle(workbook2, whiteClr, CellStyle.ALIGN_CENTER, defFont, null, CellStyle.BORDER_THIN, blackColor);
		defStyle.setTopBorderColor(blackColor.getIndexed());
		defStyle.setLeftBorderColor(blackColor.getIndexed());
		defStyle.setRightBorderColor(blackColor.getIndexed());
		return defStyle;
	}
	public static boolean isNumeric(String str) {
		  NumberFormat formatter = NumberFormat.getInstance();
		  ParsePosition pos = new ParsePosition(0);
		  formatter.parse(str, pos);
		  return str.length() == pos.getIndex();
		}
	
	public static int writeListDataValuesList(VcReportGenerationVb vObjMain, ReportsWriterVb reportsWriterVb, SXSSFSheet sheet, List<String> colTyps,
			Map<Integer, XSSFCellStyle> styls, ArrayList<VcRGColumnMetadataVb> dataCondition, Object[][] multiDataArr,
			int rowNum, Map<Integer, Integer> columnWidths, List<ColumnHeadersVb> columnHeaders,XSSFWorkbook workbook2,String breakStatus, XSSFCellStyle defStyleLeft, XSSFCellStyle defStyleRight, XSSFCellStyle defStyleCenter,  XSSFCellStyle defStyleDate,String maxRecordStyleCount){
		Row row = null;
		Cell cell = null;
		int retVal = 0;
		try {
			for(int rowIndex=0; rowIndex< multiDataArr.length; rowIndex++) {
				row = sheet.createRow(rowNum);
				int column =0;
				String totalDisplayValue = "&&";
				if(vObjMain.isSubTotalAvailable() || vObjMain.isGrandTotalAvailable()){
		        	int multiDataLength = multiDataArr[rowIndex].length;
		        	VcReportGenDataDisplayVb vObjForSubTotal = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][multiDataLength-1];
		        	if(ValidationUtil.isValid(vObjForSubTotal.getDataToDisplay()) && !"null".equalsIgnoreCase(vObjForSubTotal.getDataToDisplay())){
		        		String dataVal = vObjForSubTotal.getDataToDisplay();
	        			String indexCol="";
	        			String indexColData ="";
		        		
		        		//if(!dataVal.equalsIgnoreCase("G")){
	        			if(ValidationUtil.isValid(dataVal) && dataVal.indexOf("Grand_Total")==-1){
		        			String[] dataValArr = dataVal.split("\\$\\@\\!");
		        			indexCol=dataValArr[0];
			        		totalDisplayValue = "Total("+dataValArr[1]+")";
			        		indexColData =totalDisplayValue;
		        		}else{
		        			totalDisplayValue="$$";
		        			//levelIndex = Integer.parseInt(vObjMain.getSubTotalLevelCount()+1);
		        			String[] dataValArr = dataVal.split("\\$\\@\\!");
		        			indexCol = dataValArr[0];
		        			indexColData =dataValArr[1];
		        			indexColData =indexColData.replaceAll("_", " ");
		        		}
		        		retVal =generateColumnContentforExcl(totalDisplayValue,multiDataArr,rowIndex,dataCondition,cell,row,column,workbook2,styls,columnWidths,"TOT",defStyleLeft, defStyleRight, defStyleCenter,defStyleDate,breakStatus , maxRecordStyleCount, indexCol, indexColData);
		        	}else{
		        		retVal = generateColumnContentforExcl(totalDisplayValue,multiDataArr,rowIndex,dataCondition,cell,row,column,workbook2,styls,columnWidths,"TOT", defStyleLeft, defStyleRight, defStyleCenter, defStyleDate,breakStatus, maxRecordStyleCount, "", "");
		        	}
		        }else{
		        	retVal =generateColumnContentforExcl(totalDisplayValue,multiDataArr,rowIndex,dataCondition,cell,row,column,workbook2,styls,columnWidths,"", defStyleLeft, defStyleRight, defStyleCenter, defStyleDate, breakStatus, maxRecordStyleCount, "", "");
				}
			  	rowNum++;
			  	if(retVal==1){
        			logger.error("Creating more style will break the code:"+vObjMain.getSubReportId()+"  Row num["+rowNum+"]");
        			rowNum=0;
        			break;
        		}
			}
		}catch (Exception e) {
			rowNum =0;
			e.printStackTrace();
			return rowNum;
		}
		return rowNum;
	}
	
	private static int generateColumnContentforExcl(String totalDisplayValue, Object[][] multiDataArr, int rowIndex, ArrayList<VcRGColumnMetadataVb> dataCondition, 
			Cell cell, Row row, int column, XSSFWorkbook workbook2, Map<Integer, XSSFCellStyle> styls, Map<Integer, Integer> columnWidths, String rowType, XSSFCellStyle defStyleLeft, XSSFCellStyle defStyleRight, XSSFCellStyle defStyleCenter, XSSFCellStyle defStyleDate,String breakStatus, String maxRecordStyleCount, String indexCol, String indexColData ) {
		int retVal =0;
 		try{
 			String ch="";
 			int index=0;
 			int t=rowIndex;
 			for(int colIndex=0; colIndex<multiDataArr[rowIndex].length; colIndex++){
	 			if(dataCondition.size()>colIndex && dataCondition.get(colIndex).getColDisplayType().equalsIgnoreCase("Y")){
	 				VcReportGenDataDisplayVb vObjForDisplay = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][colIndex];
	 				if(ValidationUtil.isValid(vObjForDisplay.getDataToDisplay()) && "null".equalsIgnoreCase(vObjForDisplay.getDataToDisplay())){
			        	 vObjForDisplay.setDataToDisplay("");
			        }
	 				if(ValidationUtil.isValid(indexCol) && (Integer.parseInt(indexCol)-1==colIndex)){
			             vObjForDisplay.setDataToDisplay(indexColData);
					}
					boolean isStylechange=false;
					cell = row.createCell(column);
					if(!totalDisplayValue.equals("&&")){
						vObjForDisplay.setStyleForData("background-color:#dfe8f6;text-align:left;font-size:10px;font-family:Verdana;font-weight: bold;");
					}
					String cellValue =	(vObjForDisplay.getDataToDisplay().equals("!!")&& !totalDisplayValue.equals("&&"))?totalDisplayValue:vObjForDisplay.getDataToDisplay();
					cell.setCellValue(cellValue);
					
					if(ValidationUtil.isValid(cellValue) && "Y".equalsIgnoreCase(dataCondition.get(colIndex).getMaskingBy())
							&& (ValidationUtil.isValid(dataCondition.get(colIndex).getMaskingChar()) || ValidationUtil.isValid(dataCondition.get(colIndex).getMaskingFirstPartial()))
							){ 
						int dataLength=cellValue.length();
						if("Partial".equalsIgnoreCase(dataCondition.get(colIndex).getMaskingType())){
							 	String firstPattern=dataCondition.get(colIndex).getMaskingFirstPartial();
								String lastPattern=dataCondition.get(colIndex).getMaskingLastPartial();
								cellValue=maskingPattern(firstPattern,lastPattern,cellValue);
						}else{
							ch="";
							for (int ct=0;ct<dataLength;ct++){
								ch =ch+dataCondition.get(colIndex).getMaskingChar();
							}
							cellValue=ch.trim();
						}
						cellValue = cellValue.trim();
					}
					
					if("TOT".equalsIgnoreCase(rowType)){
						if(ValidationUtil.isValid(vObjForDisplay.getStyleForData())){
							vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData().replaceAll("text-align:left;", ""));
							vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData().replaceAll("text-align:right;", ""));
							vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData().replaceAll("text-align:center", ""));
						}
						String dimension = dataCondition.get(colIndex).getColAttributeType();
						String align="text-align:left";
					    if(ValidationUtil.isValid(indexCol)){
							 if(isNumeric(cellValue)){
							     align = "text-align:right;";
						     }else{
						    	 align = "text-align:left;";
						     }
				        }
						if("M".equalsIgnoreCase(dimension) || "N".equalsIgnoreCase(dimension)){
				            align = "text-align:right;";
						}
						vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData()+align+";");
					}
					
					String dateColumnFormat ="";
					String dateColumnConvert ="";
					String dimension = dataCondition.get(colIndex).getColAttributeType();//Dimension/Measure/Identifier
					String colType = dataCondition.get(colIndex).getColType();//Text/Date/Number/Count
					String colFormat = dataCondition.get(colIndex).getColFormat();//Date/Number/Count
					if(!ValidationUtil.isValid(colType)){
						if("T".equalsIgnoreCase(dimension) || "D".equalsIgnoreCase(dimension)){
							colType="T";
							colFormat="-1";
						}else if("M".equalsIgnoreCase(dimension) || "N".equalsIgnoreCase(dimension)){
							colType="N";
							colFormat="1";
						}
					}
					
					if("S".equalsIgnoreCase(breakStatus)){
			 			int rowDataCount =multiDataArr.length;
						if(!ValidationUtil.isValid(maxRecordStyleCount)){
							maxRecordStyleCount ="5000";
						}
						if(rowDataCount > Integer.parseInt(maxRecordStyleCount)){
							isStylechange=false;
							
							/************For Font Alignment************/
							if(ValidationUtil.isValid(vObjForDisplay.getStyleForData()) && vObjForDisplay.getStyleForData() != null) {
								vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData().replaceAll("text-align:undefined;", ""));
							}
							if("M".equalsIgnoreCase(dimension) || "N".equalsIgnoreCase(dimension)){
								vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData()+"text-align:right;");
							}else{
								vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData()+"text-align:left;");
							}
							String align ="left";
							if(vObjForDisplay.getStyleForData() != null && vObjForDisplay.getStyleForData().contains("text-align:") ){
								align =CommonUtils.getDataBased(vObjForDisplay.getStyleForData(), "text-align:",11);
							}
							if("right".equalsIgnoreCase(align)) {
								XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleRight,dimension,colType,colFormat,workbook2);
								cell.setCellStyle(csHeaderCaptionColTop1);
							}else if("center".equalsIgnoreCase(align)) {
								XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleCenter,dimension,colType,colFormat,workbook2);
								cell.setCellStyle(csHeaderCaptionColTop1);
							}else{
								XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleLeft,dimension,colType,colFormat,workbook2);
								cell.setCellStyle(csHeaderCaptionColTop1);
							}

						}else{
							/************For Background Color************/
							boolean colorvalueChanges=false;
							XSSFColor color = new XSSFColor();
							if(vObjForDisplay.getStyleForData() != null && vObjForDisplay.getStyleForData().contains("background-color:") ){
								color = new XSSFColor(CommonUtils.hex2Rgb(CommonUtils.getcolorCode(vObjForDisplay.getStyleForData())));
				 				if(!color.getARGBHex().equals("FFFFFFFF")){
									colorvalueChanges =true;
									isStylechange =true;
								}
							}
							/************For Text Color************/
							XSSFColor txtcolor = new XSSFColor();
							boolean txtColorvalueChanges=false;
							if(vObjForDisplay.getStyleForData() != null && vObjForDisplay.getStyleForData().contains(";color:") ){
								String tmpString =vObjForDisplay.getStyleForData().substring(vObjForDisplay.getStyleForData().indexOf(";color:")+7);
								tmpString = tmpString.substring(0, tmpString.indexOf(";"));
								txtcolor = new XSSFColor(CommonUtils.hex2Rgb(tmpString));
								if(!tmpString.equals("#000000")) {
									txtColorvalueChanges =true;
									isStylechange =true;
								}
								if(tmpString.equals("#FFFFFF")) {
									txtcolor = new XSSFColor(CommonUtils.hex2Rgb("#000000"));	
								}
				 				
							}
							/************For Font Family************/
							boolean fontFamilyChanges=false;
							String fontName="Verdana";
							if(vObjForDisplay.getStyleForData() != null && vObjForDisplay.getStyleForData().contains("font-family:") ){
								fontName =CommonUtils.getDataBased(vObjForDisplay.getStyleForData(), "font-family:",12);
								if(!defStyleLeft.getFont().getFontName().equalsIgnoreCase(fontName)){
									fontFamilyChanges =true;
									isStylechange =true;
								}
							}
							/************For Font Weight************/
							boolean fontvalueChanges=false;
							if(vObjForDisplay.getStyleForData() != null && vObjForDisplay.getStyleForData().contains("font-weight:") ){
								String weight =CommonUtils.getDataBased(vObjForDisplay.getStyleForData(), "font-style:",11);
								if("Bold".equalsIgnoreCase(weight.trim()) || "TOT".equalsIgnoreCase(rowType)) {
									isStylechange =true;
									fontvalueChanges=true;
									
								}
							}
							/************For Font Height************/
							boolean fontHeightChanges=false;
							String siz ="10";
							if(vObjForDisplay.getStyleForData() != null && vObjForDisplay.getStyleForData().contains("font-size:") ){
								siz =CommonUtils.getDataBased(vObjForDisplay.getStyleForData(), "font-size:",10);
								siz=siz.replaceAll("px", "");
								if(!"10".equalsIgnoreCase(siz)) {
									isStylechange =true;
									fontHeightChanges=true;
								}
							}
							/************For Font Alignment************/
							boolean fontalignmentChanges=false;
							if(ValidationUtil.isValid(vObjForDisplay.getStyleForData()) && vObjForDisplay.getStyleForData() != null) {
								vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData().replaceAll("text-align:undefined;", ""));
							}
							if("M".equalsIgnoreCase(dimension)){
								vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData()+"text-align:right;");
							}else{
								vObjForDisplay.setStyleForData(vObjForDisplay.getStyleForData()+"text-align:left;");
							}
							String align ="left";
							if(vObjForDisplay.getStyleForData() != null && vObjForDisplay.getStyleForData().contains("text-align:") ){
								align =CommonUtils.getDataBased(vObjForDisplay.getStyleForData(), "text-align:",11);
								if(!"left".equalsIgnoreCase(align)){
									fontalignmentChanges =true;
									isStylechange =true;
								}
							}
							
							if(isStylechange==true){
								if(colorvalueChanges ==false && fontvalueChanges==false && 
										fontFamilyChanges==false && fontHeightChanges==false
										&& txtColorvalueChanges==false && fontalignmentChanges==true){
									XSSFCellStyle defStyleNewA=ExcelExportUtil.getDefaultStyleLeft(workbook2);
									if("right".equalsIgnoreCase(align)) {
										defStyleNewA.setAlignment(CellStyle.ALIGN_RIGHT);
									}else if("center".equalsIgnoreCase(align)) {
										defStyleNewA.setAlignment(CellStyle.ALIGN_CENTER);
									}
									if(!"M".equalsIgnoreCase(dimension) && colType.equalsIgnoreCase("D")){
										XSSFCellStyle csHeaderCaptionColTop3 =createCellDataFormatList(cell,cellValue,defStyleDate,dimension,colType,colFormat,workbook2);
										cell.setCellStyle(csHeaderCaptionColTop3);
									}else{
										XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleNewA,dimension,colType,colFormat,workbook2);
										cell.setCellStyle(csHeaderCaptionColTop1);
									}
								}else{
									XSSFCellStyle defStyleNew=ExcelExportUtil.getDefaultStyleLeft(workbook2);

									if(colorvalueChanges ==true){
										defStyleNew.setFillForegroundColor(color);
									}
									if(fontvalueChanges==true){
										defStyleNew.getFont().setBold(true);
										defStyleNew.getFont().setBoldweight(Font.BOLDWEIGHT_BOLD);
									}
									if(fontFamilyChanges==true){
										defStyleNew.getFont().setFontName(fontName);
									}
									if(fontHeightChanges==true){
										defStyleNew.getFont().setFontHeightInPoints((short)new Short(siz));
									}
									if(txtColorvalueChanges==true){
										defStyleNew.getFont().setColor(txtcolor);
									}
									if(fontalignmentChanges==true){
										if("right".equalsIgnoreCase(align)) {
											defStyleNew.setAlignment(CellStyle.ALIGN_RIGHT);
										}else if("center".equalsIgnoreCase(align)) {
											defStyleNew.setAlignment(CellStyle.ALIGN_CENTER);
										}
									}
									if(!"M".equalsIgnoreCase(dimension) && colType.equalsIgnoreCase("D")){
										XSSFCellStyle csHeaderCaptionColTop3 =createCellDataFormatList(cell,cellValue,defStyleNew,dimension,colType,colFormat,workbook2);
										cell.setCellStyle(csHeaderCaptionColTop3);
									}else{
										XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleNew,dimension,colType,colFormat,workbook2);
										cell.setCellStyle(csHeaderCaptionColTop1);
									}
								}
							}else{
								if(!"M".equalsIgnoreCase(dimension) && colType.equalsIgnoreCase("D")){
									XSSFCellStyle csHeaderCaptionColTop3 =createCellDataFormatList(cell,cellValue,defStyleDate,dimension,colType,colFormat,workbook2);
									cell.setCellStyle(csHeaderCaptionColTop3);
								}else{
									XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormatList(cell,cellValue,defStyleLeft,dimension,colType,colFormat,workbook2);
									cell.setCellStyle(csHeaderCaptionColTop1);
								}
							}
						}
						try {
							columnWidths.put(column,(int)getColumnWidth(cell, defStyleLeft.getFont(), true, columnWidths.get(column)));
						}catch(Exception e){
				   			logger.error("Error generating column excel:"+colIndex+"--"+row.getRowNum());
							return retVal=1;
				   		}
						column++;
					}
					index++;}
 			}
		} catch(Exception e){
			e.printStackTrace();
   			logger.error("Error generating ttttcolumn excel:"+row.getRowNum());
			return retVal=1;
   		}
		return retVal;
	}
	
	public static void createErrorPrompts(ReportsWriterVb reportWriterVb, SXSSFSheet sheettemp, SXSSFWorkbook workbooktemp, String assetFolderUrl,
			Map<Integer, XSSFCellStyle> styls) throws Exception{
		InputStream inputStream = new FileInputStream(assetFolderUrl+"/error.PNG");
		//Get the contents of an InputStream as a byte[].
		byte[] bytes = IOUtils.toByteArray(inputStream);
		//Adds a picture to the workbook
		int pictureIdx = workbooktemp.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
		//close the input stream
		inputStream.close();
		//Returns an object that handles instantiating concrete classes
		CreationHelper helper = workbooktemp.getCreationHelper();
		//Creates the top-level drawing patriarch.
		Drawing drawing = sheettemp.createDrawingPatriarch();
		
		//Create an anchor that is attached to the worksheet
		ClientAnchor anchor = helper.createClientAnchor();
		
		//create an anchor with upper left cell _and_ bottom right cell
		anchor.setCol1(reportWriterVb.getCol1()); //Column B
		anchor.setRow1(reportWriterVb.getRow1()); //Row 3
		anchor.setCol2(reportWriterVb.getCol2()); //Column C
		anchor.setRow2(reportWriterVb.getRow2()); //Row 4 
		//Creates a picture
		Picture pict = drawing.createPicture(anchor, pictureIdx);
	}
	
	public static XSSFCellStyle generateRowHeaderstyle(SXSSFWorkbook workBooktemp2, String titleColor) {
		Font fontHeader = createFont(workBooktemp2, IndexedColors.MAROON.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		//byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
		//XSSFColor rowClr = new XSSFColor(greenClr);
		if(ValidationUtil.isValid(titleColor)){
			//rowClr = new XSSFColor(CommonUtils.hex2Rgb(titleColor));
		}
		XSSFCellStyle style = (XSSFCellStyle)workBooktemp2.createCellStyle();
	    style.setAlignment(CellStyle.ALIGN_LEFT);
	    style.setFont(fontHeader);
		return style;
	}
	
	public static XSSFCellStyle createCellDataFormat(Cell cell,String cellValue,XSSFCellStyle csHeaderCaptionColTop,String dimension){
		String actualCellValue=cellValue;
		 try {
			 if("M".equalsIgnoreCase(dimension)){
				 cellValue = cellValue.replaceAll(",", "");
					if(ValidationUtil.isNumericDecimal(cellValue)){
						if(cellValue.indexOf(".")>=0){	
							cell.setCellValue(Double.valueOf(cellValue));
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							String formatString= BuiltinFormats.getBuiltinFormat(4);
							csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
							cell.setCellStyle(csHeaderCaptionColTop);	
						}
						else{							
							cell.setCellValue(Long.parseLong(cellValue));
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							String formatString= BuiltinFormats.getBuiltinFormat(1);
							csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
							cell.setCellStyle(csHeaderCaptionColTop);
							}
					}else {
						if(cellValue.indexOf(".")>=0){
							cell.setCellValue(cellValue);
							String formatString= BuiltinFormats.getBuiltinFormat(4);
							csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
							cell.setCellStyle(csHeaderCaptionColTop);
						}else{
							cell.setCellValue(cellValue);
							String formatString= BuiltinFormats.getBuiltinFormat(0);
							csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
							cell.setCellStyle(csHeaderCaptionColTop);					
						}	
					}
			 }else{
				cell.setCellValue(cellValue);
				String formatString= BuiltinFormats.getBuiltinFormat(0);
				csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
				cell.setCellStyle(csHeaderCaptionColTop);
			 }
		}catch (NumberFormatException nfe) {
	     	if(cellValue.indexOf(".")>=0){
				cell.setCellValue(actualCellValue);
				String formatString= BuiltinFormats.getBuiltinFormat(4);
				csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
				cell.setCellStyle(csHeaderCaptionColTop);
			}else{
				cell.setCellValue(actualCellValue);
				String formatString= BuiltinFormats.getBuiltinFormat(0);
				csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
				cell.setCellStyle(csHeaderCaptionColTop);					
			}
	    }
		return csHeaderCaptionColTop;
	}
	
	public static XSSFCellStyle generateRowHeaderstyleSingleton(Workbook workBooktemp2, String titleColor) {
		Font fontHeader = createFont(workBooktemp2, IndexedColors.MAROON.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		//byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
		//XSSFColor rowClr = new XSSFColor(greenClr);
		if(ValidationUtil.isValid(titleColor)){
			//rowClr = new XSSFColor(CommonUtils.hex2Rgb(titleColor));
		}
		XSSFCellStyle style = (XSSFCellStyle)workBooktemp2.createCellStyle();
	    style.setAlignment(CellStyle.ALIGN_LEFT);
	    style.setFont(fontHeader);
		return style;
	}
	public static XSSFCellStyle generateNewHeaderstyle(Workbook workBook,String text) {
		Font fontHeader =null;
		if(ValidationUtil.isValid(text)){
		 fontHeader = createFont(workBook, IndexedColors.BLACK.index, Font.BOLDWEIGHT_NORMAL, "Verdana", 10);
		}
		else{
		 fontHeader = createFont(workBook, IndexedColors.BLACK.index, Font.BOLDWEIGHT_BOLD, "Verdana", 10);
		}
		byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
		XSSFColor creemXClor = new XSSFColor(creemClr);
		XSSFCellStyle csHeaderCaptionCol = createStyle(workBook, creemXClor, CellStyle.ALIGN_CENTER, fontHeader, null, CellStyle.BORDER_MEDIUM , null); //For Multi headers reports
		return csHeaderCaptionCol;
	}
	private static void drawImageOnExcelSheet(Sheet sheet, int row, int col, 
	  int left/*in px*/, int top/*in pt*/, int width/*in px*/, int height/*in pt*/, int pictureIdx,String type) throws Exception {
	  CreationHelper helper = sheet.getWorkbook().getCreationHelper();
	  Drawing drawing = sheet.createDrawingPatriarch();

	  ClientAnchor anchor = helper.createClientAnchor();
	  anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
	  anchor.setCol1(col); //first anchor determines upper left position
	  anchor.setRow1(row);
	  anchor.setDx1(Units.toEMU(left)); //dx = left in px
	  anchor.setDy1(Units.toEMU(top)); //dy = top in pt

	  anchor.setCol2(col); //second anchor determines bottom right position
	  anchor.setRow2(row); 
	  anchor.setDx2(Units.toEMU(left + width)); //dx = left + wanted width in px
	  anchor.setDy2(Units.toEMU(top + height)); //dy= top + wanted height in pt

	  XSSFPicture picture=(XSSFPicture) drawing.createPicture(anchor, pictureIdx);
	  if(type==""){
		  picture.getPreferredSize(1);
	  }
	}
	public static int createPromptsHeadersDash(ReportsWriterVb reportWriterVb, List<PromptIdsVb>prompts, Sheet sheet,
			 Workbook workBook, String assetFolderUrl, Map<Integer, XSSFCellStyle> styles, int headerCnt,String reportType) throws Exception{
		int intRow = 0;
		Row row = null;
		Cell cell = null;
		try{
	    	int left;
			int top;
			intRow++;
			int loopCount = 6;
			/****** Background Color in First Row *********/
			row = sheet.createRow(0);
			XSSFCellStyle csNewTitleCaption = generateNewHeaderstyle(workBook, "");
			csNewTitleCaption.setBorderRight(BorderStyle.NONE);
			for (int j = 0; j < loopCount + 1; j++) {
				cell = row.createCell(j);
				csNewTitleCaption.setBorderTop(BorderStyle.NONE);
				csNewTitleCaption.setBorderBottom(BorderStyle.THIN);
				cell.setCellStyle(csNewTitleCaption);
			}
			sheet.addMergedRegion(new CellRangeAddress(0,0,0,loopCount));
			/****** Background Color in First Row --ENDS *********/
			/****** IMAGE FITTING*********/
			if(reportType=="D"){
				sheet.setColumnWidth((short) 0, (short)(900));
				left = 0; // 20px
				top = 2; // 20pt
			}else{
				 left = 5; // 20px
				 top = 2; // 20pt
				 sheet.setColumnWidth((short) 6, (short) 2000);
				 sheet.setColumnWidth((short) 0, (short) 2500);
			}
			row.setHeight((short) (20 * 20)); // 100pt height * 20 = twips(twentieth of an inch point)
			/****** IMAGE FITTING -ENDS *********/
			/****** 1st IMAGE *********/
			InputStream is = new FileInputStream(assetFolderUrl + "/Vision_Excel.PNG");
			byte[] bytes = IOUtils.toByteArray(is);
			int pictureIdx = workBook.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			is.close();
			int width = Math.round(sheet.getColumnWidth(0) - left - left); // width	 in px
			int height =Math.round(row.getHeightInPoints()- top -top/* pt */); // height in pt
			if(reportType=="D"){
			 drawImageOnExcelSheet(sheet, 0, 1, left, top, width, height, pictureIdx,"D");
			}else{
				drawImageOnExcelSheet(sheet, 0, 0, left, top, width, height, pictureIdx,"");
			}
			/****** 1st IMAGE -ENDS *********/
			/****** 2nd IMAGE *********/
			InputStream is1 = new FileInputStream(assetFolderUrl + "/Sunoida_Excel.PNG");
			byte[] bytes1 = IOUtils.toByteArray(is1);
			int pictureIdx1 = workBook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
			is1.close();
			int width1 = Math.round(sheet.getColumnWidth(6) - left - left); // width	 in px
			int height1 = Math.round(row.getHeightInPoints()- top -top/* pt */); // height in pt
			drawImageOnExcelSheet(sheet, 0, 6, left, top, width1, height1, pictureIdx1,"D");
			/****** 2nd IMAGE -ENDS *********/
			/****** getReportTitle *******/
			// intRow++;
			row = sheet.createRow(intRow);
			for (int j = 0; j < loopCount + 1; j++) {
				cell = row.createCell(j);
				cell.setCellValue(reportWriterVb.getReportTitle());
				csNewTitleCaption.getFont().setFontHeight(10);
				csNewTitleCaption.setBorderTop(BorderStyle.THIN);
				csNewTitleCaption.setBorderBottom(BorderStyle.THIN);
				cell.setCellStyle(csNewTitleCaption);
			}
			sheet.addMergedRegion(new CellRangeAddress(intRow, intRow, 0, loopCount));
			intRow++;
			/****** getReportTitle -ENDS *******/
			/****** 2 Merged Cell *********/
			row = sheet.createRow(intRow);
			for (int j = 0; j < loopCount + 1; j++) {
				cell = row.createCell(j);
				csNewTitleCaption.setBorderTop(BorderStyle.THIN);
				csNewTitleCaption.setBorderBottom(BorderStyle.THIN);
				cell.setCellStyle(csNewTitleCaption);
			}
			sheet.addMergedRegion(new CellRangeAddress(intRow, intRow, 0, loopCount)); //(intRow, intRow + 1, 0, loopCount));
			intRow++;
			/****** 2 Merged Cell -ENDS *********/
			/****** Border with cellValue with background *********/
			//intRow = intRow + 1;
			XSSFCellStyle csNewTitleCaption1 = generateNewHeaderstyle(workBook, "fontnormal");
			csNewTitleCaption1.setBorderRight(BorderStyle.NONE);
			row = sheet.createRow(intRow);
			SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy - hh:mm:ss a");
			String text = reportWriterVb.getMakerName() + "                " + dateFormat.format(new Date());
			for (int j = 0; j < loopCount + 1; j++) {
				cell = row.createCell(j);
				cell.setCellValue(text);
				csNewTitleCaption1.setBorderTop(BorderStyle.THIN);
				csNewTitleCaption1.setBorderBottom(BorderStyle.THIN);
				XSSFFont font= (XSSFFont) workBook.createFont();
    		    font.setBold(false);
			    cell.setCellStyle(csNewTitleCaption1);
			}
			sheet.addMergedRegion(new CellRangeAddress(intRow, intRow, 0, loopCount));
			/****** Border with cellValue with background -ENDS *********/
	    }catch (FileNotFoundException e) {
	    	e.printStackTrace();
		}
	    catch (IOException e) {
			e.printStackTrace();
	    }
	    return intRow;
	}
	public static int createPromptsHeaders(ReportsWriterVb reportWriterVb, List<PromptIdsVb> prompts, Sheet sheet,
			 Workbook workBook, String assetFolderUrl, Map<Integer, XSSFCellStyle> styles, int headerCnt,String reportType) throws Exception{
		int intRow = 0;
		Row row = null;
		Cell cell = null;
		try{
	    	int left;
			int top;int top1 = 0;
			//intRow++;
			int loopCount = 6;
			/****** Background Color in First Row *********/
			XSSFCellStyle csNewTitleCaption = generateNewHeaderstyle(workBook, "");
			csNewTitleCaption.setBorderTop(BorderStyle.NONE);
			csNewTitleCaption.setBorderRight(BorderStyle.NONE);
			csNewTitleCaption.setBorderBottom(BorderStyle.NONE);
			csNewTitleCaption.setBorderLeft(BorderStyle.NONE);
			row = sheet.createRow(0);
			/****** Background Color in First Row --ENDS *********/
			/****** IMAGE FITTING*********/
			if(reportType=="D"){
				sheet.setColumnWidth((short) 0, (short)(900));
				left = 0; // 20px
				top = 2; // 20pt
			}else{
				 left = 5; // 20px
				 top = 5; // 20pt
			}
			row.setHeight((short) (20 * 20)); // 100pt height * 20 = twips(twentieth of an inch point)
			/****** IMAGE FITTING -ENDS *********/
			/****** 1st IMAGE *********/
			sheet.setColumnWidth(0, 6000);
			InputStream is = new FileInputStream(assetFolderUrl + "/Vision_Excel.PNG");
			byte[] bytes = IOUtils.toByteArray(is);
			int pictureIdx = workBook.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			is.close();
			int width = Math.round(sheet.getColumnWidth(0) - left - left); // width	 in px
			int height =Math.round(row.getHeightInPoints()- top -top/* pt */); // height in pt
			if(reportType=="D"){
				drawImageOnExcelSheet(sheet, 0, 1, left, top, 16, 16, pictureIdx,"D");
			}else{
				drawImageOnExcelSheet(sheet, 0, 0, left, top, 16, 16, pictureIdx,"");
			}
			/****** 1st IMAGE -ENDS *********/
			/****** 2nd IMAGE *********/
			sheet.setColumnWidth(loopCount, 4000);
			InputStream is1 = new FileInputStream(assetFolderUrl + "/Sunoida_Excel.PNG");
			byte[] bytes1 = IOUtils.toByteArray(is1);
			int pictureIdx1 = workBook.addPicture(bytes1, Workbook.PICTURE_TYPE_JPEG);
			is1.close();
			int width1 = Math.round(sheet.getColumnWidth(6) - left - left); // width	 in px
			int height1 = Math.round(row.getHeightInPoints()- top -top/* pt */); // height in pt
			drawImageOnExcelSheet(sheet, 0, 6, left, top, width1, height1, pictureIdx1,"");
			/****** 2nd IMAGE -ENDS *********/
			/****** getReportTitle *******/
			// intRow++;
			row = sheet.createRow(intRow);
			for (int j = 0; j < loopCount + 1; j++) {
				cell = row.createCell(j);
				cell.setCellValue(reportWriterVb.getReportTitle());
				csNewTitleCaption.getFont().setFontHeight(10);
				cell.setCellStyle(csNewTitleCaption);
			}
			sheet.addMergedRegion(new CellRangeAddress(intRow, intRow, 0, loopCount));
			intRow++;
			/****** getReportTitle -ENDS *******/
			/****** 2 Merged Cell *********/
			row = sheet.createRow(intRow);
			for (int j = 0; j < loopCount + 1; j++) {
				cell = row.createCell(j);
				cell.setCellStyle(csNewTitleCaption);
			}
			sheet.addMergedRegion(new CellRangeAddress(intRow, intRow, 0, loopCount)); //(intRow, intRow + 1, 0, loopCount));
			intRow++;
			/****** 2 Merged Cell -ENDS *********/
			/****** Border with cellValue with background *********/
			//intRow = intRow + 1;
			XSSFCellStyle csNewTitleCaption1 = generateNewHeaderstyle(workBook, "fontnormal");
			csNewTitleCaption1.setBorderTop(BorderStyle.NONE);
			csNewTitleCaption1.setBorderRight(BorderStyle.NONE);
			csNewTitleCaption1.setBorderBottom(BorderStyle.NONE);
			csNewTitleCaption1.setBorderLeft(BorderStyle.NONE);
			row = sheet.createRow(intRow);
			SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy - hh:mm:ss a");
			String text = reportWriterVb.getMakerName() + "                " + dateFormat.format(new Date());
			for (int j = 0; j < loopCount + 1; j++) {
				cell = row.createCell(j);
				cell.setCellValue(text);
				XSSFFont font= (XSSFFont) workBook.createFont();
				csNewTitleCaption1.getFont().setFontHeight(8);
   		    font.setBold(false);
			    cell.setCellStyle(csNewTitleCaption1);
			}
			sheet.addMergedRegion(new CellRangeAddress(intRow, intRow, 0, loopCount));
			/****** Border with cellValue with background -ENDS *********/
			
	    }catch (FileNotFoundException e) {
	    	e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
	    }
	    return intRow;
	}
	
	public static String maskingPattern(String firstPattern,String lastPattern,String data){
	 	int fLength=firstPattern.length();
		int lLength=lastPattern.length();
		int dLength=data.length();
		int patternLen=fLength+lLength;
		
		if(dLength !=patternLen && !(dLength>patternLen)){
			if(dLength==fLength){
				String fieldName = data.substring(fLength, data.length());
				data =firstPattern+fieldName;
			}else if(dLength<fLength){
				String fieldName = firstPattern.substring(0,dLength);
				data =fieldName;
			}else if(dLength>fLength){
				String fieldName = data.substring(fLength, data.length());
				data =firstPattern+fieldName;
			}
		}else{
			if(firstPattern!=""){
				String fieldName = data.substring(fLength, data.length()-1);
				data =firstPattern+fieldName;
			}
			if(lastPattern!=""){
				String fieldName1 = data.substring(0, data.length()-lLength);
				data = fieldName1+lastPattern;
			}
		}
		return data;
	}
	
	public static int writeSingletonDataValuesList(VcReportGenerationVb vObjMain, ReportsWriterVb reportsWriterVb, SXSSFSheet sheet, List<String> colTyps,
			Map<Integer, XSSFCellStyle> styls, ArrayList<VcRGColumnMetadataVb> dataCondition, Object[][] multiDataArr,
			int rowNum, Map<Integer, Integer> columnWidths, List<ColumnHeadersVb> columnHeaders,XSSFWorkbook workbook2, XSSFCellStyle defStyle, ExceptionCode exceptionCode){
		Row row = null;
		Cell cell = null;
		String singleReqColor="";
		String singleReqDSize="";
		String singleReqMSize="";
		String singleReqPrefix="";
		String singleReqSuffix="";
		String singleReq="";
		try {
			if(exceptionCode.getOtherInfo() !=null){
				vObjMain =(VcReportGenerationVb)exceptionCode.getOtherInfo();
				if("S".equalsIgnoreCase(vObjMain.getReportType()) && exceptionCode.getRequest()!=null){
					singleReq = (String)exceptionCode.getRequest();
					String[] re = singleReq.split("@_@");
					singleReqDSize = ValidationUtil.isValid(re[0])?re[0]:"";
					singleReqMSize = ValidationUtil.isValid(re[1])?re[2]:"";
					singleReqColor = ValidationUtil.isValid(re[2])?re[1]:"";
					singleReqPrefix = ValidationUtil.isValid(re[3])?re[3]:"null";
					singleReqSuffix = ValidationUtil.isValid(re[4])?re[4]:"null";
				}
			}
			/************For Text Color************/
			XSSFColor txtcolor = new XSSFColor();
			if(ValidationUtil.isValid(singleReqColor)){
				singleReqColor ="#"+singleReqColor;
				txtcolor = new XSSFColor(CommonUtils.hex2Rgb(singleReqColor));
			}
			XSSFColor bgcolor = new XSSFColor();
			if(ValidationUtil.isValid(vObjMain.getTitleColor())){
				if(!vObjMain.getTitleColor().contains("#")){
					vObjMain.setTitleColor("#"+vObjMain.getTitleColor());
				}
				bgcolor = new XSSFColor(CommonUtils.hex2Rgb(vObjMain.getTitleColor()));
			}
			for(int rowIndex=0; rowIndex< multiDataArr.length; rowIndex++) {
				VcReportGenDataDisplayVb dimension = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][0];
				VcReportGenDataDisplayVb measure = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][1];
				
				if(singleReqPrefix==null || "null".equalsIgnoreCase(singleReqPrefix)){
					singleReqPrefix ="";
				}
				if(singleReqSuffix==null || "null".equalsIgnoreCase(singleReqSuffix)){
					singleReqSuffix ="";
				}
				String measureData=measure.getDataToDisplay();
				measureData=singleReqPrefix+""+measure.getDataToDisplay()+""+singleReqSuffix;
				
				if(ValidationUtil.isValid(dimension) || ValidationUtil.isValid(measure)){
					row = sheet.createRow(rowNum);
					cell = row.createCell(0);
					cell.setCellValue(vObjMain.getSubReportTitle());
					XSSFCellStyle defStyleNew=ExcelExportUtil.getDefaultStyleLeft(workbook2);
					defStyleNew.setFillForegroundColor(bgcolor);
					defStyleNew.getFont().setColor(txtcolor);
					defStyleNew.getFont().setBold(true);
					defStyleNew.setAlignment(CellStyle.ALIGN_CENTER);
					defStyleNew.setBorderTop(CellStyle.BORDER_NONE);
					defStyleNew.setBorderLeft(CellStyle.BORDER_NONE);
					defStyleNew.setBorderRight(CellStyle.BORDER_NONE);
					defStyleNew.setBottomBorderColor((short) 9);
					defStyleNew.setBorderBottom(CellStyle.BORDER_THIN);
					cell.setCellStyle(defStyleNew);
					
					rowNum++;
					row = sheet.createRow(rowNum);
					sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum + 1, 0, 0));
					cell = row.createCell(0);
					
					cell.setCellValue(measureData);
					if(ValidationUtil.isValid(singleReqMSize) && singleReqMSize!=null){
						singleReqMSize=singleReqMSize.replaceAll("px", "");
						defStyle.getFont().setFontHeightInPoints((short)new Short(singleReqMSize));
					}
					if(!singleReqColor.equals("#000000")) {		
						defStyle.getFont().setColor(txtcolor);
					}
	 				if(!bgcolor.getARGBHex().equals("FF006599")){
						defStyle.setFillForegroundColor(bgcolor);
					}
					defStyle.setAlignment(CellStyle.ALIGN_CENTER);
					defStyle.setBorderBottom(CellStyle.BORDER_NONE);
					defStyle.setBorderRight(CellStyle.BORDER_NONE);
					String dataDimension = "";
					XSSFCellStyle csHeaderCaptionColTop1 =createCellDataFormat(cell,measure.getDataToDisplay(),defStyle,dataDimension);
					cell.setCellStyle(csHeaderCaptionColTop1);
					try {
						columnWidths.put(0,(int)getColumnWidth(cell, defStyle.getFont(), true, columnWidths.get(0)));
					}catch(Exception e){
			   			logger.error("Error generating measure column excel:"+0+"--"+row.getRowNum());
			   		}
					
					rowNum++;
					rowNum =rowNum+1;
					row = sheet.createRow(rowNum);
					sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum + 1, 0, 0));
					cell = row.createCell(0);
					cell.setCellValue(dimension.getDataToDisplay());
					if(ValidationUtil.isValid(singleReqDSize) && singleReqDSize!=null){
						singleReqDSize=singleReqDSize.replaceAll("px", "");
						defStyle.getFont().setFontHeightInPoints((short)new Short(singleReqDSize));
					}
					if(!singleReqColor.equals("#000000")) {		
						defStyle.getFont().setColor(txtcolor);
					}
	 				if(!bgcolor.getARGBHex().equals("FF006599")){
						defStyle.setFillForegroundColor(bgcolor);
					}
					defStyle.setBorderRight(CellStyle.BORDER_NONE);
	 				defStyle.setBorderTop(CellStyle.BORDER_NONE);
					XSSFCellStyle csHeaderCaptionColTop2 =createCellDataFormat(cell,dimension.getDataToDisplay(),defStyle,dataDimension);
					cell.setCellStyle(csHeaderCaptionColTop2);
					try {
						columnWidths.put(0,(int)getColumnWidth(cell, defStyle.getFont(), true, columnWidths.get(0)));
					}catch(Exception e){
			   			logger.error("Error generating dimension column excel:"+0+"--"+row.getRowNum());
			   		}
					rowNum++;
					rowNum =rowNum+1;
				  }
				}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rowNum;
	}
	
	public static int writeFreeTextDataValuesList(VcReportGenerationVb vObjMain, ReportsWriterVb reportsWriterVb, SXSSFSheet sheet, List<String> colTyps,
			Map<Integer, XSSFCellStyle> styls, ArrayList<VcRGColumnMetadataVb> dataCondition, Object[][] multiDataArr,
			int rowNum, Map<Integer, Integer> columnWidths, List<ColumnHeadersVb> columnHeaders,XSSFWorkbook workbook2, ExceptionCode exceptionCode){
		Row row = null;
		Cell cell = null;
		try {
			if(exceptionCode.getRequest()!=null){
				String textData =(String)exceptionCode.getRequest();
				String panVal="";
				String panSize="12";
				String panColor="800000";
				String freeTextPanelXMLData = textData.replaceAll("\n", "")
						.replaceAll("\r", "");
				Matcher colMatcher = Pattern.compile("\\<FreeTextPanelXML\\>(.*?)\\<\\/FreeTextPanelXML\\>", Pattern.DOTALL)
						.matcher("<FreeTextPanelXML>"+freeTextPanelXMLData+"</FreeTextPanelXML>");
				while (colMatcher.find()) {
					 String colData = colMatcher.group(1);
					 panVal = CommonUtils.getValueForXmlTag(colData, "panelVal");
					 panSize = CommonUtils.getValueForXmlTag(colData, "panelSize");
					 panColor = CommonUtils.getValueForXmlTag(colData, "panelColor");
				}
				String getData=panVal;
				if(!ValidationUtil.isValid(panVal)){
					VcReportGenDataDisplayVb data = (VcReportGenDataDisplayVb) multiDataArr[0][0];
					getData= data.getDataToDisplay();
				}
				if(ValidationUtil.isValid(getData)){
					row = sheet.createRow(rowNum);
					cell = row.createCell(0);
					cell.setCellValue(getData);
					
					XSSFColor txtcolor = new XSSFColor();
					txtcolor = new XSSFColor(CommonUtils.hex2Rgb("#"+panColor));
						
					Font defFont = createFont(workbook2,txtcolor.getIndexed() ,Font.BOLDWEIGHT_NORMAL, "Verdana", Integer.parseInt(panSize));
					XSSFCellStyle style = (XSSFCellStyle)workbook2.createCellStyle();
					String formatString= BuiltinFormats.getBuiltinFormat(0);
					style.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
				    style.setAlignment(CellStyle.ALIGN_LEFT);
				    style.setFont(defFont);
					cell.setCellStyle(style);
				}
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rowNum;
	}
	
	 public static void generateRowgapCount(int rowGapCount,int tmpY_Start,int tmpY_End,int tmpX_Start,int tmpX_End,Cell cell,XSSFSheet sheet,XSSFWorkbook workbook,XSSFColor bgcolor,XSSFColor txtcolor,String oddRowgap){
		 try{
		 	if("Top".equalsIgnoreCase(oddRowgap)){
	    		sheet.addMergedRegion(new CellRangeAddress(tmpY_Start,(tmpY_Start+rowGapCount-1),tmpX_Start,tmpX_End-1));
	    		cell = sheet.getRow(tmpY_Start).createCell(tmpX_Start);
	    	}else if("Middle".equalsIgnoreCase(oddRowgap)){
	    		sheet.addMergedRegion(new CellRangeAddress(tmpY_Start+1,(tmpY_Start+rowGapCount-1),tmpX_Start,tmpX_End-1));
	    		cell = sheet.getRow(tmpY_Start+1).createCell(tmpX_Start);
	    	}else if("Bottom".equalsIgnoreCase(oddRowgap)){
	    		sheet.addMergedRegion(new CellRangeAddress(tmpY_Start+1,(tmpY_Start+rowGapCount-1),tmpX_Start,tmpX_End-1));
	    		cell = sheet.getRow(tmpY_Start+1).createCell(tmpX_Start);
	    	}else if("Title".equalsIgnoreCase(oddRowgap)){
	    		sheet.addMergedRegion(new CellRangeAddress(tmpY_Start,(tmpY_Start+rowGapCount),tmpX_Start,tmpX_End-1));
	    		cell = sheet.getRow(tmpY_Start).createCell(tmpX_Start);
	    	}
			XSSFCellStyle defStyleTitle=getDefaultStyleLeft(workbook);
			defStyleTitle.setFillForegroundColor(bgcolor);
			defStyleTitle.getFont().setColor(txtcolor);
			defStyleTitle.setBorderRight(CellStyle.BORDER_NONE);
			defStyleTitle.setBorderTop(CellStyle.BORDER_NONE);
			defStyleTitle.setBorderBottom(CellStyle.BORDER_NONE);
			defStyleTitle.setBorderLeft(CellStyle.BORDER_NONE);
			cell.setCellStyle(defStyleTitle);
		 }catch (Exception e) {
			e.printStackTrace();
		 }
	  }
	 public static int writeMPRReportData(List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, SXSSFSheet sheet,
				int rowNum, int column, int headerCnt, Map<Integer, XSSFCellStyle>  styls, List<String> columnTypes, Map<Integer,Integer> columnWidths){
			Row row = null;
			Cell cell = null;
			for(ReportStgVb reportStgVb:reportsStgs){
				row = sheet.getRow(rowNum);
				if(row == null)
					row = sheet.createRow(rowNum);
				for(int loopCount =0; loopCount < reportWriterVb.getLabelColCount(); loopCount++){
					cell = row.createCell(column+loopCount);
					int index = 0;
					String colType= columnTypes.size() > loopCount && columnTypes.get(loopCount) != null ? columnTypes.get(loopCount) : "T";
					String type = "";
					if(loopCount <reportWriterVb.getCaptionLabelColCount())
						type = CAP_COL;
					else
						type = DATA_COL;
					
					if(CAP_COL.equalsIgnoreCase(type)){
						index = (loopCount+1);
						switch(getStyle(reportStgVb,rowNum, "T")){
							case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
							case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
							case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
							default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
						}
//						XSSFRichTextString string = new XSSFRichTextString(findValue(reportStgVb, type, index));
						String cellValue = ValidationUtil.replaceComma(findValue(reportStgVb, type, index));
						cell.setCellValue(cellValue);
						columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
					}else{
						index = ((loopCount+1) - reportWriterVb.getCaptionLabelColCount());
						if("N".equalsIgnoreCase(colType)){
							switch(getStyle(reportStgVb,rowNum, colType)){
							case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));break;
							case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));break;
							case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));break;

							case 5:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));break;
							case 6:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));break;
							case 7:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));break;
							case 8:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));break;
							default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
						}
						}else{
							switch(getStyle(reportStgVb,rowNum, "T")){
							case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
							case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
							case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
							default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
						}
						}
						/*String formatType = reportStgVb.getFormatType();
						if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCount == 0 || loopCount%2==0)){
							cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));
						}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
							cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));
						}else if("B".equalsIgnoreCase(formatType)){
							cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
						}else if(loopCount == 0 || loopCount%2==0){
							cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));
						}else{
							cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));
						}*/
						String cellValue = ValidationUtil.replaceComma(findValue(reportStgVb, type, index));
						if("N".equalsIgnoreCase(colType) && ValidationUtil.isValidId(cellValue)){
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(Long.parseLong(cellValue));
						}else if("N".equalsIgnoreCase(colType) && ValidationUtil.isNumericDecimal(cellValue)){
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(Double.valueOf(cellValue));
						}else {
							cell.setCellValue(cellValue);
						}
						columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
					}
				}
				rowNum++;
			}
			return rowNum;
		}
		public static int writeHeadersMprOtheHeader(ReportsWriterVb reportWriterVb, List<ColumnHeadersVb> columnHeaders,
				int rowNum, int columnNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, List<String> colTypes, Map<Integer,Integer> columnWidths){
			int colNum = columnNum; 
			Row row = null;
			Cell cell = null;

			//Plain Data to be displayed.
			row = sheet.getRow(rowNum);
			if(row == null)
				row = sheet.createRow(rowNum);
			//Add headers
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
				cell = row.createCell(colNum);
				cell.setCellValue(columnHeadersVb.getCaption());
				String type = (reportWriterVb.getLabelColCount() - (colNum+1)) >= 0 ? CAP_COL : DATA_COL;
				if(CAP_COL.equalsIgnoreCase(type)){
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL));
				}else{
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_DATA_COL));
				}
//				columnWidths.put(colNum,(int)getColumnWidth(cell, true, columnWidths.get(colNum)));
				colTypes.add(columnHeadersVb.getColType());
				++colNum;
			}
		
			return colNum;
		}
		public static int writeMPRMultiRowHeaders(ReportsWriterVb reportWriterVb, List<ColumnHeadersVb> columnHeaders,
				int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, List<String> colTypes, Map<Integer,Integer> columnWidths){
			Row row = null;
			Row row1 = null;
			Row row2 = null;
			Row row3 = null;
			Row row4 = null;
			Row row5 = null;
			Row row6 = null;
			Row row7 = null;
			Cell cell = null;
			int firstHeaderRowno = rowNum;
			for(int rowIndex = 1; rowIndex <= reportWriterVb.getLabelRowCount(); rowIndex++){
				if(rowIndex == 1){
					row1 = sheet.createRow(rowNum);
				}else if(rowIndex == 2){
					row2 = sheet.createRow(rowNum);
				}else if(rowIndex == 3){
					row3 = sheet.createRow(rowNum);
				}else if(rowIndex == 4){
					row4 = sheet.createRow(rowNum);
				}else if(rowIndex == 5){
					row5 = sheet.createRow(rowNum);
				}else if(rowIndex == 6){
					row6 = sheet.createRow(rowNum);
				}else if(rowIndex == 7){
					row7 = sheet.createRow(rowNum);
				}			
				for(int colIndex = 0; colIndex<reportWriterVb.getLabelColCount(); colIndex++){
					if(rowIndex == 1){
						cell = row1.createCell(colIndex);
					}else if(rowIndex == 2){
						cell = row2.createCell(colIndex);
					}else if(rowIndex == 3){
						cell = row3.createCell(colIndex);
					}else if(rowIndex == 4){
						cell = row4.createCell(colIndex);
					}else if(rowIndex == 5){
						cell = row5.createCell(colIndex);
					}else if(rowIndex == 6){
						cell = row6.createCell(colIndex);
					}else if(rowIndex == 7){
						cell = row7.createCell(colIndex);
					}
					cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				}
				rowNum++;
			}
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
				int rowStart = firstHeaderRowno+columnHeadersVb.getLabelRowNum()-1;
				int rowEnd = rowStart+(columnHeadersVb.getRowspan() != 0 ?columnHeadersVb.getRowspan()-1:0);
				int columnStart = columnHeadersVb.getLabelColNum()-1;
				
				int columnEnd = (columnHeadersVb.getColspan() != 0 ?columnHeadersVb.getColspan()-1:0);
				if(columnHeadersVb.getLabelRowNum() == 1){
					row = row1;
				}else if(columnHeadersVb.getLabelRowNum() == 2){
					row = row2;
				}else if(columnHeadersVb.getLabelRowNum() == 3){
					row = row3;
				}else if(columnHeadersVb.getLabelRowNum() == 4){
					row = row4;
				}else if(columnHeadersVb.getLabelRowNum() == 5){
					row = row5;
				}else if(columnHeadersVb.getLabelRowNum() == 6){
					row = row6;
				}else if(columnHeadersVb.getLabelRowNum() == 7){
					row = row7;
				}			
				cell = row.getCell(columnStart);
				if(columnHeadersVb.getColspan() != 0 || columnHeadersVb.getRowspan() != 0){
					int end = columnStart+columnEnd;
					sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, columnStart, end));
				}
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				cell.setCellValue(columnHeadersVb.getCaption());
				colTypes.add(columnHeadersVb.getColType());
				if(columnHeadersVb.getCaption().contains("<br/>")){
					columnHeadersVb.setCaption(columnHeadersVb.getCaption().replaceAll("<br/>","\n"));
					cell.setCellValue(columnHeadersVb.getCaption().replaceAll("_", " "));
			        cell.getCellStyle().setWrapText(true);
				}
				columnWidths.put(columnStart,(int)getColumnWidth(cell, true, columnWidths.get(columnStart)));
			}
			return rowNum;
		}

	public static XSSFCellStyle createCellDataFormatList(Cell cell,String cellValue,XSSFCellStyle csHeaderCaptionColTop,String dimension, String coltype,String colformat,XSSFWorkbook workbook2){
		 try {
			 if("M".equalsIgnoreCase(dimension)){
				if(coltype.equalsIgnoreCase("C")){	//count
					if(colformat.indexOf(",")>=0){  //count with comma
						DecimalFormat decimalFormatter = new DecimalFormat("###,###,###,##0");
				        double doubleValue = decimalFormatter.parse(cellValue).doubleValue();
				        DataFormat dataFormat = workbook2.createDataFormat();
				        csHeaderCaptionColTop.setDataFormat(dataFormat.getFormat("###,###,###,##0"));
				        cell.setCellValue(doubleValue);
				        cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellStyle(csHeaderCaptionColTop);
					}else{
						cell.setCellValue(cellValue);
						String formatString= BuiltinFormats.getBuiltinFormat(2);
						csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
						cell.setCellStyle(csHeaderCaptionColTop);
					}
				}else{ //Number
					String[] splitterData =colformat.split("\\.");
					 if(colformat.indexOf(".")==-1 && colformat.indexOf(",")==-1){//99999
						cell.setCellValue(cellValue);
						String formatString= BuiltinFormats.getBuiltinFormat(2);
						csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
						cell.setCellStyle(csHeaderCaptionColTop);
					 }else if(colformat.indexOf(".")==-1 && colformat.indexOf(",")!=-1){//99,999
						DecimalFormat decimalFormatter = new DecimalFormat("###,###,###,##0");
				        double doubleValue = decimalFormatter.parse(cellValue).doubleValue();
				        DataFormat dataFormat = workbook2.createDataFormat();
				        csHeaderCaptionColTop.setDataFormat(dataFormat.getFormat("###,###,###,##0"));
				        cell.setCellValue(doubleValue);
				        cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellStyle(csHeaderCaptionColTop);
					 }else if(colformat.indexOf(".")> 0 && splitterData[1].length()>2){//99,999.00000
					 	DecimalFormat decimalFormatter = new DecimalFormat("###,###,###,##0.00000");
				        double doubleValue = decimalFormatter.parse(cellValue).doubleValue();
				        DataFormat dataFormat = workbook2.createDataFormat();
				        csHeaderCaptionColTop.setDataFormat(dataFormat.getFormat("###,###,###,##0.00000"));
				        cell.setCellValue(doubleValue);
				        cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellStyle(csHeaderCaptionColTop);
					 }else{//99,999.00
					 	DecimalFormat decimalFormatter = new DecimalFormat("###,###,###,##0.00");
				        double doubleValue = decimalFormatter.parse(cellValue).doubleValue();
				        DataFormat dataFormat = workbook2.createDataFormat();
				        csHeaderCaptionColTop.setDataFormat(dataFormat.getFormat("###,###,###,##0.00"));
				        cell.setCellValue(doubleValue);
				        cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellStyle(csHeaderCaptionColTop);
					 }
				}
			 }else{
				 if(coltype.equalsIgnoreCase("D")){//Date
					CreationHelper createHelper = workbook2.getCreationHelper();
					csHeaderCaptionColTop.setDataFormat(createHelper.createDataFormat().getFormat(colformat));
					cell.setCellValue(cellValue);
				    csHeaderCaptionColTop.setDataFormat((short)14);
					cell.setCellStyle(csHeaderCaptionColTop);
				 }else{
					cell.setCellValue(cellValue);
					String formatString= BuiltinFormats.getBuiltinFormat(0);
					csHeaderCaptionColTop.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));
					cell.setCellStyle(csHeaderCaptionColTop);
				 }
			 }
		}catch (NumberFormatException nfe) {
			logger.error("NumberFormat Exception : "+cellValue);
	   }catch (ParseException e) {
			logger.error("Parse Exception : "+cellValue);
		}catch (IndexOutOfBoundsException e) {
			logger.error("IndexOutOfBounds Exception : "+cellValue);
		}
		return csHeaderCaptionColTop;
	}

	public static int writeChartDataToExcelImage(Workbook workBook,SXSSFSheet sheet,Map<Integer, XSSFCellStyle> styles, String dataURI,int rowNum) throws Exception{
        Row row = null;
        Cell cell = null;
        int defaultRowNum =rowNum;
        for(int i=defaultRowNum;i<=defaultRowNum+10;i++){
        	 row = sheet.createRow(i);
        	 //sheet.setColumnWidth(0, 0);
        	 rowNum=i;
        }
        if(dataURI != null){
        	dataURI = dataURI.replaceFirst("data:image/png;base64,", "");
        }
        if(dataURI != null){
            int pictureIdx = workBook.addPicture(com.itextpdf.text.pdf.codec.Base64.decode(dataURI), Workbook.PICTURE_TYPE_PNG);
            Drawing drawing = sheet.createDrawingPatriarch();
            XSSFClientAnchor anchor = new XSSFClientAnchor(0,0,0,0,(short)0, 0, (short)getColumnNoForWidth(sheet,1), (short)4);
            anchor.setAnchorType(ClientAnchor.MOVE_AND_RESIZE);
            anchor.setCol1(0);
           // defaultRowNum++;
            anchor.setCol2(3);
            anchor.setRow1(defaultRowNum);
            anchor.setRow2(rowNum);
            Picture pict = drawing.createPicture(anchor, pictureIdx);
            Thread.sleep(1000);
			pict.resize(1);
		}
        return rowNum; 
	}
	
	public static int writeAlcoMultiRowHeaders(ReportsWriterVb reportWriterVb, List<ColumnHeadersVb> columnHeaders,
			int rowNum, SXSSFSheet sheet, Map<Integer, XSSFCellStyle>  styls, List<String> colTypes, Map<Integer,Integer> columnWidths){
		Row row = null;
		Row row1 = null;
		Row row2 = null;
		Row row3 = null;
		Row row4 = null;
		Row row5 = null;
		Row row6 = null;
		Row row7 = null;
		Cell cell = null;
		int firstHeaderRowno = rowNum;
		for(int rowIndex = 1; rowIndex <= reportWriterVb.getLabelRowCount(); rowIndex++){
			if(rowIndex == 1){
				row1 = sheet.createRow(rowNum);
			}else if(rowIndex == 2){
				row2 = sheet.createRow(rowNum);
			}else if(rowIndex == 3){
				row3 = sheet.createRow(rowNum);
			}else if(rowIndex == 4){
				row4 = sheet.createRow(rowNum);
			}else if(rowIndex == 5){
				row5 = sheet.createRow(rowNum);
			}else if(rowIndex == 6){
				row6 = sheet.createRow(rowNum);
			}else if(rowIndex == 7){
				row7 = sheet.createRow(rowNum);
			}			
			for(int colIndex = 0; colIndex<reportWriterVb.getLabelColCount(); colIndex++){
				if(rowIndex == 1){
					cell = row1.createCell(colIndex);
				}else if(rowIndex == 2){
					cell = row2.createCell(colIndex);
				}else if(rowIndex == 3){
					cell = row3.createCell(colIndex);
				}else if(rowIndex == 4){
					cell = row4.createCell(colIndex);
				}else if(rowIndex == 5){
					cell = row5.createCell(colIndex);
				}else if(rowIndex == 6){
					cell = row6.createCell(colIndex);
				}else if(rowIndex == 7){
					cell = row7.createCell(colIndex);
				}
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
			}
			rowNum++;
		}
		for(ColumnHeadersVb columnHeadersVb:columnHeaders){
			int rowStart = firstHeaderRowno+columnHeadersVb.getLabelRowNum()-1;
			int rowEnd = rowStart+(columnHeadersVb.getRowspan() != 0 ?columnHeadersVb.getRowspan()-1:0);
			int columnStart = columnHeadersVb.getLabelColNum()-1;
			
			int columnEnd = (columnHeadersVb.getColspan() != 0 ?columnHeadersVb.getColspan()-1:0);
			if(columnHeadersVb.getLabelRowNum() == 1){
				row = row1;
			}else if(columnHeadersVb.getLabelRowNum() == 2){
				row = row2;
			}else if(columnHeadersVb.getLabelRowNum() == 3){
				row = row3;
			}else if(columnHeadersVb.getLabelRowNum() == 4){
				row = row4;
			}else if(columnHeadersVb.getLabelRowNum() == 5){
				row = row5;
			}else if(columnHeadersVb.getLabelRowNum() == 6){
				row = row6;
			}else if(columnHeadersVb.getLabelRowNum() == 7){
				row = row7;
			}			
			cell = row.getCell(columnStart);
			if(columnHeadersVb.getColspan() != 0 || columnHeadersVb.getRowspan() != 0){
				int end = columnStart+columnEnd;
				sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, columnStart, end));
			}
			cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
			cell.setCellValue(columnHeadersVb.getCaption());
			if(columnHeadersVb.getColspan() ==0 || columnHeadersVb.getColSpanNum() ==0 ){
				colTypes.add(columnHeadersVb.getColType());
			}
			if(columnHeadersVb.getCaption().contains("<br/>")){
				columnHeadersVb.setCaption(columnHeadersVb.getCaption().replaceAll("<br/>","\n"));
				cell.setCellValue(columnHeadersVb.getCaption().replaceAll("_", " "));
		        cell.getCellStyle().setWrapText(true);
			}
			columnWidths.put(columnStart,(int)getColumnWidth(cell, true, columnWidths.get(columnStart)));
		}
		return rowNum;
	}
	public static int writeAlcoTemplateStgDataColord(List<RCReportFieldsVb> templateStgData,SXSSFSheet sheet,
			Map<Integer, XSSFCellStyle>  styls,
			SXSSFWorkbook workBook, String sheetName){
		int freezColumn = 0;
		int freezRow = 0;
		for(RCReportFieldsVb result:templateStgData){
			 /*int noOfsheets = workBook.getNumberOfSheets();
			 if(Integer.parseInt(result.getTabelId()) > (noOfsheets-1)){
				 workBook.createSheet(result.getTabelId());
			 }*/
			 sheet = (SXSSFSheet) workBook.getSheet(sheetName);
			 Row row = null;
			 int rowNUm = Integer.parseInt(result.getRowId())-1;
		     row = sheet.getRow(rowNUm);
		     if(row == null){
		    	 row = sheet.createRow(rowNUm);
		     }
		     Cell cell = row.getCell(Integer.parseInt(result.getColId()));
		     if(cell == null){
		    	cell = row.createCell(Integer.parseInt(result.getColId()));
		     }
		     if(cell == null || row == null){
				throw new RuntimeCustomException("Invalid Report data,Tab ID["+result.getTabelId()+"] Row Id["+Integer.parseInt(result.getRowId())+"], Col Id["+Integer.parseInt(result.getColId())+"] does not exists in template.");
			 }
		    if(( ValidationUtil.isValid(result.getRowSpanNum()) && result.getRowSpanNum() !=0) || (ValidationUtil.isValid(result.getColSpanNum()) && result.getColSpanNum() !=0) ){
				int rowStart = Integer.parseInt(result.getRowId())-1;
				int rowEnd = rowStart+(result.getRowSpanNum() != 0 ?result.getRowSpanNum()-1:0);
		    	int colId = Integer.parseInt(result.getColId());
		    	if(result.getRowSpanNum() !=0){
		    		sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colId, colId));
		    	}else{
		    		sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colId, result.getColSpanNum()));
		    	}
		    }
		    String value= result.getValue1();
		    if(ValidationUtil.isValid(value)){
		    	value = value.replaceAll(",", "");
		    }
			if(!ValidationUtil.isValid(value)){
				if(rowNUm % 2 ==0){
					cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));
				}else{
					cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
				}
			}else if("H".equalsIgnoreCase(result.getRowStyle())){
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				cell.setCellValue(value);
			}else if(("S".equalsIgnoreCase(result.getRowStyle()) || "G".equalsIgnoreCase(result.getRowStyle()) )&& !"N".equalsIgnoreCase(result.getColType())){
				cell.setCellStyle(styls.get(7));
				cell.setCellValue(value);
			}else if(("S".equalsIgnoreCase(result.getRowStyle()) || "G".equalsIgnoreCase(result.getRowStyle()))&& "N".equalsIgnoreCase(result.getColType())){
				cell.setCellStyle(styls.get(8));
				cell.setCellValue(Double.parseDouble(value));
			}else if("N".equalsIgnoreCase(result.getColType())){
				if("RED".equalsIgnoreCase(result.getBackgroundColor()))
					cell.setCellStyle(styls.get(DATA_IN_RED_COLOR));
				else if("GREEN".equalsIgnoreCase(result.getBackgroundColor()))
					cell.setCellStyle(styls.get(DATA_IN_GREEN_COLOR));
				else if("YELLOW".equalsIgnoreCase(result.getBackgroundColor()))
					cell.setCellStyle(styls.get(DATA_IN_YELLOW_COLOR));
				else
					cell.setCellStyle(styls.get(NUMBERS_DATA));
				cell.setCellValue(Double.parseDouble(value));
			}else if(!"N".equalsIgnoreCase(result.getColType()) && result.getRowSpanNum() != 0 ){
				cell.setCellStyle(styls.get(CATPTION_DATA_SPAN));
				cell.setCellValue(value);
			}else{
				cell.setCellStyle(styls.get(CATPTION_DATA));
				cell.setCellValue(value);
			}
			if("Y".equalsIgnoreCase(result.getForegroundColor())){
				freezRow = Integer.parseInt(result.getRowId());
				freezColumn = Integer.parseInt(result.getColId());
			}
		}
		return freezRow;
	}
	public static int writeAlcoTemplateStgData(List<RCReportFieldsVb> templateStgData,SXSSFSheet sheet,
			Map<Integer, XSSFCellStyle>  styls,
			SXSSFWorkbook workBook, String sheetName){
		int freezColumn = 0;
		int freezRow = 0;
		for(RCReportFieldsVb result:templateStgData){
			 /*int noOfsheets = workBook.getNumberOfSheets();
			 if(Integer.parseInt(result.getTabelId()) > (noOfsheets-1)){
				 workBook.createSheet(result.getTabelId());
			 }*/
			 sheet = (SXSSFSheet) workBook.getSheet(sheetName);
			 Row row = null;
			 int rowNUm = Integer.parseInt(result.getRowId())-1;
		     row = sheet.getRow(rowNUm);
		     if(row == null){
		    	 row = sheet.createRow(rowNUm);
		     }
		     Cell cell = row.getCell(Integer.parseInt(result.getColId()));
		     if(cell == null){
		    	cell = row.createCell(Integer.parseInt(result.getColId()));
		     }
		     if(cell == null || row == null){
				throw new RuntimeCustomException("Invalid Report data,Tab ID["+result.getTabelId()+"] Row Id["+Integer.parseInt(result.getRowId())+"], Col Id["+Integer.parseInt(result.getColId())+"] does not exists in template.");
			 }
		    if(( ValidationUtil.isValid(result.getRowSpanNum()) && result.getRowSpanNum() !=0) || (ValidationUtil.isValid(result.getColSpanNum()) && result.getColSpanNum() !=0) ){
				int rowStart = Integer.parseInt(result.getRowId())-1;
				int rowEnd = rowStart+(result.getRowSpanNum() != 0 ?result.getRowSpanNum()-1:0);
		    	int colId = Integer.parseInt(result.getColId());
		    	if(result.getRowSpanNum() !=0){
		    		sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colId, colId));
		    	}else{
		    		sheet.addMergedRegion(new CellRangeAddress(rowStart, rowEnd, colId, result.getColSpanNum()));
		    	}
		    }
		    String value= result.getValue1();
		    if(ValidationUtil.isValid(value)){
		    	value = value.replaceAll(",", "");
		    }
			if(!ValidationUtil.isValid(value)){
				if(rowNUm % 2 ==0){
					cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));
				}else{
					cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
				}
			}else if("H".equalsIgnoreCase(result.getRowStyle())){
				cell.setCellStyle(styls.get(CELL_STYLE_HEADER_CAP_COL_TOP));
				cell.setCellValue(value);
			}else if("N".equalsIgnoreCase(result.getColType())){
				if(rowNUm % 2 == 0)
					cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));
				else
					cell.setCellStyle(styls.get(20));
				cell.setCellValue(Double.parseDouble(value));
			}else{
				if(!ValidationUtil.isNumericDecimal(value)){
					if(rowNUm % 2 ==0){
						cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));
						cell.setCellValue(value);
					}else{
						cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
						cell.setCellValue(value);
					}
				}else{
					 if(rowNUm % 2 ==0){
						cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));
						cell.setCellValue(value);
					}else{
						cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
						cell.setCellValue(value);
					}
				}
			}
			if("Y".equalsIgnoreCase(result.getForegroundColor())){
				freezRow = Integer.parseInt(result.getRowId());
				freezColumn = Integer.parseInt(result.getColId());
			}
		}
		return freezRow;
	}
	public static int writeAlcoReportData(List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, SXSSFSheet sheet,
			int rowNum, int headerCnt, Map<Integer, XSSFCellStyle>  styls, List<String> columnTypes, Map<Integer,Integer> columnWidths,
			SXSSFWorkbook workBook, int reportId){
		Row row = null;
		Cell cell = null;
		for(ReportStgVb reportStgVb:reportsStgs){
			row = sheet.createRow(rowNum);
			for(int loopCount =0; loopCount < reportWriterVb.getLabelColCount(); loopCount++){
				cell = row.createCell(loopCount);
				int index = 0;
				String colType= columnTypes.size() > loopCount && columnTypes.get(loopCount) != null ? columnTypes.get(loopCount) : "T";
				String type = "";
				if(loopCount <reportWriterVb.getCaptionLabelColCount())
					type = CAP_COL;
				else
					type = DATA_COL;
				
				if(CAP_COL.equalsIgnoreCase(type)){
					index = (loopCount+1);
					switch(getStyle(reportStgVb,rowNum, "T")){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
					}
					XSSFRichTextString string = new XSSFRichTextString(findValue(reportStgVb, type, index));
					String actualCapValue ="";
					String actualSapanValue = "";
					String bgColor ="";
					int colspan = 0;
					if(string.toString().contains("$@!")){
						actualCapValue = string.toString().substring(0, string.toString().indexOf("$@!"));
						actualSapanValue = string.toString().substring(string.toString().indexOf("$@!")+3, string.toString().length());
						String spanArray [] =actualSapanValue.split(":");
						if("COL_SPAN".equalsIgnoreCase(spanArray[0])){
							colspan = Integer.parseInt(spanArray[1].trim());
							sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, loopCount, colspan-1));
						}
					}else{
						actualCapValue = string.toString();
					}
					
					if((ValidationUtil.isValid(actualCapValue) && actualCapValue.contains("&amp;"))){
						actualCapValue=actualCapValue.replaceAll("&amp;","&");
					} 
					cell.setCellValue(actualCapValue);
					columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
				}else{
					index = ((loopCount+1) - reportWriterVb.getCaptionLabelColCount());
					switch(getStyle(reportStgVb,rowNum, colType)){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));break;

						case 5:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));break;
						case 6:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));break;
						case 7:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));break;
						case 8:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));break;

						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
					}
					String cellValue = findValue(reportStgVb, type, index);//ValidationUtil.replaceComma(findValue(reportStgVb, type, index));
					String actualCapValue ="";
					String actualSapanValue = "";
					String bgColor ="";
					int colspan = 0;
					if(cellValue.toString().contains("$@!")){
						actualCapValue = cellValue.substring(0, cellValue.indexOf("$@!"));
						actualSapanValue = cellValue.substring(cellValue.indexOf("$@!")+3, cellValue.length());
						String spanArray [] =actualSapanValue.split(":");
						if("COL_SPAN".equalsIgnoreCase(spanArray[0])){
							colspan = Integer.parseInt(spanArray[1].trim());
							sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, loopCount, colspan-1));
						}else if("BG_COLOR".equalsIgnoreCase(spanArray[0])){
							bgColor = spanArray[1].trim().toUpperCase();
						}
					
					}else if(!ValidationUtil.isNumericDecimal(cellValue)){
						colType = "SPECIAL";
						actualCapValue = cellValue;
					}else{
						actualCapValue = cellValue;
					}
					String otherValue = "";
					String actualValue = "";
					if(ValidationUtil.isValid(actualCapValue) && (actualCapValue.contains(">") || actualCapValue.contains("<"))  ){
						if(actualCapValue.contains(">")){
							otherValue  = actualCapValue.substring(0, actualCapValue.indexOf(">")+1);
							actualValue= actualCapValue.substring(actualCapValue.indexOf(">")+1, actualCapValue.length());
							colType = "CH";
						}else{
							actualValue = actualCapValue.substring(0, actualCapValue.indexOf("<"));
							otherValue = actualCapValue.substring(actualCapValue.indexOf(">")+1, actualCapValue.length());
							colType = "CH";
						}
						cellValue = actualValue;
					}else{
						cellValue = actualCapValue;
					}
					if(ValidationUtil.isValid(cellValue)){
						if(cellValue.length()==1 && "-".equalsIgnoreCase(cellValue)){
							cellValue = "0";
						}
					}
//					cell.setCellValue(actualCapValue);
					if("C".equalsIgnoreCase(colType) && ValidationUtil.isValidId(cellValue)){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Long.parseLong(cellValue)+""+otherValue);
					}else if("N".equalsIgnoreCase(colType)){
							if(ValidationUtil.isValid(cellValue) && "negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(cellValue)))){
								CellStyle currencyCellStyle=workBook.createCellStyle();
								DataFormat format = workBook.createDataFormat();
								currencyCellStyle.setDataFormat(format.getFormat("#,##0.00;[Red](#,##0.00)"));
								cell.getCellStyle().setDataFormat(format.getFormat("#,##0.00;[Red](#,##0.00)"));
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
		//						cell.setCellStyle(currencyCellStyle);
								cell.setCellValue(Double.valueOf(cellValue));
							}else if(ValidationUtil.isNumericDecimal(cellValue)){
								/*cell.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell.setCellValue(Double.valueOf(cellValue));*/
								CellStyle currencyCellStyle=workBook.createCellStyle();
								DataFormat format = workBook.createDataFormat();
								currencyCellStyle.setDataFormat(format.getFormat("#,##0.00;[Red](#,##0.00)"));
								cell.getCellStyle().setDataFormat(format.getFormat("#,##0.00;[Red](#,##0.00)"));
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
		//						cell.setCellStyle(currencyCellStyle);
								cell.setCellValue(Double.valueOf(cellValue));
							}
							if(reportId == 5){
								if(ValidationUtil.isValid(cellValue) &&  "N".equalsIgnoreCase(colType)){
									if("RED".equalsIgnoreCase(bgColor))
										cell.setCellStyle(styls.get(21));
									else if("GREEN".equalsIgnoreCase(bgColor))
										cell.setCellStyle(styls.get(22));
									else if("YELLOW".equalsIgnoreCase(bgColor))
										cell.setCellStyle(styls.get(23));
									else
										cell.setCellStyle(styls.get(22));
									if(ValidationUtil.isValid(otherValue)){
										cell.setCellValue(Double.parseDouble(cellValue)+""+otherValue);
									}else{
										cell.setCellValue(Double.parseDouble(cellValue));
									}
								}
							}
					}else if("SPECIAL".equalsIgnoreCase(colType)){
						cell.setCellValue(cellValue);
					}else{
						if(actualCapValue.contains(">")){
							cell.setCellValue(otherValue+""+cellValue);
						}else {
							cell.setCellValue(cellValue+""+otherValue);
						}
					}
					columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
				}
			}
			rowNum++;
		}
		return rowNum;
	}
	public static int writeAlcoReportDataColord(List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, SXSSFSheet sheet,
			int rowNum, int headerCnt, Map<Integer, XSSFCellStyle>  styls, List<String> columnTypes, Map<Integer,Integer> columnWidths,
			SXSSFWorkbook workBook, int reportId){
		Row row = null;
		Cell cell = null;
		for(ReportStgVb reportStgVb:reportsStgs){
			row = sheet.createRow(rowNum);
			for(int loopCount =0; loopCount < reportWriterVb.getLabelColCount(); loopCount++){
				cell = row.createCell(loopCount);
				int index = 0;
				String colType= columnTypes.size() > loopCount && columnTypes.get(loopCount) != null ? columnTypes.get(loopCount) : "T";
				String type = "";
				if(loopCount <reportWriterVb.getCaptionLabelColCount())
					type = CAP_COL;
				else
					type = DATA_COL;
				
				if(CAP_COL.equalsIgnoreCase(type)){
					index = (loopCount+1);
					switch(getStyle(reportStgVb,rowNum, "T")){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
					}
					XSSFRichTextString string = new XSSFRichTextString(findValue(reportStgVb, type, index));
					String actualCapValue ="";
					String actualSapanValue = "";
					String bgColor ="";
					int colspan = 0;
					if(string.toString().contains("$@!")){
						actualCapValue = string.toString().substring(0, string.toString().indexOf("$@!"));
						actualSapanValue = string.toString().substring(string.toString().indexOf("$@!")+3, string.toString().length());
						String spanArray [] =actualSapanValue.split(":");
						if("COL_SPAN".equalsIgnoreCase(spanArray[0])){
							colspan = Integer.parseInt(spanArray[1].trim());
							sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, loopCount, colspan-1));
						}
					}else{
						actualCapValue = string.toString();
					}
					cell.setCellValue(actualCapValue);
					columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
				}else{
					index = ((loopCount+1) - reportWriterVb.getCaptionLabelColCount());
					switch(getStyle(reportStgVb,rowNum, colType)){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));break;

						case 5:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));break;
						case 6:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));break;
						case 7:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));break;
						case 8:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));break;

						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
					}
					String cellValue = ValidationUtil.replaceComma(findValue(reportStgVb, type, index));
					String actualCapValue ="";
					String actualSapanValue = "";
					String bgColor ="";
					int colspan = 0;
					if(cellValue.toString().contains("$@!")){
						actualCapValue = cellValue.substring(0, cellValue.indexOf("$@!"));
						actualSapanValue = cellValue.substring(cellValue.indexOf("$@!")+3, cellValue.length());
						String spanArray [] =actualSapanValue.split(":");
						if("COL_SPAN".equalsIgnoreCase(spanArray[0])){
							colspan = Integer.parseInt(spanArray[1].trim());
							sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, loopCount, colspan-1));
						}else if("BG_COLOR".equalsIgnoreCase(spanArray[0])){
							bgColor = spanArray[1].trim().toUpperCase();
						}
					
					}else if(!ValidationUtil.isNumericDecimal(cellValue)){
						colType = "SPECIAL";
						actualCapValue = cellValue;
					}else{
						actualCapValue = cellValue;
					}
					String otherValue = "";
					String actualValue = "";
					if(ValidationUtil.isValid(actualCapValue) && (actualCapValue.contains(">") || actualCapValue.contains("<"))  ){
						if(actualCapValue.contains(">")){
							otherValue  = actualCapValue.substring(0, actualCapValue.indexOf(">")+1);
							actualValue= actualCapValue.substring(actualCapValue.indexOf(">")+1, actualCapValue.length());
							colType = "CH";
						}else{
							actualValue = actualCapValue.substring(0, actualCapValue.indexOf("<"));
							otherValue = actualCapValue.substring(actualCapValue.indexOf(">")+1, actualCapValue.length());
							colType = "CH";
						}
						cellValue = actualValue;
					}else{
						cellValue = actualCapValue;
					}
//					cell.setCellValue(actualCapValue);
					if("C".equalsIgnoreCase(colType) && ValidationUtil.isValidId(cellValue)){
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Long.parseLong(cellValue)+""+otherValue);
					}else if("N".equalsIgnoreCase(colType)){
						if(ValidationUtil.isValid(cellValue) &&  "N".equalsIgnoreCase(colType)){
							if("RED".equalsIgnoreCase(bgColor))
								cell.setCellStyle(styls.get(21));
							else if("GREEN".equalsIgnoreCase(bgColor))
								cell.setCellStyle(styls.get(22));
							else if("YELLOW".equalsIgnoreCase(bgColor))
								cell.setCellStyle(styls.get(23));
							else
								cell.setCellStyle(styls.get(22));
							if(ValidationUtil.isValid(otherValue)){
								cell.setCellValue(Double.parseDouble(cellValue)+""+otherValue);
							}else{
								DataFormat format = workBook.createDataFormat();
								//"0.000%"
								cell.getCellStyle().setDataFormat(format.getFormat("#,#0.00%"));
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
		//						cell.setCellStyle(currencyCellStyle);
								cell.setCellValue((Double.valueOf(cellValue)/100));
/*								cell.setCellType(Cell.CELL_TYPE_STRING);
								cell.setCellValue(Double.parseDouble(cellValue)+"%");*/
							}
						}
					}else if("SPECIAL".equalsIgnoreCase(colType)){
						cell.setCellValue(cellValue);
					}else{
						if(actualCapValue.contains(">")){
							cell.setCellValue(otherValue+""+cellValue);
						}else {
							cell.setCellValue(cellValue+""+otherValue);
						}
					}
				}
			}
			rowNum++;
		}
		return rowNum;
	}
	public static String checkSignforNegative(double number){
		if(number <  0){
			return "negative";
		}else {
			return "positive";
		}
	}
	public static int writeListDataModify(Sheet sheet, List<String> colTyps, Map<Integer, XSSFCellStyle> styls, String xmlData, 
			int rowNum, Map<Integer,Integer> columnWidths, List<ColumnHeadersVb> columnHeaders){
		Row row = null;
		Cell cell = null;
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Using factory get an instance of document builder
			DocumentBuilder db = dbf.newDocumentBuilder();
			InputStream is = new ByteArrayInputStream(xmlData.getBytes(Charset.forName("UTF-8")));
			//parse using builder to get DOM representation of the XML file
			Document dom = db.parse(is);
			Element docEle = dom.getDocumentElement();
			NodeList nl = docEle.getElementsByTagName("tableRow");
			if(nl != null && nl.getLength() > 0) {
				for(int loopCnt = 0 ; loopCnt < nl.getLength();loopCnt++) {
					row = sheet.createRow(rowNum);
					//get the employee element
					Element el = (Element)nl.item(loopCnt);
					NodeList ncl  = el.getChildNodes();
					NodeList formatTypeNodes = el.getElementsByTagName("formatType");
					NodeList headerTextNodes = el.getElementsByTagName("headerText"); 

					String formatType = "";
					String headerText = "";
					if(headerTextNodes != null && headerTextNodes.item(0) != null)
						 headerText = headerTextNodes.item(0) == null || headerTextNodes.item(0).getFirstChild() == null? "":headerTextNodes.item(0).getFirstChild().getNodeValue();
					if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
						formatType = formatTypeNodes.item(0) == null || formatTypeNodes.item(0).getFirstChild() == null? "":formatTypeNodes.item(0).getFirstChild().getNodeValue();
				
				   if("HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){
						int colNum =0;
						//Plain Data to be displayed.
						for(ColumnHeadersVb columnHeadersVb:columnHeaders){
							cell = row.createCell(colNum);
							String caption = ""; 
							if(colNum == 0){
								caption = headerText == null ? " ": headerText;	
							}
							cell.setCellValue(caption.replaceAll("_", " "));
							cell.setCellStyle(styls.get(CELL_STYLE_MID_HEADER_CAP_COL));
							columnWidths.put(colNum,(int)getColumnWidth(cell, (styls.get(CELL_STYLE_MID_HEADER_CAP_COL)).getFont(), true, columnWidths.get(colNum)));
							++colNum;
						}
						rowNum = rowNum + 1;
						row = sheet.createRow(rowNum);
					}
				   
					if("H".equalsIgnoreCase(formatType) || "HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){
						writeHeadersForListData(sheet, columnHeaders, styls, rowNum, columnWidths);
					}
					
					for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
						cell = row.createCell(loopCount);
						Font font = null;
						Element el1= (Element)ncl.item(loopCount);
						if(el1 != null && "formatType".equalsIgnoreCase(el1.getNodeName())){
							continue; 
						}
						if(el1 != null && "headerText".equalsIgnoreCase(el1.getNodeName())){
							continue; 
						}
						if("N".equalsIgnoreCase(colTyps.get(loopCount))){
							String cellValue = el1 != null && el1.getFirstChild() != null? ValidationUtil.replaceComma(el1.getFirstChild().getNodeValue().trim()):"";
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT).getFont();
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL).getFont();
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT).getFont();
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
							}
							if(ValidationUtil.isNumericDecimal(cellValue)){
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell.setCellValue(Double.valueOf(cellValue));
							}else{
								cell.setCellValue(cellValue);
							}
						}else if("C".equalsIgnoreCase(colTyps.get(loopCount))){
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT).getFont();
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT).getFont();
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT).getFont();
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT).getFont();
							}
							String cellValue = el1 != null && el1.getFirstChild() != null? ValidationUtil.replaceComma(el1.getFirstChild().getNodeValue()):"";
							if(ValidationUtil.isValidId(cellValue)){
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell.setCellValue(Double.valueOf(cellValue));
							}else{
								cell.setCellValue(cellValue);
							}
						}else{
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT).getFont();
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));
								font = styls.get(CELL_STYLE_SUMMERY_CAP_COL).getFont();
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT).getFont();
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL).getFont();
							}
							String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
							cell.setCellValue(cellValue);
						}
						columnWidths.put(loopCount,(int)getColumnWidth(cell, font, true, columnWidths.get(loopCount)));
					}
					rowNum++;
				}
			}
			
		} catch (TransformerFactoryConfigurationError e) {
			e.printStackTrace();
		}catch(ParserConfigurationException pce) {
			pce.printStackTrace();
		}catch(SAXException se) {
			se.printStackTrace();
		}catch(IOException ioe) {
			ioe.printStackTrace();
		}
		return rowNum;
	}
	public static int writeReportData(List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, SXSSFSheet sheet,
			int rowNum, int headerCnt, Map<Integer, XSSFCellStyle>  styls, List<String> columnTypes, Map<Integer,Integer> columnWidths, Workbook workBook){
		Row row = null;
		Cell cell = null;
		for(ReportStgVb reportStgVb:reportsStgs){
			row = sheet.createRow(rowNum);
			for(int loopCount =0; loopCount < reportWriterVb.getLabelColCount(); loopCount++){
				cell = row.createCell(loopCount);
				int index = 0;
//				String type = (reportWriterVb.getLabelColCount() - (loopCount+1)) >= 0 ? CAP_COL : DATA_COL;
				String colType= columnTypes.size() > loopCount && columnTypes.get(loopCount) != null ? columnTypes.get(loopCount) : "T";
				String type = "";
				if(loopCount <reportWriterVb.getCaptionLabelColCount())
					type = CAP_COL;
				else
					type = DATA_COL;
				
				if(CAP_COL.equalsIgnoreCase(type)){
					index = (loopCount+1);
					switch(getStyle(reportStgVb,rowNum, "T")){
						case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
						case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
						case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
						default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
					}
					XSSFRichTextString string = new XSSFRichTextString(findValue(reportStgVb, type, index));
					cell.setCellValue(string);
					columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
				}else{
					index = ((loopCount+1) - reportWriterVb.getCaptionLabelColCount());
					XSSFCellStyle cellStyleApplide = null;
					int styleNo = getStyle(reportStgVb,rowNum, colType);
					switch(styleNo){
						case 1: cellStyleApplide= styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT);break;
						case 2: cellStyleApplide= styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT);break;
						case 3: cellStyleApplide= styls.get(CELL_STYLE_SUMMERY_DATA_COL);break;
	
						case 5: cellStyleApplide= styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT);break;
						case 6: cellStyleApplide= styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT);break;
						case 7: cellStyleApplide= styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT);break;
						case 8: cellStyleApplide= styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT);break;
	
						default: cellStyleApplide= styls.get(CELL_STYLE_DETAILS_DATA_COL);					
					}
					String cellValue = ValidationUtil.replaceComma(findValue(reportStgVb, type, index));
						   cellValue =cellValue.trim();
					String signCheck ="";
					if(ValidationUtil.isValid(cellValue)){
						if(cellValue.contains("-"))  
						     signCheck = "negative";
						else
							signCheck = "positive";
						if("negative".equalsIgnoreCase(signCheck)){
							cellStyleApplide = styls.get(CELL_STYLE_NEGATIVE_DATA_COL); 
							if("S".equalsIgnoreCase(reportStgVb.getFormatType()) || "G".equalsIgnoreCase(reportStgVb.getFormatType()))
								cellStyleApplide = styls.get(CELL_STYLE_NEGATIVE_DATA_COL_BOLD); 
						}
					}
					if("ATM0000001".equalsIgnoreCase(reportWriterVb.getReportId())){
						
					}else{
						if("C".equalsIgnoreCase(colType) && ValidationUtil.isValidId(cellValue)){
							cell.setCellStyle(cellStyleApplide);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							//cell.setCellValue(Integer.parseInt(cellValue));
							cell.setCellValue(Long.parseLong(cellValue));
						}else if(ValidationUtil.isNumericDecimal(cellValue)){
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cellValue = numberFormatCheck(cellValue, workBook, cell, cellStyleApplide,styleNo,false);
							cell.setCellValue(Double.valueOf(cellValue));
						}else {
							cell.setCellStyle(cellStyleApplide);
							cell.setCellValue(cellValue);
						}
					}
/*					if(reportWriterVb.getLabelRowCount() < 2)
						columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));*/
				}
			}
			rowNum++;
		}
		return rowNum;
	}
	public static int writeListDataModify(Sheet sheet, List<String> colTyps, Map<Integer, XSSFCellStyle> styls, String xmlData, 
			int rowNum, Map<Integer,Integer> columnWidths, List<ColumnHeadersVb> columnHeaders,Workbook workBook){
		Row row = null;
		Cell cell = null;
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Using factory get an instance of document builder
			DocumentBuilder db = dbf.newDocumentBuilder();
			InputStream is = new ByteArrayInputStream(xmlData.getBytes(Charset.forName("UTF-8")));
			//parse using builder to get DOM representation of the XML file
			Document dom = db.parse(is);
			Element docEle = dom.getDocumentElement();
			NodeList nl = docEle.getElementsByTagName("tableRow");
			if(nl != null && nl.getLength() > 0) {
				for(int loopCnt = 0 ; loopCnt < nl.getLength();loopCnt++) {
					row = sheet.createRow(rowNum);
					//get the employee element
					Element el = (Element)nl.item(loopCnt);
					NodeList ncl  = el.getChildNodes();
					NodeList formatTypeNodes = el.getElementsByTagName("formatType");
					NodeList headerTextNodes = el.getElementsByTagName("headerText"); 

					String formatType = "";
					String headerText = "";
				/*	if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
						formatType = formatTypeNodes.item(0).getTextContent();
					 if(headerTextNodes != null && headerTextNodes.item(0) != null)
						 headerText = headerTextNodes.item(0).getTextContent();
					*/ 
					 if(headerTextNodes != null && headerTextNodes.item(0) != null)
						 headerText = headerTextNodes.item(0) == null || headerTextNodes.item(0).getFirstChild() == null? "":headerTextNodes.item(0).getFirstChild().getNodeValue();
					 if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
							formatType = formatTypeNodes.item(0) == null || formatTypeNodes.item(0).getFirstChild() == null? "":formatTypeNodes.item(0).getFirstChild().getNodeValue();
				
				   if("HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){
						int colNum =0;
						//Plain Data to be displayed.
						for(ColumnHeadersVb columnHeadersVb:columnHeaders){
							cell = row.createCell(colNum);
							String caption = ""; 
							if(colNum == 0){
								caption = headerText == null ? " ": headerText;	
							}
							cell.setCellValue(caption.replaceAll("_", " "));
							cell.setCellStyle(styls.get(CELL_STYLE_MID_HEADER_CAP_COL));
							columnWidths.put(colNum,(int)getColumnWidth(cell, (styls.get(CELL_STYLE_MID_HEADER_CAP_COL)).getFont(), true, columnWidths.get(colNum)));
							++colNum;
						}
						rowNum = rowNum + 1;
						row = sheet.createRow(rowNum);
					}
				   
					if("H".equalsIgnoreCase(formatType) || "HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){
						writeHeadersForListData(sheet, columnHeaders, styls, rowNum, columnWidths);
						rowNum = rowNum + 1;
						row = sheet.createRow(rowNum);
					}
					
					for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
						cell = row.createCell(loopCount);
						Font font = null;
						Element el1= (Element)ncl.item(loopCount);
						if(el1 != null && "formatType".equalsIgnoreCase(el1.getNodeName())){
							continue; 
						}
						if(el1 != null && "headerText".equalsIgnoreCase(el1.getNodeName())){
							continue; 
						}
						XSSFCellStyle cellStyleApplide = null;
						if("N".equalsIgnoreCase(colTyps.get(loopCount))){
							String cellValue = el1 != null && el1.getFirstChild() != null? ValidationUtil.replaceComma(el1.getFirstChild().getNodeValue().trim()):"";
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT).getFont();
								cellStyleApplide = styls.get(CELL_STYLE_SUMMERY_DATA_COL_ALT);
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL).getFont();
								cellStyleApplide = styls.get(CELL_STYLE_SUMMERY_DATA_COL);
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
								cellStyleApplide = styls.get(CELL_STYLE_DETAILS_DATA_COL);
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT).getFont();
								cellStyleApplide = styls.get(CELL_STYLE_DETAILS_DATA_COL_ALT);
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
								cellStyleApplide = styls.get(CELL_STYLE_DETAILS_DATA_COL);
							}
							if(ValidationUtil.isNumericDecimal(cellValue)){
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
								numberFormatCheck(cellValue,workBook,cell,cellStyleApplide,loopCnt,true);
								cell.setCellValue(Double.valueOf(cellValue));
							}else{
								cell.setCellStyle(cellStyleApplide);
								cell.setCellValue(cellValue);
							}
						}else if("C".equalsIgnoreCase(colTyps.get(loopCount))){
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT_ALT).getFont();
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT));
								font = styls.get(CELL_STYLE_SUMMERY_DATA_COL_COUNT).getFont();
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT_ALT).getFont();
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL_COUNT).getFont();
							}
							String cellValue = el1 != null && el1.getFirstChild() != null? ValidationUtil.replaceComma(el1.getFirstChild().getNodeValue()):"";
							if(ValidationUtil.isValidId(cellValue)){
								cell.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell.setCellValue(Double.valueOf(cellValue));
							}else{
								cell.setCellValue(cellValue);
							}
						}else{
							if(("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)) && (loopCnt == 0 || loopCnt%2==0)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));
								font = styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT).getFont();
							}else if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));
								font = styls.get(CELL_STYLE_SUMMERY_CAP_COL).getFont();
							}else if("B".equalsIgnoreCase(formatType)){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_DATA_COL));
								font = styls.get(CELL_STYLE_DETAILS_DATA_COL).getFont();
							}else if(loopCnt == 0 || loopCnt%2==0){
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT).getFont();
							}else{
								cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
								font = styls.get(CELL_STYLE_DETAILS_CAP_COL).getFont();
							}
							String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
							cell.setCellValue(cellValue);
						}
						columnWidths.put(loopCount,(int)getColumnWidth(cell, font, true, columnWidths.get(loopCount)));
					}
					rowNum++;
				}
			}
			
		} catch (TransformerFactoryConfigurationError e) {
			e.printStackTrace();
		}catch(ParserConfigurationException pce) {
			pce.printStackTrace();
		}catch(SAXException se) {
			se.printStackTrace();
		}catch(IOException ioe) {
			ioe.printStackTrace();
		}
		return rowNum;
	}	
	public static String numberFormatCheck(String cellValue,Workbook workBook,Cell cell, XSSFCellStyle cellStyle,int RowNo,Boolean drillFlag){
		if(cellValue.indexOf(".")>0 && "0.00".equalsIgnoreCase(cellValue)){
			createNumberFormattingForCellWithoutDecimal(workBook,cell, cellStyle,RowNo,drillFlag);
		}else if("0".equalsIgnoreCase(cellValue)){
			createNumberFormattingForCellWithoutDecimal(workBook,cell, cellStyle,RowNo,drillFlag);
		}else if(cellValue.indexOf(".")>0 && cellValue.indexOf(".00") >0 ){
			createNumberFormattingForCellWithoutDecimal(workBook,cell, cellStyle,RowNo,drillFlag);
		}else if(cellValue.indexOf(".")>0 && cellValue.indexOf(".00") != 0 ){
			createNumberFormattingForCell(workBook,cell, cellStyle,RowNo,drillFlag);
		}else if(cellValue.indexOf(".")>0 && cellValue.indexOf(".000") >0){
			createNumberFormattingForCellWithoutDecimal(workBook,cell, cellStyle,RowNo,drillFlag);
		}else if(cellValue.indexOf(".")>0 && cellValue.indexOf(".000") != 0){
			createNumberFormattingForCell(workBook,cell, cellStyle,RowNo,drillFlag);
		}else if(!cellValue.contains(".") ){
			createNumberFormattingForCellWithoutDecimal(workBook,cell, cellStyle,RowNo,drillFlag);
		}else if(cellValue.contains(".") ){
			createNumberFormattingForCellWithoutDecimal(workBook,cell, cellStyle,RowNo,drillFlag);
		}else{
			createNumberFormattingForCell(workBook,cell, cellStyle,RowNo,drillFlag);
		}
		return cellValue;
	}
	private static void createNumberFormattingForCell(Workbook wb,Cell cell, XSSFCellStyle cellStyle,int RowNo,Boolean drillFlag){
		DataFormat format = wb.createDataFormat();
		XSSFCellStyle style = (XSSFCellStyle)wb.createCellStyle();
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    style.setAlignment(cellStyle.getAlignment());
	    style.setFont(cellStyle.getFont());
	    style.setDataFormat(format.getFormat("#,##0.00;(#,##0.00)"));
	    if(!drillFlag){
		    if(RowNo == 1 || RowNo == 2){
		    	byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
				XSSFColor creemXClor = new XSSFColor(creemClr);
		    	style.setFillForegroundColor(creemXClor);
		    }else if (RowNo == 3 || RowNo == 4){
		    	style.setFillForegroundColor(IndexedColors.WHITE.index);
		    }
	    }else{
	    	if(RowNo == 0 || RowNo%2==0){
		    	byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
				XSSFColor creemXClor = new XSSFColor(creemClr);
		    	style.setFillForegroundColor(creemXClor);
		    }else{
		    	style.setFillForegroundColor(IndexedColors.WHITE.index);
		    }
	    }
	    byte[] pinkClr = {(byte) 230, (byte) 184, (byte) 183};
		XSSFColor pinkXClor = new XSSFColor(pinkClr);
		byte[] darkPinkClr = {(byte) 177, (byte) 19, (byte) 27};
		XSSFColor blackClr = new XSSFColor(darkPinkClr);
		if(!drillFlag){
			if(RowNo == 1 || RowNo == 3){
				style.setBorderBottom(BorderStyle.THIN);
			    style.setBottomBorderColor(blackClr);
			}else{
				style.setBorderBottom(BorderStyle.MEDIUM);
			    style.setBottomBorderColor(pinkXClor);
			}
		}else{
			style.setBorderBottom(BorderStyle.MEDIUM);
		    style.setBottomBorderColor(pinkXClor);
		}
		cell.setCellStyle(style);
	}
	private static void createNumberFormattingForCellWithoutDecimal(Workbook wb,Cell cell, XSSFCellStyle cellStyle,int RowNo,Boolean drillFlag){
		DataFormat format = wb.createDataFormat();
		XSSFCellStyle style = (XSSFCellStyle)wb.createCellStyle();
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    style.setAlignment(cellStyle.getAlignment());
	    style.setFont(cellStyle.getFont());
	    style.setDataFormat(format.getFormat("#,##0;(#,##0)"));
	    if(!drillFlag){
		    if(RowNo == 1 || RowNo == 2){
		    	byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
				XSSFColor creemXClor = new XSSFColor(creemClr);
		    	style.setFillForegroundColor(creemXClor);
		    }else if (RowNo == 3 || RowNo == 4){
		    	style.setFillForegroundColor(IndexedColors.WHITE.index);
		    }
	    }else{
	    	if(RowNo == 0 || RowNo%2==0){
		    	byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
				XSSFColor creemXClor = new XSSFColor(creemClr);
		    	style.setFillForegroundColor(creemXClor);
		    }else{
		    	style.setFillForegroundColor(IndexedColors.WHITE.index);
		    }
	    }
	    byte[] pinkClr = {(byte) 230, (byte) 184, (byte) 183};
		XSSFColor pinkXClor = new XSSFColor(pinkClr);
		byte[] darkPinkClr = {(byte) 177, (byte) 19, (byte) 27};
		XSSFColor blackClr = new XSSFColor(darkPinkClr);
		if(!drillFlag){
			if(RowNo == 1 || RowNo == 3){
				style.setBorderBottom(BorderStyle.THIN);
			    style.setBottomBorderColor(blackClr);
			}else{
				style.setBorderBottom(BorderStyle.MEDIUM);
			    style.setBottomBorderColor(pinkXClor);
			}
		}else{
			style.setBorderBottom(BorderStyle.MEDIUM);
		    style.setBottomBorderColor(pinkXClor);
		}
		cell.setCellStyle(style);
	}
	private static String createNumberFormattingForCellWithThreeDecimal(String cellValue,Workbook wb,Cell cell, XSSFCellStyle cellStyle,int RowNo,Boolean drillFlag){
		DataFormat format = wb.createDataFormat();
		XSSFCellStyle style = (XSSFCellStyle)wb.createCellStyle();
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    style.setAlignment(cellStyle.getAlignment());
	    style.setFont(cellStyle.getFont());
	    style.setDataFormat(format.getFormat("#,##0.000"));
	    if(!drillFlag){
		    if(RowNo == 1 || RowNo == 2){
		    	byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
				XSSFColor creemXClor = new XSSFColor(creemClr);
		    	style.setFillForegroundColor(creemXClor);
		    }else if (RowNo == 3 || RowNo == 4){
		    	style.setFillForegroundColor(IndexedColors.WHITE.index);
		    }
	    }else{
	    	if(RowNo == 0 || RowNo%2==0){
		    	byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
				XSSFColor creemXClor = new XSSFColor(creemClr);
		    	style.setFillForegroundColor(creemXClor);
		    }else{
		    	style.setFillForegroundColor(IndexedColors.WHITE.index);
		    }
	    }
	    byte[] pinkClr = {(byte) 230, (byte) 184, (byte) 183};
		XSSFColor pinkXClor = new XSSFColor(pinkClr);
		byte[] darkPinkClr = {(byte) 177, (byte) 19, (byte) 27};
		XSSFColor blackClr = new XSSFColor(darkPinkClr);
		if(!drillFlag){
			if(RowNo == 1 || RowNo == 3){
				style.setBorderBottom(BorderStyle.THIN);
			    style.setBottomBorderColor(blackClr);
			}else{
				style.setBorderBottom(BorderStyle.MEDIUM);
			    style.setBottomBorderColor(pinkXClor);
			}
		}else{
			style.setBorderBottom(BorderStyle.MEDIUM);
		    style.setBottomBorderColor(pinkXClor);
		}
		cell.setCellStyle(style);
		return cellValue;
	}
	public static int writeAlco8ReportData(List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, SXSSFSheet sheet,
			int rowNum, int headerCnt, Map<Integer, XSSFCellStyle>  styls, List<String> columnTypes, Map<Integer,Integer> columnWidths,
			SXSSFWorkbook workBook, int reportId){
		Row row = null;
		Cell cell = null;
		for(ReportStgVb reportStgVb:reportsStgs){
			row = sheet.createRow(rowNum);
			for(int loopCount =0; loopCount < 1; loopCount++){
				cell = row.createCell(loopCount);
				int index = 0;
				String type = "";
					type = DATA_COL;
				
				index = (loopCount+1);
				switch(getStyle(reportStgVb,rowNum, "T")){
					case 1:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL_ALT));break;
					case 2:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL_ALT));break;
					case 3:cell.setCellStyle(styls.get(CELL_STYLE_SUMMERY_CAP_COL));break;
					default:cell.setCellStyle(styls.get(CELL_STYLE_DETAILS_CAP_COL));
				}
				XSSFRichTextString string = new XSSFRichTextString(findValue(reportStgVb, type, index));
				String actualCapValue ="";
				String actualSapanValue = "";
				String bgColor ="";
				int colspan = 0;
				if(string.toString().contains("$@!")){
					actualCapValue = string.toString().substring(0, string.toString().indexOf("$@!"));
					actualSapanValue = string.toString().substring(string.toString().indexOf("$@!")+3, string.toString().length());
					String spanArray [] =actualSapanValue.split(":");
					if("COL_SPAN".equalsIgnoreCase(spanArray[0])){
						colspan = Integer.parseInt(spanArray[1].trim());
						sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, loopCount, colspan-1));
					}
				}else{
					actualCapValue = string.toString();
				}
				actualCapValue = actualCapValue.replaceAll("&nbsp;", " ");
				cell.setCellValue(actualCapValue);
				columnWidths.put(loopCount,(int)getColumnWidth(cell, null, true, columnWidths.get(loopCount)));
			}
			rowNum++;
		}
		return rowNum;
	}
}