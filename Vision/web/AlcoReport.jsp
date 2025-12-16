<%@page import="com.vision.vb.RCReportFieldsVb"%>
<%@page import="com.vision.util.ExcelExportUtil"%>
<%@page import="com.vision.vb.CommonVb"%>
<%@page import="com.vision.vb.PromptTreeVb"%>
<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.vb.InteractiveDashboardsVb"%>
<%@page import="com.vision.vb.ColumnHeadersVb"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.vb.InteractiveDashboardResultVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<script src="js/jquery-ui.js"></script>
<script src="js/jquery.dataTables.js"></script>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	DecimalFormat formatter = new DecimalFormat("#,###");
	String actionType = "Clear";
	ReportStgVb vObj = new ReportStgVb();
	HttpSession httpses = request.getSession();
	PromptTreeVb vObjMain = new PromptTreeVb();
	ReportsWriterVb reportsWriterTempVb = new ReportsWriterVb();
	int colIndex19 = 0;
	int colIndex20 = 0;
	
	StringBuffer strTab1Chat1XML = new StringBuffer();
	
	StringBuffer strTab3Chat1XML = new StringBuffer();
	StringBuffer strTab3Chat2XML = new StringBuffer();
	
	StringBuffer top5LineChart = new StringBuffer();
	StringBuffer tab21BarLineChart = new StringBuffer();
	
	String xmlData = "<chart caption='CHAT_TITLE' forceYAxisValueDecimals='0' placeValuesInside='1' rotateValues='1' showToolTip='1' showborder='0' yAxisValueDecimals='2'> ";
	String[] colors = {"FFC266","e8eaa3","C2A1C4","BDC89C","9DBECF","63C0C0","E2D5AB","C295F2","333333","00ACE8","99CC00","AB5252","693B69","ECCC69","006600","A186BE","FDC689","6DCFF6","8BBA00","86A0B4","A6C156","0066CC","FF8E46","008E8E","D64646","8E468E","588526","B3AA00"};
	
	List<ColumnHeadersVb> tab1_1HeadersList = null;
	List<ColumnHeadersVb> tab1_2HeadersList = null;
	List<ColumnHeadersVb> tab1_3HeadersList = null;
	List<ColumnHeadersVb> tab1_4HeadersList = null;
	List<ColumnHeadersVb> tab1_5HeadersList = null;
	List<ColumnHeadersVb> tab2_HeadersList = null;
	List<ColumnHeadersVb> tab3_1HeadersList = null;
	List<ColumnHeadersVb> tab3_2HeadersList = null;
	
	List<ColumnHeadersVb> tab4_HeadersList = null;
	List<ColumnHeadersVb> tab5_HeadersList = null;
	List<ColumnHeadersVb> tab6_HeadersList = null;
	List<ColumnHeadersVb> tab7_HeadersList = null;
	List<ColumnHeadersVb> tab9_HeadersList = null;
	List<ColumnHeadersVb> tab10_HeadersList = null;
	List<ColumnHeadersVb> tab11_HeadersList = null;
	List<ColumnHeadersVb> tab12_HeadersList = null;
	List<ColumnHeadersVb> tab13_1HeadersList = null;
	List<ColumnHeadersVb> tab13_2HeadersList = null;
	List<ColumnHeadersVb> tab13_3HeadersList = null;
	List<ColumnHeadersVb> tab13_4HeadersList = null;
	
	List<ColumnHeadersVb> tab14_1HeadersList = null;
	List<ColumnHeadersVb> tab14_2HeadersList = null;
	List<ColumnHeadersVb> tab14_3HeadersList = null;
	List<ColumnHeadersVb> tab14_4HeadersList = null;
	
	List<ColumnHeadersVb> tab15_1HeadersList = null;
	List<ColumnHeadersVb> tab15_2HeadersList = null;
	List<ColumnHeadersVb> tab15_3HeadersList = null;
	List<ColumnHeadersVb> tab15_4HeadersList = null;
	
	List<ColumnHeadersVb> tab16_1HeadersList = null;
	List<ColumnHeadersVb> tab16_2HeadersList = null;
	List<ColumnHeadersVb> tab16_3HeadersList = null;
	List<ColumnHeadersVb> tab16_4HeadersList = null;
	List<ColumnHeadersVb> tab16_5HeadersList = null;
	List<ColumnHeadersVb> tab16_6HeadersList = null;
	List<ColumnHeadersVb> tab16_7HeadersList = null;
	
	List<ColumnHeadersVb> tab17_1HeadersList = null;
	List<ColumnHeadersVb> tab17_2HeadersList = null;
	List<ColumnHeadersVb> tab17_3HeadersList = null;
	List<ColumnHeadersVb> tab17_4HeadersList = null;

	List<ColumnHeadersVb> tab18_HeadersList = null;
	List<ColumnHeadersVb> tab19_HeadersList = null;	

	List<ColumnHeadersVb> tab20_1HeadersList = null;
	List<ColumnHeadersVb> tab20_2HeadersList = null;
	List<ColumnHeadersVb> tab20_3HeadersList = null;
	
	List<ColumnHeadersVb> tab21_1HeadersList = null;
	List<ColumnHeadersVb> tab21_2HeadersList = null;
	
	List<ColumnHeadersVb> tab22_HeadersList = null;
	List<ColumnHeadersVb> tab23_HeadersList = null;	
	
	
	List<ReportStgVb> tab1_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab1_2DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab1_3DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab1_4DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab1_5DataList = new ArrayList<ReportStgVb>();
	
	
	List<ReportStgVb> tab2_DataList = new ArrayList<ReportStgVb>();
	
	List<ReportStgVb> tab3_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab3_2DataList = new ArrayList<ReportStgVb>();
	
	List<ReportStgVb> tab4_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab5_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab6_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab7_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> notesDataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab9_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab10_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab11_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab12_DataList = new ArrayList<ReportStgVb>();

	List<ReportStgVb> tab13_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab13_2DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab13_3DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab13_4DataList = new ArrayList<ReportStgVb>();

	List<ReportStgVb> tab14_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab14_2DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab14_3DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab14_4DataList = new ArrayList<ReportStgVb>();

	List<ReportStgVb> tab15_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab15_2DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab15_3DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab15_4DataList = new ArrayList<ReportStgVb>();

	List<ReportStgVb> tab16_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab16_2DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab16_3DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab16_4DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab16_5DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab16_6DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab16_7DataList = new ArrayList<ReportStgVb>();

	List<ReportStgVb> tab17_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab17_2DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab17_3DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab17_4DataList = new ArrayList<ReportStgVb>();

	List<ReportStgVb> tab18_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab19_DataList = new ArrayList<ReportStgVb>();	

	List<ReportStgVb> tab20_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab20_2DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab20_3DataList = new ArrayList<ReportStgVb>();

	List<ReportStgVb> tab21_1DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab21_2DataList = new ArrayList<ReportStgVb>();

	List<ReportStgVb> tab22_DataList = new ArrayList<ReportStgVb>();
	List<ReportStgVb> tab23_DataList = new ArrayList<ReportStgVb>();	

	
	int header1_1Count = 0;
	int header1_2Count = 0;
	int header1_3Count = 0;
	int header1_4Count = 0;
	int header1_5Count = 0;
	
	int header2Count = 0;
	
	int header3_1Count = 0;
	int header3_2Count = 0;
	
	int header4Count = 0;
	int header5Count = 0;
	int header6Count = 0;
	int header7Count = 0;
	int header9Count = 0;
	int header10Count = 0;
	int header11Count = 0;
	int header12Count = 0;
	int header13_1Count = 0;
	int header13_2Count = 0;
	int header13_3Count = 0;
	int header13_4Count = 0;

	int header14_1Count = 0;
	int header14_2Count = 0;
	int header14_3Count = 0;
	int header14_4Count = 0;
	
	int header15_1Count = 0;
	int header15_2Count = 0;
	int header15_3Count = 0;
	int header15_4Count = 0;
	
	int header16_1Count = 0;
	int header16_2Count = 0;
	int header16_3Count = 0;
	int header16_4Count = 0;
	int header16_5Count = 0;
	int header16_6Count = 0;
	int header16_7Count = 0;

	int header17_1Count = 0;
	int header17_2Count = 0;
	int header17_3Count = 0;
	int header17_4Count = 0;

	int header18Count = 0;
	int header19Count = 0;	
	
	int header20_1Count = 0;
	int header20_2Count = 0;
	int header20_3Count = 0;
	
	int header21_1Count = 0;
	int header21_2Count = 0;

	int header22Count = 0;
	int header23Count = 0;	

	boolean nextRow = false;
	int idx = 0;
	int prevRowNum =0;
	int ctr2 = 0;
	ExceptionCode exceptionCodeTemp = null;
	if (request.getAttribute("QueryResults") != null) {
		exceptionCodeTemp = (ExceptionCode) request.getAttribute("QueryResults");
		actionType = (String) exceptionCodeTemp.getActionType();
		reportsWriterTempVb = (ReportsWriterVb) exceptionCodeTemp.getOtherInfo();
		vObjMain.setField1(reportsWriterTempVb.getMakerName());
		vObjMain.setField2(reportsWriterTempVb.getVerifierName());
		List list = (ArrayList) exceptionCodeTemp.getResponse();
		List<Integer> otherValues = new ArrayList<Integer>();
		if (list != null && list.size() > 0) {
			// 1st Tab Data
			List listTemp = (ArrayList)list.get(0);
			
			List listTempSub = (ArrayList)listTemp.get(0);
			tab1_1HeadersList = (ArrayList)listTempSub.get(0);
			tab1_1DataList= (ArrayList)listTempSub.get(1);
			header1_1Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(1);
			tab1_2HeadersList = (ArrayList)listTempSub.get(0);
			tab1_2DataList= (ArrayList)listTempSub.get(1);
			header1_2Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(2);
			tab1_3HeadersList = (ArrayList)listTempSub.get(0);
			tab1_3DataList= (ArrayList)listTempSub.get(1);
			header1_3Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(3);
			tab1_4HeadersList = (ArrayList)listTempSub.get(0);
			tab1_4DataList= (ArrayList)listTempSub.get(1);
			header1_4Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(4);
			tab1_5HeadersList = (ArrayList)listTempSub.get(0);
			tab1_5DataList= (ArrayList)listTempSub.get(1);
			header1_5Count= (Integer)listTempSub.get(2);
			
			
			if(tab1_2HeadersList!=null && tab1_2HeadersList.size()>0){
			 	idx = 0;
			 	strTab1Chat1XML.append(xmlData.replaceAll("CHAT_TITLE", "USD/GHS INTERBANK FX MIDRATE"));
			 	strTab1Chat1XML.append("<categories>");
			 	for(int header = 1; header < tab1_2HeadersList.size(); header++){
			 		ColumnHeadersVb colHeadersVb = tab1_2HeadersList.get(header);
			 		strTab1Chat1XML.append("<category label='"+colHeadersVb.getCaption()+"' />");
			 	}
			 	strTab1Chat1XML.append("</categories>");
			 	if(tab1_2DataList !=null && tab1_2DataList.size() >0){
					for(ReportStgVb Vobj : tab1_2DataList){
						String color =  colors[idx];
						strTab1Chat1XML.append("<dataset seriesname='"+Vobj.getCaptionColumn1()+"' >");
						for(int lookp = 1; lookp <header1_2Count; lookp++){
							String value = ExcelExportUtil.findValue(Vobj, ExcelExportUtil.DATA_COL, lookp);
							strTab1Chat1XML.append("<set  value = '"+value+"'/>");
						}
						strTab1Chat1XML.append("</dataset>");
						idx++;
					}
			 	}
			 	strTab1Chat1XML.append("</chart>");
			 }
			//System.out.println(strTab1Chat1XML);
			
			
			listTemp = (ArrayList)list.get(1);
			tab2_HeadersList = (ArrayList)listTemp.get(0);
			tab2_DataList= (ArrayList)listTemp.get(1);
			header2Count= (Integer)listTemp.get(2);
			
/* 			listTemp = (ArrayList)list.get(2);
			tab3_HeadersList = (ArrayList)listTemp.get(0);
			tab3_DataList= (ArrayList)listTemp.get(1);
			header3Count= (Integer)listTemp.get(2); */
			
			
			listTemp = (ArrayList)list.get(2);
 			
			listTempSub = (ArrayList)listTemp.get(0);
			tab3_1HeadersList = (ArrayList)listTempSub.get(0);
			tab3_1DataList= (ArrayList)listTempSub.get(1);
			header3_1Count= (Integer)listTempSub.get(2);
			
			if(tab3_1HeadersList!=null && tab3_1HeadersList.size()>0){
			 	idx = 0;
			 	strTab3Chat1XML.append(xmlData.replaceAll("CHAT_TITLE", "Margin Statistics"));
			 	strTab3Chat1XML.append("<categories>");
			 	for(int header = 1; header < tab3_1HeadersList.size(); header++){
			 		ColumnHeadersVb colHeadersVb = tab3_1HeadersList.get(header);
			 		strTab3Chat1XML.append("<category label='"+colHeadersVb.getCaption()+"' />");
			 	}
			 	strTab3Chat1XML.append("</categories>");
			 	if(tab3_1DataList !=null && tab3_1DataList.size() >0){
					for(ReportStgVb Vobj : tab3_1DataList){
						String color =  colors[idx];
						strTab3Chat1XML.append("<dataset color='"+color+"' seriesname='"+Vobj.getCaptionColumn1()+"' showValues='0'>");
						for(int lookp = 1; lookp <header3_1Count; lookp++){
							String value = ExcelExportUtil.findValue(Vobj, ExcelExportUtil.DATA_COL, lookp);
							strTab3Chat1XML.append("<set color = '"+color+"' value = '"+value+"'/>");
						}
						strTab3Chat1XML.append("</dataset>");
						idx++;
					}
			 	}
				strTab3Chat1XML.append("</chart>");
			 }
			System.out.println(strTab3Chat1XML);
			listTempSub = (ArrayList)listTemp.get(1);
			tab3_2HeadersList = (ArrayList)listTempSub.get(0);
			tab3_2DataList= (ArrayList)listTempSub.get(1);
			header3_2Count= (Integer)listTempSub.get(2);
			if(tab3_2HeadersList!=null && tab3_2HeadersList.size()>0){
			 	idx = 0;
			 	strTab3Chat2XML.append(xmlData.replaceAll("CHAT_TITLE", "Net Interest Income Statistics"));
			 	strTab3Chat2XML.append("<categories>");
			 	for(int header = 1; header < tab3_2HeadersList.size(); header++){
			 		ColumnHeadersVb colHeadersVb = tab3_2HeadersList.get(header);
			 		strTab3Chat2XML.append("<category label='"+colHeadersVb.getCaption()+"' />");
			 	}
			 	strTab3Chat2XML.append("</categories>");
			 	if(tab3_2DataList !=null && tab3_2DataList.size() >0){
					for(ReportStgVb Vobj : tab3_2DataList){
						String color =  colors[idx];
						strTab3Chat2XML.append("<dataset color='"+color+"' seriesname='"+Vobj.getCaptionColumn1()+"' showValues='0'>");
						for(int lookp = 1; lookp <header3_2Count; lookp++){
							String value = ExcelExportUtil.findValue(Vobj, ExcelExportUtil.DATA_COL, lookp);
							strTab3Chat2XML.append("<set color = '"+color+"' value = '"+value+"'/>");
						}
						strTab3Chat2XML.append("</dataset>");
						idx++;
					}
			 	}
			 	strTab3Chat2XML.append("</chart>");
			 }
			
			
			listTemp = (ArrayList)list.get(3);
			tab4_HeadersList = (ArrayList)listTemp.get(0);
			tab4_DataList= (ArrayList)listTemp.get(1);
			header4Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(4);
			tab5_HeadersList = (ArrayList)listTemp.get(0);
			tab5_DataList= (ArrayList)listTemp.get(1);
			header5Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(5);
			tab6_HeadersList = (ArrayList)listTemp.get(0);
			tab6_DataList= (ArrayList)listTemp.get(1);
			header6Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(6);
			tab7_HeadersList = (ArrayList)listTemp.get(0);
			tab7_DataList= (ArrayList)listTemp.get(1);
			header7Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(7);
			notesDataList = (ArrayList)listTemp.get(0);
			
			listTemp = (ArrayList)list.get(8);
			tab9_HeadersList = (ArrayList)listTemp.get(0);
			tab9_DataList= (ArrayList)listTemp.get(1);
			header9Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(9);
			tab10_HeadersList = (ArrayList)listTemp.get(0);
			tab10_DataList= (ArrayList)listTemp.get(1);
			header10Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(10);
			tab11_HeadersList = (ArrayList)listTemp.get(0);
			tab11_DataList= (ArrayList)listTemp.get(1);
			header11Count= (Integer)listTemp.get(2);

			listTemp = (ArrayList)list.get(11);
			tab12_HeadersList = (ArrayList)listTemp.get(0);
			tab12_DataList= (ArrayList)listTemp.get(1);
			header12Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(12);
 			
			listTempSub = (ArrayList)listTemp.get(0);
			tab13_1HeadersList = (ArrayList)listTempSub.get(0);
			tab13_1DataList= (ArrayList)listTempSub.get(1);
			header13_1Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(1);
			tab13_2HeadersList = (ArrayList)listTempSub.get(0);
			tab13_2DataList= (ArrayList)listTempSub.get(1);
			header13_2Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(2);
			tab13_3HeadersList = (ArrayList)listTempSub.get(0);
			tab13_3DataList= (ArrayList)listTempSub.get(1);
			header13_3Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(3);
			tab13_4HeadersList = (ArrayList)listTempSub.get(0);
			tab13_4DataList= (ArrayList)listTempSub.get(1);
			header13_4Count= (Integer)listTempSub.get(2);
			
			
			listTemp = (ArrayList)list.get(13);
 			
			listTempSub = (ArrayList)listTemp.get(0);
			tab14_1HeadersList = (ArrayList)listTempSub.get(0);
			tab14_1DataList= (ArrayList)listTempSub.get(1);
			header14_1Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(1);
			tab14_2HeadersList = (ArrayList)listTempSub.get(0);
			tab14_2DataList= (ArrayList)listTempSub.get(1);
			header14_2Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(2);
			tab14_3HeadersList = (ArrayList)listTempSub.get(0);
			tab14_3DataList= (ArrayList)listTempSub.get(1);
			header14_3Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(3);
			tab14_4HeadersList = (ArrayList)listTempSub.get(0);
			tab14_4DataList= (ArrayList)listTempSub.get(1);
			header14_4Count= (Integer)listTempSub.get(2);

			
			listTemp = (ArrayList)list.get(14);
 			
			listTempSub = (ArrayList)listTemp.get(0);
			tab15_1HeadersList = (ArrayList)listTempSub.get(0);
			tab15_1DataList= (ArrayList)listTempSub.get(1);
			header15_1Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(1);
			tab15_2HeadersList = (ArrayList)listTempSub.get(0);
			tab15_2DataList= (ArrayList)listTempSub.get(1);
			header15_2Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(2);
			tab15_3HeadersList = (ArrayList)listTempSub.get(0);
			tab15_3DataList= (ArrayList)listTempSub.get(1);
			header15_3Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(3);
			tab15_4HeadersList = (ArrayList)listTempSub.get(0);
			tab15_4DataList= (ArrayList)listTempSub.get(1);
			header15_4Count= (Integer)listTempSub.get(2);

			
			listTemp = (ArrayList)list.get(15);
 			
			listTempSub = (ArrayList)listTemp.get(0);
			tab16_1HeadersList = (ArrayList)listTempSub.get(0);
			tab16_1DataList= (ArrayList)listTempSub.get(1);
			header16_1Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(1);
			tab16_2HeadersList = (ArrayList)listTempSub.get(0);
			tab16_2DataList= (ArrayList)listTempSub.get(1);
			header16_2Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(2);
			tab16_3HeadersList = (ArrayList)listTempSub.get(0);
			tab16_3DataList= (ArrayList)listTempSub.get(1);
			header16_3Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(3);
			tab16_4HeadersList = (ArrayList)listTempSub.get(0);
			tab16_4DataList= (ArrayList)listTempSub.get(1);
			header16_4Count= (Integer)listTempSub.get(2);

			listTempSub = (ArrayList)listTemp.get(4);
			tab16_5HeadersList = (ArrayList)listTempSub.get(0);
			tab16_5DataList= (ArrayList)listTempSub.get(1);
			header16_5Count= (Integer)listTempSub.get(2);
			
			
			listTempSub = (ArrayList)listTemp.get(5);
			tab16_6HeadersList = (ArrayList)listTempSub.get(0);
			tab16_6DataList= (ArrayList)listTempSub.get(1);
			header16_6Count= (Integer)listTempSub.get(2);
		
			listTempSub = (ArrayList)listTemp.get(6);
			tab16_7HeadersList = (ArrayList)listTempSub.get(0);
			tab16_7DataList= (ArrayList)listTempSub.get(1);
			header16_7Count= (Integer)listTempSub.get(2);
			
			
			if(tab16_7HeadersList!=null && tab16_7HeadersList.size()>0){
			 	idx = 0;
			 	top5LineChart.append(xmlData.replaceAll("CHAT_TITLE", "TREND OF TOP 5 EXP/DEP"));
			 	top5LineChart.append("<categories>");
			 	for(int header = 1; header < tab16_7HeadersList.size(); header++){
			 		ColumnHeadersVb colHeadersVb = tab16_7HeadersList.get(header);
			 		top5LineChart.append("<category label='"+colHeadersVb.getCaption()+"' />");
			 	}
			 	top5LineChart.append("</categories>");
			 	if(tab16_7DataList !=null && tab16_7DataList.size() >0){
					for(ReportStgVb Vobj : tab16_7DataList){
						String color =  colors[idx];
						top5LineChart.append("<dataset seriesname='"+Vobj.getCaptionColumn1()+"' >");
						for(int lookp = 1; lookp <header16_7Count; lookp++){
							String value = ExcelExportUtil.findValue(Vobj, ExcelExportUtil.DATA_COL, lookp);
							top5LineChart.append("<set  value = '"+value+"'/>");
						}
						top5LineChart.append("</dataset>");
						idx++;
					}
			 	}
			 	top5LineChart.append("</chart>");
			 }
			//System.out.println(top5LineChart);
			
			listTemp = (ArrayList)list.get(16);
 			
			listTempSub = (ArrayList)listTemp.get(0);
			tab17_1HeadersList = (ArrayList)listTempSub.get(0);
			tab17_1DataList= (ArrayList)listTempSub.get(1);
			header17_1Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(1);
			tab17_2HeadersList = (ArrayList)listTempSub.get(0);
			tab17_2DataList= (ArrayList)listTempSub.get(1);
			header17_2Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(2);
			tab17_3HeadersList = (ArrayList)listTempSub.get(0);
			tab17_3DataList= (ArrayList)listTempSub.get(1);
			header17_3Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(3);
			tab17_4HeadersList = (ArrayList)listTempSub.get(0);
			tab17_4DataList= (ArrayList)listTempSub.get(1);
			header17_4Count= (Integer)listTempSub.get(2);			
			
			
			listTemp = (ArrayList)list.get(17);
			tab18_HeadersList = (ArrayList)listTemp.get(0);
			tab18_DataList= (ArrayList)listTemp.get(1);
			header18Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(18);
			tab19_HeadersList = (ArrayList)listTemp.get(0);
			tab19_DataList= (ArrayList)listTemp.get(1);
			header19Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(19);
 			
			listTempSub = (ArrayList)listTemp.get(0);
			tab20_1HeadersList = (ArrayList)listTempSub.get(0);
			tab20_1DataList= (ArrayList)listTempSub.get(1);
			header20_1Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(1);
			tab20_2HeadersList = (ArrayList)listTempSub.get(0);
			tab20_2DataList= (ArrayList)listTempSub.get(1);
			header20_2Count= (Integer)listTempSub.get(2);
			
			listTempSub = (ArrayList)listTemp.get(2);
			tab20_3HeadersList = (ArrayList)listTempSub.get(0);
			tab20_3DataList= (ArrayList)listTempSub.get(1);
			header20_3Count= (Integer)listTempSub.get(2);

			
			listTemp = (ArrayList)list.get(20);
 			
			listTempSub = (ArrayList)listTemp.get(0);
			tab21_1HeadersList = (ArrayList)listTempSub.get(0);
			tab21_1DataList= (ArrayList)listTempSub.get(1);
			header21_1Count= (Integer)listTempSub.get(2);
			
			
			if(tab21_1HeadersList!=null && tab21_1HeadersList.size()>0){
			 	idx = 0;
			 	tab21BarLineChart.append(xmlData.replaceAll("CHAT_TITLE", "TREND OF TOP 5 EXP/DEP"));
			 	tab21BarLineChart.append("<categories>");
			 	for(int header = 1; header < tab21_1HeadersList.size(); header++){
			 		ColumnHeadersVb colHeadersVb = tab21_1HeadersList.get(header);
			 		tab21BarLineChart.append("<category label='"+colHeadersVb.getCaption()+"' />");
			 	}
			 	tab21BarLineChart.append("</categories>");
			 	if(tab21_1DataList !=null && tab21_1DataList.size() >0){
			 		for(ReportStgVb Vobj : tab21_1DataList){
						if(idx<2){
							tab21BarLineChart.append("<dataset  seriesname='"+Vobj.getCaptionColumn1()+"' >");							
						}else{
							tab21BarLineChart.append("<dataset  seriesname='"+Vobj.getCaptionColumn1()+"' renderas='Line' >");
						}
							
						for(int lookp = 1; lookp <header21_1Count; lookp++){
							String value = ExcelExportUtil.findValue(Vobj, ExcelExportUtil.DATA_COL, lookp);
							tab21BarLineChart.append("<set  value = '"+value+"'/>");
						}
						tab21BarLineChart.append("</dataset>");
						idx++;
			 		}
			 	}
			 	tab21BarLineChart.append("</chart>");
			 }
			//System.out.println(tab21BarLineChart);

			
			listTempSub = (ArrayList)listTemp.get(1);
			tab21_2HeadersList = (ArrayList)listTempSub.get(0);
			tab21_2DataList= (ArrayList)listTempSub.get(1);
			header21_2Count= (Integer)listTempSub.get(2);
			
			
			listTemp = (ArrayList)list.get(21);
			tab22_HeadersList = (ArrayList)listTemp.get(0);
			tab22_DataList= (ArrayList)listTemp.get(1);
			header22Count= (Integer)listTemp.get(2);
			
			listTemp = (ArrayList)list.get(22);
			tab23_HeadersList = (ArrayList)listTemp.get(0);
			tab23_DataList= (ArrayList)listTemp.get(1);
			header23Count= (Integer)listTemp.get(2);
			
		}
	}
