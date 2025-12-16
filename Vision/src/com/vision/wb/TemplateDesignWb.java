package com.vision.wb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.WordUtils;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Hyperlink;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFHyperlink;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.web.context.WebApplicationContext;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.TemplateDesignDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ExcelExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.TableColumnsVb;
import com.vision.vb.TemplateNameVb;

public class TemplateDesignWb extends AbstractWorkerBean<TemplateNameVb> implements ApplicationContextAware{
	
	private TemplateDesignDao templateDesignDao;
	public ApplicationContext applicationContext;
	public static Logger logger = Logger.getLogger(TemplateDesignWb.class);
	public static int CELL_STYLE_TITLE_CAP = 11; // csTitleCaption - require for Scheduler
	public static int CELL_STYLE_PROMPTS = 12; // csPrompt - require for Scheduler
	public TemplateDesignDao getTemplateDesignDao() {
		return templateDesignDao;
	}
	public void setTemplateDesignDao(TemplateDesignDao templateDesignDao) {
		this.templateDesignDao = templateDesignDao;
	}
	public ApplicationContext getApplicationContext() {
		return applicationContext;
	}
	public void setApplicationContext(ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
	}
	@Override
	protected AbstractDao<TemplateNameVb> getScreenDao() {
		return templateDesignDao;
	}
	public <E> ExceptionCode getTemplateNamesPopUp(TemplateNameVb vObject){
		List<TemplateNameVb> collTemp = getTemplateDesignDao().getTemplatePopUp(vObject);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			//doSetDesctiptionsAfterQuery(collTemp);
			doSetDesctiptionsAfterQuery(vObject);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	protected RuntimeCustomException buildRuntimeCustomException(ExceptionCode rObject){
		RuntimeCustomException lException = new RuntimeCustomException(rObject);
		return lException;
	}
	protected String strErrorDesc = "";
	protected String strCurrentOperation = ""; 
	protected String serviceDesc = "";// Display Name of the service. 
	
	public String getStrErrorDesc() {
		return strErrorDesc;
	}

	public void setStrErrorDesc(String strErrorDesc) {
		this.strErrorDesc = strErrorDesc;
	}

	public String getStrCurrentOperation() {
		return strCurrentOperation;
	}

	public void setStrCurrentOperation(String strCurrentOperation) {
		this.strCurrentOperation = strCurrentOperation;
	}

	public String getServiceDesc() {
		return serviceDesc;
	}

	public void setServiceDesc(String serviceDesc) {
		this.serviceDesc = serviceDesc;
	}

	protected ExceptionCode getResultObject(int intErrorId){
		if (intErrorId == Constants.WE_HAVE_ERROR_DESCRIPTION)
			return CommonUtils.getResultObject(serviceDesc, intErrorId, strCurrentOperation, strErrorDesc);
		else
			return CommonUtils.getResultObject(serviceDesc, intErrorId, strCurrentOperation, "");
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecordpopup(ExceptionCode pRequestCode, List<TemplateNameVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<TemplateNameVb> deepCopy = new DeepCopy<TemplateNameVb>();
		List<TemplateNameVb> clonedObject = null;
		TemplateNameVb vObject = null;
		try{
			vObject = (TemplateNameVb) pRequestCode.getOtherInfo();
			clonedObject = deepCopy.copyCollection(vObjects);
			exceptionCode = getTemplateDesignDao().doUpdateApprRecordPopup(vObjects);		 
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(clonedObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}
	public ExceptionCode deleteRecordpopup(ExceptionCode pRequestCode, List<TemplateNameVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<TemplateNameVb> deepCopy = new DeepCopy<TemplateNameVb>();
		List<TemplateNameVb> clonedObject = null;
		TemplateNameVb vObject = null;
		try{
			vObject = (TemplateNameVb) pRequestCode.getOtherInfo();
			clonedObject = deepCopy.copyCollection(vObjects);
			exceptionCode = getTemplateDesignDao().doDeleteRecordPopup(vObjects, vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(clonedObject);
			return exceptionCode;
		}
	}
	public List getColumnNames(TemplateNameVb templateNameVb){
		List<TableColumnsVb> collTemp = null;
		try{
			collTemp = getTemplateDesignDao().findGuidelineDesc(templateNameVb);
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode downloadTemplateDesignFile(TemplateNameVb templateNameVb,int currentUserId,List<PromptIdsVb> prompts,String mainTableName){
		FileOutputStream fileOS = null;
		File lfile =  null;
		try{
			int rowNum = 0;
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			int headerCnt =0;
			lfile = createTemplateFile(templateNameVb);
			OPCPackage pkg = OPCPackage.open(new FileInputStream(lfile.getAbsolutePath()));
			XSSFWorkbook workbook = new XSSFWorkbook(pkg);
			
			int rowNumDataTemplate = 0;
			Sheet sheet = workbook.createSheet(templateNameVb.getSheetName());//Vision BNR 

			for(int r=0; r< 100; r++){
				sheet.createRow(r);
				CellStyle style1 = workbook.createCellStyle();
				style1.setFillForegroundColor(IndexedColors.WHITE.index);
				style1.setFillPattern(CellStyle.SOLID_FOREGROUND); 
				sheet.getRow(r).setRowStyle(style1);
			}
			
			int sheetCnt= workbook.getNumberOfSheets()-1;
		    for (int i = 0; i < sheetCnt; i++) {
				 workbook.removeSheetAt(0);
		    }
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workbook);
			String assetFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			
			rowNumDataTemplate =ExcelExportUtil.createTemplateDesignPrompts(templateNameVb,reportWriterVb, prompts, sheet, workbook, assetFolderUrl, styls, headerCnt);
			rowNumDataTemplate++;
			
			rowNumDataTemplate =ExcelExportUtil.writeBNRTemplateData(templateNameVb,reportWriterVb, sheet, styls, rowNumDataTemplate, workbook);				
			
			Sheet templateInfoSheet = workbook.createSheet(""+templateNameVb.getTemplateName().toUpperCase()+"");
			templateInfoSheet.createFreezePane(0, 1);
			Sheet uploadFormatSheet = workbook.createSheet("Upload_Format");
			uploadFormatSheet.createFreezePane(0, 1);
			
			List<TemplateNameVb> guideLinelist = getTemplateDesignDao().getGuideLine(templateNameVb,mainTableName);
			int rowNumGuide = 0;		
			for(int i=0;i<guideLinelist.size();i++){
				ArrayList<ColumnHeadersVb> columnHeadersguide = new ArrayList<ColumnHeadersVb>();

				Sheet guideLineSheet = workbook.createSheet(guideLinelist.get(i).getColumnName());
				guideLineSheet.createFreezePane(0, 1);
				String guideLineData = guideLinelist.get(i).getGuidelines();
				
				String tableName= getKeyValue(guideLineData, "REF_TABLE");
				String ColumnName= getKeyValue(guideLineData, "REF_COLUMN");
				String ColumnDesc= getKeyValue(guideLineData, "REF_COLUMNDESC");
				if(!ValidationUtil.isValid(ColumnDesc)){
					ColumnDesc = ColumnName; 
				}
				String Cndtn= getKeyValue(guideLineData, "REF_FILTER");
				
			    ColumnHeadersVb columnHeadersVbGuide = new ColumnHeadersVb();
			    String columnName = WordUtils.capitalize(guideLinelist.get(i).getColumnName());
			    String caption = columnName.replaceAll("_", " ");
			    String ColumnHeader = WordUtils.capitalizeFully(caption);
			    
			    if(ColumnName.contains("ALPHA") || ColumnName.contains("NUM")){
				    columnHeadersVbGuide.setCaption(""+ValidationUtil.toTitleCase(ColumnName)+","+ValidationUtil.toTitleCase(ColumnName));
		         	columnHeadersVbGuide.setColType("T");
					columnHeadersguide.add(columnHeadersVbGuide);
			    }else{
			    	columnHeadersVbGuide.setCaption(""+ValidationUtil.toTitleCase(ColumnName)+","+ValidationUtil.toTitleCase(ColumnHeader));
		         	columnHeadersVbGuide.setColType("T");
					columnHeadersguide.add(columnHeadersVbGuide);
			    }
				
				ColumnHeadersVb columnHeadersVbGuide1 = new ColumnHeadersVb();
				if(ColumnName.contains("ALPHA") || ColumnName.contains("NUM")){
					columnHeadersVbGuide1.setCaption(""+ValidationUtil.toTitleCase(ColumnDesc)+","+ValidationUtil.toTitleCase(ColumnDesc));
					columnHeadersVbGuide1.setColType("T");
					columnHeadersguide.add(columnHeadersVbGuide1);
				}else{
					columnHeadersVbGuide1.setCaption(""+ValidationUtil.toTitleCase(ColumnDesc)+","+ValidationUtil.toTitleCase(ColumnDesc));
					columnHeadersVbGuide1.setColType("T");
					columnHeadersguide.add(columnHeadersVbGuide1);
				}
				
				Map<Integer,Integer> columnWidthsTemplateInfoSheetGuide = new HashMap<Integer,Integer>(columnHeadersguide.size());
				List<String> colTypsGuide = new ArrayList<String>(columnHeadersguide.size());
				for(int loopCnt= 0; loopCnt < columnHeadersguide.size(); loopCnt++){
					ColumnHeadersVb columnHeadersVb2 = columnHeadersguide.get(loopCnt); 
					colTypsGuide.add(columnHeadersVb2.getColType());
					columnWidthsTemplateInfoSheetGuide.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
				}
				
				rowNumGuide = 0;
				rowNumGuide = ExcelExportUtil.writeHeadersForVisionTables(guideLineSheet,columnHeadersguide, styls, rowNumGuide, columnWidthsTemplateInfoSheetGuide);
				String xmlDataGuide = getTemplateDesignDao().getListReportDataForExportAsXMLStringGuideLines(tableName,ColumnName,ColumnDesc, Cndtn, columnHeadersguide, 0, 0);
				rowNumGuide =1;
				rowNumGuide = ExcelExportUtil.writeListDataModify(reportWriterVb, guideLineSheet, colTypsGuide, styls, xmlDataGuide, rowNumGuide, columnWidthsTemplateInfoSheetGuide,columnHeadersguide, workbook);				
					
				for(int loopCount=1; loopCount<colTypsGuide.size();loopCount++){
					guideLineSheet.setColumnWidth(loopCount, columnWidthsTemplateInfoSheetGuide.get(loopCount));
				}
				 
				for(int loopCount=0; loopCount<columnWidthsTemplateInfoSheetGuide.size();loopCount++){
					guideLineSheet.autoSizeColumn(loopCount, true);
				}
			}
			
			/*Second Sheet - TemplateInfoSheet ----Column Headers*/
			List<ColumnHeadersVb> columnHeadersTemplateInfoSheet = getTemplateDesignDao().getTableHeadersForTemplate(templateNameVb,mainTableName);
			if(columnHeadersTemplateInfoSheet != null && columnHeadersTemplateInfoSheet.size()==0){
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), Constants.WE_HAVE_WARNING_DESCRIPTION, "Export", "There is no table exits to export");
				return exceptionCode;
			}
			Map<Integer,Integer> columnWidthsTemplateInfoSheet = new HashMap<Integer,Integer>(columnHeadersTemplateInfoSheet.size());
			List<String> colTypsTemplateInfoSheet = new ArrayList<String>(columnHeadersTemplateInfoSheet.size());
			for(int loopCnt= 0; loopCnt < columnHeadersTemplateInfoSheet.size(); loopCnt++){
				ColumnHeadersVb columnHeadersVb = columnHeadersTemplateInfoSheet.get(loopCnt); 
				colTypsTemplateInfoSheet.add(columnHeadersVb.getColType());
				columnWidthsTemplateInfoSheet.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			}
			String xmlData = getTemplateDesignDao().getListReportDataForExportAsXMLStringWithMultipleHeaders(templateNameVb, columnHeadersTemplateInfoSheet, 0, 0,mainTableName);
			
			/*Third Sheet - UploadFormatSheet -----Column Headers*/
			List<ColumnHeadersVb> columnHeadersUploadFormatSheet = getTemplateDesignDao().getTableColumnsForTemplate(templateNameVb,mainTableName);
			if(columnHeadersUploadFormatSheet != null && columnHeadersUploadFormatSheet.size()==0){
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), Constants.WE_HAVE_WARNING_DESCRIPTION, "Export", "There is no table exits to export");
				return exceptionCode;
			}
			Map<Integer,Integer> columnWidthsUploadFormatSheet = new HashMap<Integer,Integer>(columnHeadersUploadFormatSheet.size());
			for(int loopCnt= 0; loopCnt < columnHeadersUploadFormatSheet.size(); loopCnt++){
				ColumnHeadersVb columnHeadersVb = columnHeadersUploadFormatSheet.get(loopCnt); 
				columnWidthsUploadFormatSheet.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			}
			headerCnt  = columnHeadersUploadFormatSheet.size();
			headerCnt  = columnHeadersUploadFormatSheet.size();

			ExcelExportUtil.writeHeadersForVisionTables(uploadFormatSheet,columnHeadersUploadFormatSheet, styls, rowNum, columnWidthsUploadFormatSheet);
			for(int loopCount=0; loopCount<headerCnt;loopCount++){
				uploadFormatSheet.setColumnWidth(loopCount, columnWidthsUploadFormatSheet.get(loopCount));
			}
			rowNum = ExcelExportUtil.writeHeadersForVisionTables(templateInfoSheet,columnHeadersTemplateInfoSheet, styls, rowNum, columnWidthsTemplateInfoSheet);
			++rowNum;
			rowNum = 1;
			rowNum = ExcelExportUtil.writeDataForVisionTables(uploadFormatSheet,columnHeadersUploadFormatSheet, styls, rowNum, columnWidthsUploadFormatSheet);
			++rowNum;
			
			rowNum = 1;
			rowNum = ExcelExportUtil.writeListDataModify(reportWriterVb, templateInfoSheet, colTypsTemplateInfoSheet, styls, xmlData, rowNum, columnWidthsTemplateInfoSheet,columnHeadersTemplateInfoSheet, workbook);				
			
			for(int loopCount=1; loopCount<headerCnt;loopCount++){
				templateInfoSheet.setColumnWidth(loopCount, columnWidthsUploadFormatSheet.get(loopCount));
			}
			for(int loopCount=0; loopCount<columnHeadersTemplateInfoSheet.size();loopCount++){
				templateInfoSheet.autoSizeColumn(loopCount, true);
			}
			for(int loopCount=0; loopCount<columnHeadersUploadFormatSheet.size();loopCount++){
				uploadFormatSheet.autoSizeColumn(loopCount, true);
			}
		    
			/*Setting hyperlink for template sheet - second sheet*/
			CreationHelper createHelper = workbook.getCreationHelper();
			XSSFCellStyle hlinkstyle = workbook.createCellStyle();
			XSSFFont hlinkfont = workbook.createFont();
			hlinkfont.setUnderline(XSSFFont.U_SINGLE);
			hlinkfont.setColor(HSSFColor.BLUE.index);
			hlinkstyle.setFont(hlinkfont);
			hlinkstyle.setAlignment(CellStyle.ALIGN_CENTER);
				      
			for(int r=0; r< templateInfoSheet.getLastRowNum(); r++){
				Cell cell=templateInfoSheet.getRow(r).getCell(4);
				if("Y".equalsIgnoreCase(cell.getStringCellValue())){
					Cell val=templateInfoSheet.getRow(r).getCell(0);
					DataFormatter df = new DataFormatter();
					String sheetName = df.formatCellValue(val)+"!A1";
					XSSFHyperlink link = (XSSFHyperlink)createHelper.createHyperlink(Hyperlink.LINK_DOCUMENT);
					link.setAddress(sheetName);
					cell.setHyperlink((XSSFHyperlink) link);
					hlinkstyle.setFillForegroundColor(IndexedColors.TAN.getIndex());
					hlinkstyle.setBorderBottom(BorderStyle.MEDIUM);
					hlinkstyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
					cell.setCellStyle(hlinkstyle);
				}
			}
			/*Setting hyperlink for Gideline sheet - second sheet*/
			for(int i=3;i<guideLinelist.size()+3;i++){
				Sheet URLSheet = workbook.getSheetAt(i);
				Cell cell=URLSheet.getRow(0).createCell(2);
				cell.setCellValue("Home");
				String sheetName = workbook.getSheetName(1)+"!A1";
				XSSFHyperlink link = (XSSFHyperlink)createHelper.createHyperlink(Hyperlink.LINK_DOCUMENT);
				link.setAddress(sheetName);
				cell.setHyperlink((XSSFHyperlink) link);
				hlinkstyle.setFillForegroundColor(IndexedColors.TAN.getIndex());
				hlinkstyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
				cell.setCellStyle(hlinkstyle);
			}
		    
			fileOS = new FileOutputStream(lfile);
			workbook.write(fileOS);
		}catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeCustomException(e.getMessage());
		}finally{
			try{
				fileOS.flush();
				fileOS.close();
			}catch(Exception ex){
				ex.printStackTrace();
			}
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	
	
	public File createTemplateFile(TemplateNameVb templateNameVb){
		File lfile =  null;
		FileChannel source = null;
		FileChannel destination = null;
		try {
			String fileName = templateNameVb.getTemplateName();
			//fileName = fileName.substring(0, fileName);
			System.out.println("fileName"+" "+fileName);
			String destFilePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(destFilePath)){
				destFilePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(destFilePath)){
				destFilePath = destFilePath + File.separator;
			}
			lfile = new File(destFilePath+fileName+"_"+SessionContextHolder.getContext().getVisionId()+".xlsx");
			ExcelExportUtil.createTemplateFile(lfile);
			String filePath = lfile.getAbsolutePath();
			//filePath = filePath.substring(0, filePath.indexOf(fileName));
			System.out.println("filePath"+" "+filePath);
			if(filePath.contains("temp")){
				filePath = filePath.substring(0, filePath.indexOf("temp"));
				System.out.println("filePath"+" "+filePath);
			}
			/*if(lfile.exists()){
				lfile.delete();
			}*/
			/*File lSourceFile = new File(filePath+"CB/"+"TEMPLATE"+".xlsx");
			if(!lSourceFile.exists()){
				throw new RuntimeCustomException("Invalid Report Configuration, Invalid file name or file does not exists @ "+filePath);
			}
			source = new RandomAccessFile(lSourceFile,"rw").getChannel();
			destination = new RandomAccessFile(lfile,"rw").getChannel();
			long position = 0;
			long count = source.size();
			source.transferTo(position, count, destination);*/
	     }catch(Exception e){
	    	 throw new RuntimeCustomException("Invalid Report Configuration, Invalid file name or file does not exists");
	     }finally {
	    	 if(source != null) {
	    		 try{source.close();}catch(Exception ex){}
	    	 }
	    	 if(destination != null) {
	    		 try{destination.close();}catch(Exception ex){}
	    	 }
	    	 logger.info("Template File Successfully Created");
	    }
		return lfile;
	}
	@Override
	protected void setAtNtValues(TemplateNameVb vObject) {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void setVerifReqDeleteType(TemplateNameVb vObject) {
		// TODO Auto-generated method stub
		
	}
	public String getKeyValue(String source, String key){
		try {
			Matcher regexMatcher = Pattern.compile(key+":#(.*?)\\$@!(.*?)\\}").matcher(source);
			String findValue = regexMatcher.find()? regexMatcher.group(2) :"";
			return ValidationUtil.isValid(findValue)?findValue:"";
		} catch (Exception e) {
			return null;
		}
	}
	public <E> ExceptionCode getTemplateNamesCurrentVersionPopUp(TemplateNameVb vObject){
		List<TemplateNameVb> collTemp = getTemplateDesignDao().getTemplateNamesPopUpForCurrVersion(vObject);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			//doSetDesctiptionsAfterQuery(collTemp);
			doSetDesctiptionsAfterQuery(vObject);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode modifyRecordpopupAD(ExceptionCode pRequestCode, List<TemplateNameVb> vObjects,TemplateNameVb templateNameVb,List<TemplateNameVb> templateNameList){
		ExceptionCode exceptionCode  = null;
		DeepCopy<TemplateNameVb> deepCopy = new DeepCopy<TemplateNameVb>();
		List<TemplateNameVb> clonedObject = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		TemplateNameVb vObject = null;
		try{
			vObject = (TemplateNameVb) pRequestCode.getOtherInfo();
			clonedObject = deepCopy.copyCollection(vObjects);
			exceptionCode = getTemplateDesignDao().updateCurrVersionToAD(vObjects);		 
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			getTemplateDesignDao().updateVersionNo(templateNameVb);
			float version1 = Float.parseFloat(templateNameVb.getCurrVersionNo());
			DecimalFormat df = new DecimalFormat("0.00");
			df.setMaximumFractionDigits(2);
			if("Major".equalsIgnoreCase(templateNameVb.getVersionType())){
				version1 = version1+1;
				Float test = version1;
			    int intValue = test.intValue();
			    templateNameVb.setCurrVersionNo(String.valueOf(intValue));
			}else{
				version1 = version1+Float.parseFloat("0.01");
				templateNameVb.setCurrVersionNo(String.valueOf(version1));
			}
			List<TemplateNameVb> currVersionListPop = getTemplateDesignDao().getCurrVersionListForPopUp(templateNameVb);
			if("Modify".equalsIgnoreCase(templateNameVb.getPreviousAction())){
				ExceptionCode exceptionCode1 = modifyRecordpopup(exceptionCode,templateNameList);
				exceptionCode1.setActionType("Modify");
			}else{
				ExceptionCode exceptionCode1 = deleteRecordpopup(exceptionCode, templateNameList);
				exceptionCode1.setActionType("Delete");
			}
			
			arrListLocal.add(currVersionListPop);
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(clonedObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}
}