%>
<%!
public static String checkSignforNegative(double number){
	if(number <  0){
		return "negative";
	}else {
		return "positive";
	}
}
%>
<%!
public String findFormtTypeAndValue(List<RCReportFieldsVb> templateStgData, int rowNum,int colNum) {
	String resultData = "";
	for (int ctr = 0; ctr < templateStgData.size(); ctr++) {
		RCReportFieldsVb vObj = (RCReportFieldsVb) templateStgData.get(ctr);
		if (rowNum==Integer.parseInt(vObj.getRowId())
				&& colNum==Integer.parseInt(vObj.getColId())) {
			resultData = vObj.getRowStyle()+"-"+vObj.getValue1();
			break;
		}
	}
	return resultData;
}
public int findColSpan(List<RCReportFieldsVb> templateStgData, int rowNum,int colNum) {
	int resultData = 0;
	for (int ctr = 0; ctr < templateStgData.size(); ctr++) {
		RCReportFieldsVb vObj = (RCReportFieldsVb) templateStgData.get(ctr);
		if (rowNum==Integer.parseInt(vObj.getRowId())
				&& colNum==Integer.parseInt(vObj.getColId())) {
			resultData = vObj.getColSpanNum();
			break;
		}
	}
	return resultData;
}
%>
<script>
var action = "<%=actionType%>";
isReadOnlyScreen = true;
function disableKeyFields(val){}
function fnQuery(){
	var promptValu1 = $('#PR001_0').val();
	var promptValu2 = $('#PR083_1').val();
	document.getElementById('lstLeBook').value = promptValu1;
	document.getElementById('lstReportingDate').value = promptValu2;
	
	if (!stringHasValue(promptValu1)){
	//if($('#lstLeBook').val() == "-1"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "Please enter a value to Legal Vehicle", "error", '');
		return;
	}
	if (!stringHasValue(promptValu2) && promptValu2 == "-1"){
	//if($('#lstReportingDate').val() == "-1"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "Please enter a value to Date", "error", '');
		return;
	}
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
	var queryString='';
	queryString = $("#frmAlcoDashboard").serialize();
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryAlcoDashboard.html?'+queryString,
	 	 type: 'post',
	 	 beforeSend: function (){
    		    showProgressBar();
 	 	  },complete: function (){
 	 		var cenH=$('#center').parent().height()-40;
 	 			var top =$('#mrlFunction table').outerHeight();
 	 		    var rem= (cenH-top)-50;
 	 			
 	 		    $('.innerDiv').css('height',rem + "px");
	          	hideProgressBar();
	          	var t = setTimeout(function () { tabs.setActiveTab(0);}, 500);
	      },success: function(output) {
		 	 if(output!="" && output!="0"){
		 		  var el = document.createElement('div');
	              el.innerHTML = output;
				  for(idx = 1;  idx< 24; idx++){
		            $('#divTab'+idx).html($(el).find('#divTab'+idx).html());

		            //tabs.setActiveTab(idx);
				  }
				  tabs.setActiveTab(1);
				  $('#txtTab2HeaderCount').val($(el).find('#txtTab2HeaderCount').val());
				  
				 $('#tabsMpr').css('display','block');				  
			 	 $('img#btnExl').removeAttr('disabled');	
				 $('img#btnExl').css('cursor','pointer');	
				 $("img#btnExl").css("opacity", "1.0");
				 $('img#btnExl').css('display','block');
		      }else{
		 		 //$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
		      }
 			}
	  });
}
function fnClear(){
	fnSubmitForm("AlcoReport.htm","frmAlcoDashboard");
}
function fnExportExcel() {
	dataImage = [];
	tabs.setActiveTab(0);
	setTimeout(function(){
		document.getElementById('divTaab1').style.display = 'none';
		document.getElementById('dialog').style.display = 'block';
		document.getElementById('dialog_overlay').style.display = 'block';
		document.getElementById('dialog_overlay').style.opacity = '0.9';
		setTimeout(function(){
			moveImagestoArray('chart1Div', '1000');
		},100);
/* 		setTimeout(function(){
			moveImagestoArray('divChar2', '1000');
		},100);
		setTimeout(function(){
			moveImagestoArray('divChar3', '1000');
		},100); */
	},1000);
 	setTimeout(function(){
		tabs.setActiveTab(2);
	},2000);
	setTimeout(function(){
		document.getElementById('gridTableTr').style.display = 'none';
		setTimeout(function(){
			moveImagestoArray('chart31Div', '1000');
		},100);
  		setTimeout(function(){
			moveImagestoArray('chart32Div', '1000');
		},100);
	},3000);
 	setTimeout(function(){
		tabs.setActiveTab(20);
	},5000);
	setTimeout(function(){
		document.getElementById('hideDive21').style.display = 'none';
		setTimeout(function(){
			moveImagestoArray('chartDiv21', '650');
		},200);
	},7000);
	
	setTimeout(function(){
		downloadMprExcel(dataImage);
	},12000);
	document.getElementById('dialog').style.display = 'none';
	document.getElementById('dialog_overlay').style.display = 'none';
	document.getElementById('dialog_overlay').style.opacity = '0.3';
}
function moveImagestoArray(divId, chartWidth){
	if ($("#"+divId+" svg").length > 0){	
	$("#"+divId+" svg").each(function(){
		var chartContainer = $(this).parent().parent().get(0)
		var chartDoc = chartContainer.ownerDocument;
		var img = chartDoc.createElement('img');
		img.src = getImgData(chartContainer, chartWidth);
	});
	}
	html2canvas($('#'+divId),{
		onrendered: function (canvas) {
			dataIMG ="";
			dataIMG = canvas.toDataURL("image/png"); 
			dataImage.push(dataIMG);
		} 			   
	});
}
function getImgData(chartContainer, chartWidth) {
    var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;	   
    var svg = chartArea.innerHTML;
    	svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");
    var chartDoc = chartContainer.ownerDocument;
    var canvas = chartDoc.createElement('canvas');
    canvg(canvas, svg);
	var imgData1 = canvas.toDataURL('image/png');
	//$("<img src='"+imgData1+"' id='SVGimgID' alt='' style='display:block; position:relative;' />" ).insertBefore(chartContainer);
	$("<img src='"+imgData1+"' id='SVGimgID' alt='' style='width:"+chartWidth+"px'  />" ).insertBefore(chartContainer);    
return imgData1;   	 
}
function downloadMprExcel(getDataImage){
	var JSON0 = "";
	var JSON1 = "";
	var JSON2 = "";
	var JSON3 = "";
	var JSON4 = "";
	debugger;
	if (getDataImage[0] !="" && getDataImage[0] !="undefined" && getDataImage[0] !=null ){JSON0=getDataImage[0];}
	if (getDataImage[1] !="" && getDataImage[1] !="undefined" && getDataImage[1] !=null ){JSON1=getDataImage[1];}
	if (getDataImage[2] !="" && getDataImage[2] !="undefined" && getDataImage[2] !=null ){JSON2=getDataImage[2];}
	if (getDataImage[3] !="" && getDataImage[3] !="undefined" && getDataImage[3] !=null ){JSON3=getDataImage[3];}
	if (getDataImage[4] !="" && getDataImage[4] !="undefined" && getDataImage[4] !=null ){JSON4=getDataImage[4];}
	var queryString="";
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'csrfPreventionSalt='+saltToken;
	queryString=queryString+'&promptId='+title;
	queryString=queryString+'&JSONKey0='+JSON0;

	var promptValu1 = $('#Desc_PR001_0').val();
	var promptValu2 = $('#PR083_1 option:selected').text();
	var title = "ALCO Dashboard ["+promptValu1+"]["+promptValu2+"]";//$('#reportTitle').val();
	queryString=queryString+'&makerName='+promptValu1;
	queryString=queryString+'&reportSubject='+promptValu2;
	queryString=queryString+'&promptId='+title;
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "AlcoDashboardXlsExport.html?",
	    type: 'post',
	    cache: false,
	    data: {JSONKey0: JSON0,JSONKey1 : JSON1,JSONKey2 : JSON2,JSONKey3 : JSON3,JSONKey4 : JSON4,promptId: title,csrfPreventionSalt: saltToken},
	    beforeSend: function (){
	     showProgressBar();
	    },
	    complete: function (){
	     hideProgressBar();
			document.getElementById('divTaab1').style.display = 'inline-block';
			document.getElementById('gridTableTr').style.display = 'block';
			document.getElementById('hideDive21').style.display = 'block';
	       if($("#center img").length > 0){	
				$("#center img").each(function(){
					if($(this)[0].id =="SVGimgID"){ 
						$(this).remove();
					}
				});
			} 
	      
	       
	    },
		success: function (data, textStatus ){
	        var fileName = title+".xlsx";
	        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
		        $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				    type:"error"
				});
    	}  
 	});
}
function fnExportExcel1(){ 
	var queryString="";
	var promptValu1 = $('#Desc_PR001_0').val();
	var promptValu2 = $('#PR083_1 option:selected').text();
	var title = "ALCO Dashboard ["+promptValu1+"]["+promptValu2+"]";//$('#reportTitle').val();
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'csrfPreventionSalt='+saltToken;
	queryString=queryString+'&makerName='+promptValu1;
	queryString=queryString+'&reportSubject='+promptValu2;
	queryString=queryString+'&promptId='+title;
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "AlcoDashboardXlsExport.html?"+queryString,
	    type: 'post',
	    cache: false,
	    beforeSend: function (){
	     showProgressBar();
	    },
	    complete: function (){
	     hideProgressBar();
	    },
		success: function (data, textStatus ){
	        var fileName = title+".xlsx";
	        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
		        $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				    type:"error"
				});
    	}  
 	});
} 
</script>
<link href="css/ui.fancytree.css" rel="stylesheet"></link> 
<script src="js/jquery-ui.js"></script>
<script src="js/jquery.fancytree-all.js"></script>
<script src="FusionCharts/FusionCharts.js"></script>
<script src="js/ALCO.js"></script>
<link href="css/ALCO.css" rel="stylesheet"></link>
<form name="frmAlcoDashboard" id="frmAlcoDashboard">
	<input type="hidden" id="idSelectedStaffName" name="idSelectedStaffName" />
	<input type="hidden" id="popup" name="popup" />
	<input type="hidden" id="lstLeBook" name="makerName" value="<%=reportsWriterTempVb.getMakerName()%>" />
	<input type="hidden" id="lstReportingDate" name="verifierName" value="<%=reportsWriterTempVb.getVerifierName()%>"/>

	
	<div id="mrlFunction" style="height:auto;">
		 <%@include file="AlcoDashboardPrompts.jsp"%>
	</div>
	<div id="tabsMpr" style="display:none;margin-top:20px;">
		<div id="divTab1" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				1. Macro economic Outlook.
			</div>
			<%@include file="AlcoTab1.jsp"%>
		</div>
		<div id="divTab2" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				2. Master
			</div>
			<%@include file="AlcoTab2.jsp"%>
		</div>
		<div id="divTab3" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				2.1.GRAPHS
			</div>
			<%@include file="AlcoTab3.jsp"%>
		</div>
		<div id="divTab4" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left; padding-right: 400px">
				3. Rate spread - LCY
			</div>
			<%@include file="AlcoTab4.jsp"%>
		</div>
		<div id="divTab5" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;padding-right: 400px">
				4. Rate spread  FCY
			</div>
			<%@include file="AlcoTab5.jsp"%>
		</div>
		<div id="divTab6" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				5. Capital Mat LCY
			</div>
			<%@include file="AlcoTab6.jsp"%>
		</div>
		<div id="divTab7" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				6. Capital Mat USD
			</div>
			<%@include file="AlcoTab7.jsp"%>
		</div>
		<div id="divTab8" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				7. Assump
			</div>
			<%@include file="AlcoTab8.jsp"%>
		</div>
		<div id="divTab9" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				8.Liquidity-Cont
			</div>
			<%@include file="AlcoTab9.jsp"%>			
		</div>
		<div id="divTab10" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				9. Liquidity Behav NA
			</div>
			<%@include file="AlcoTab10.jsp"%>
		</div>
		<div id="divTab11" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle">
				10.  Liquidity USD
			</div>
			<%@include file="AlcoTab11.jsp"%>
		</div>
		<div id="divTab12" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				11.  Liquidity USD (2)
			</div>
			<%@include file="AlcoTab12.jsp"%>
		</div>
		<div id="divTab13" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				12. Rate Gap LCY
			</div>
			<%@include file="AlcoTab13.jsp"%>
		</div>
		<div id="divTab14" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				13. Rate Gap FCY 
			</div>
			<%@include file="AlcoTab14.jsp"%>
		</div>		
		<div id="divTab15" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				14. Sensitivity LCYE
			</div>
			<%@include file="AlcoTab15.jsp"%>
		</div>
		<div id="divTab16" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				15.TOPFIVE 
			</div>
			<%@include file="AlcoTab16.jsp"%>
		</div>
		<div id="divTab17" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" >
				16. Industry Conc
			</div>
			<%@include file="AlcoTab17.jsp"%>			
		</div>
		<div id="divTab18" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle">
				17.a. induT ON+OFF
			</div>
			<%@include file="AlcoTab18.jsp"%>
		</div>
		<div id="divTab19" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				17.b. induT ON+OFF (CREDIT)
			</div>
			<%@include file="AlcoTab19.jsp"%>
		</div>
		<div id="divTab20" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				18.portfolQ
			</div>
			<%@include file="AlcoTab20.jsp"%>
		</div>
		<div id="divTab21" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				18.a. CRD TREND
			</div>
			<%@include file="AlcoTab21.jsp"%>
		</div>
		<div id="divTab22" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				19.BenchMark Con
			</div>
			<%@include file="AlcoTab22.jsp"%>
		</div>
		<div id="divTab23" class="x-hide-display" style="margin: 5px; overflow:auto; height:500px;">
			<div id="dashboardTitle" style="float: left;">
				20. BenchMark (LCY+FCY)
			</div>
			<%@include file="AlcoTab23.jsp"%>
		</div>
	</div>
</form>
