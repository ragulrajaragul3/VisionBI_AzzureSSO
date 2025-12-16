<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.VcRGColumnMetadataVb"%>
<%@page import="com.vision.vb.VcReportGenerationVb"%>
<%@page import="com.vision.vb.VcReportGenDataDisplayVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String strResult = "";
  	String strSeverity = "S";
	VcReportGenerationVb vObjMain = null;
 	ArrayList<VcRGColumnMetadataVb> DataCondition = null;
	ArrayList reportDisplayAl =new ArrayList();
	ExceptionCode exceptionCode = null;
	int rowCount =0;
	int colCount =0;
	Object multiDataArr[][] = null;
	String multiStyleArr[][] =null;
	Object colHeader[] = null;
	List multiTabQuery =null;
	Map<String,String> scalingDisplayMap = null;
	if(request.getAttribute("VcListReportDisplay") != null){
		exceptionCode =(ExceptionCode)request.getAttribute("VcListReportDisplay");
		if(exceptionCode.getResponse() !=null){
			reportDisplayAl = (ArrayList)exceptionCode.getResponse();
		}
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		if(exceptionCode.getOtherInfo() !=null){
			vObjMain =(VcReportGenerationVb)exceptionCode.getOtherInfo();
		}
	}
	if(request.getAttribute("ScalingDisplayVal") != null){
		scalingDisplayMap = (Map<String,String>) request.getAttribute("ScalingDisplayVal");
	}
	String headerColor="";
	if(request.getAttribute("WidgetHeaderColor") != null){
		headerColor = (String) request.getAttribute("WidgetHeaderColor");
	}
%>
<%! public String toTitleCase(String input) {
    StringBuilder titleCase = new StringBuilder();
    boolean nextTitleCase = true;

    for (char c : input.toCharArray()) {
        if (Character.isSpaceChar(c)) {
            nextTitleCase = true;
        } else if (nextTitleCase) {
            c = Character.toTitleCase(c);
            nextTitleCase = false;
        }

        titleCase.append(c);
    }

    return titleCase.toString();
} 
public static boolean isNumeric(String str) {
  NumberFormat formatter = NumberFormat.getInstance();
  ParsePosition pos = new ParsePosition(0);
  formatter.parse(str, pos);
  return str.length() == pos.getIndex();
}
%>
<%if("S".equalsIgnoreCase(strSeverity)){%>
	<%if(!reportDisplayAl.isEmpty()){%>
		<%  String sty="white-space:nowrap;font-weight:bold;";
			if(ValidationUtil.isValid(headerColor)){
				sty ="white-space:nowrap;font-weight:bold;background-color:"+headerColor+" !important;background:none;border: 1px solid "+headerColor+" !important;";
			}else{
				headerColor="#006599";
			}
		
		for(int idx =0;idx <reportDisplayAl.size();idx++){
			multiTabQuery =(List)reportDisplayAl.get(idx);
			if (multiTabQuery != null && multiTabQuery.size()>0){
				rowCount = Integer.parseInt(String.valueOf(multiTabQuery.get(0)));
				colCount = Integer.parseInt(String.valueOf(multiTabQuery.get(1)));
				multiDataArr = new Object[rowCount][colCount];
				multiDataArr = (Object[][]) multiTabQuery.get(2);
				DataCondition =(ArrayList)multiTabQuery.get(3);
			}%>
			<div id="dddd" style="width: 100%; height: 100%;">
			  <table class="display" id="VcListgridtableID" style="color:#000 !important;">
				  <thead>
					  <tr>
						<%if(DataCondition!=null && DataCondition.size()>0){%>
							<%for(int hdrIndex=0;hdrIndex<DataCondition.size();hdrIndex++){%>
								<%if(DataCondition.get(hdrIndex).getColDisplayType().equalsIgnoreCase("Y")){
									String displayColumn = DataCondition.get(hdrIndex).getColName();
									displayColumn = toTitleCase(displayColumn.toLowerCase());
									if("M".equalsIgnoreCase(DataCondition.get(hdrIndex).getColAttributeType()) && DataCondition.get(hdrIndex).isScalingFactor()){
								    	 if(ValidationUtil.isValid(DataCondition.get(hdrIndex).getScalingProp()) && scalingDisplayMap.get(DataCondition.get(hdrIndex).getScalingProp())!=null)
								    		 displayColumn = displayColumn + " (" + scalingDisplayMap.get(DataCondition.get(hdrIndex).getScalingProp()) + ")";
								     }%>
									<th  class ="ui-state-default" style="<%=sty%>"><%=displayColumn%></th>
								<%}%>
							 <%}%>
						 <%}%>
					  </tr>
				</thead>
				<tbody>
				<%if(multiDataArr!=null && multiDataArr.length>0){
					ArrayList<String> subTotalColorAL = new ArrayList<String>();
					if(vObjMain.isSubTotalAvailable()){
						String subTotalColorStr = CommonUtils.randomColorToCountSpecified(Integer.parseInt((vObjMain.getSubTotalLevelCount()+1)));
						String[] subTotalColorArr = subTotalColorStr.split(",");
						for(String color : subTotalColorArr){
							subTotalColorAL.add(color);
						}
					}
					for(int rowIndex=0; rowIndex<multiDataArr.length; rowIndex++) {%>
						<%String cls="row2";
						if(rowIndex%2 ==0){
							cls="row1";
						}%>
						<tr class ="<%=cls%>" Style ="border:1px solid <%=headerColor%>;">
					        <%if(vObjMain.isSubTotalAvailable()){
					        	int multiDataLength = multiDataArr[rowIndex].length;
					        	VcReportGenDataDisplayVb vObjForSubTotal = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][multiDataLength-1];
					        	if(ValidationUtil.isValid(vObjForSubTotal.getDataToDisplay())){
					        		int levelIndex = 0;
					        		String dataVal = vObjForSubTotal.getDataToDisplay();
					        		String levelIndexStr = "";
					        		String totalDisplayValue = "";
					        		if(!dataVal.equalsIgnoreCase("G")){
					        			String[] dataValArr = dataVal.split("\\$\\@\\!");
						        		levelIndexStr = dataValArr[0];
						        		totalDisplayValue = "Total("+dataValArr[1]+")";
						        		levelIndex = Integer.parseInt(levelIndexStr);
					        		}else{
					        			levelIndex = Integer.parseInt(vObjMain.getSubTotalLevelCount()+1);
					        		}
						        	String 	styleStr = "background-color:#dfe8f6;text-align:left;padding:0px 5px;font-size:10px;font-family: 'Anonymous Pro';font-weight: bold;";
						        	for(int colIndex=0; colIndex<multiDataLength; colIndex++){
										if(DataCondition.get(colIndex).getColDisplayType().equalsIgnoreCase("Y")){
											VcReportGenDataDisplayVb vObjForDisplay = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][colIndex];
											String dat =(ValidationUtil.isValid(vObjForDisplay.getDataToDisplay()))?(vObjForDisplay.getDataToDisplay().equalsIgnoreCase("!!"))?totalDisplayValue:vObjForDisplay.getDataToDisplay():"";
									        if(isNumeric(dat))
									            styleStr = "background-color:#dfe8f6;text-align:right;padding:0px 5px;font-size:10px;font-family: 'Anonymous Pro';font-weight: bold;";
          						  %>
											<td id ="dataBoder" style="border-right:1px solid <%=headerColor%> !important;<%=ValidationUtil.isValid(styleStr)?styleStr:""%>" <%if(vObjForDisplay.isDrillDown()){%>onClick="drillDownClick(this);"<%}%> data-drillDownFlag='<%=vObjForDisplay.isDrillDown()%>' data-drillDownProp='<%=vObjForDisplay.getDrillDownProp()%>' data-ScalingFlag='<%=vObjForDisplay.isScalingFactor()%>' data-ScalingProp='<%=vObjForDisplay.getScalingProp()%>' data-groupBy='<%=vObjForDisplay.getGroupBy()%>' data-id='<%=DataCondition.get(colIndex).getColAttributeType()%>' nowrap><%=(ValidationUtil.isValid(vObjForDisplay.getDataToDisplay()))?(vObjForDisplay.getDataToDisplay().equalsIgnoreCase("!!"))?totalDisplayValue:vObjForDisplay.getDataToDisplay():""%></td>
										<%}%>
						        	<%}	
					        	}else{
					        		for(int colIndex=0; colIndex<multiDataArr[rowIndex].length; colIndex++){
										if(DataCondition.get(colIndex).getColDisplayType().equalsIgnoreCase("Y")){
											VcReportGenDataDisplayVb vObjForDisplay = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][colIndex];
											%>
											<td id ="dataBoder <%=DataCondition.get(colIndex).getColAttributeType()%>" style="padding:0px 5px;border-right:1px solid <%=headerColor%> !important;<%=ValidationUtil.isValid(vObjForDisplay.getStyleForData())?vObjForDisplay.getStyleForData():""%>" <%if(vObjForDisplay.isDrillDown()){%>onClick="drillDownClick(this);"<%}%> data-drillDownFlag='<%=vObjForDisplay.isDrillDown()%>' data-drillDownProp='<%=vObjForDisplay.getDrillDownProp()%>' data-ScalingFlag='<%=vObjForDisplay.isScalingFactor()%>' data-ScalingProp='<%=vObjForDisplay.getScalingProp()%>' data-groupBy='<%=vObjForDisplay.getGroupBy()%>'  data-id='<%=DataCondition.get(colIndex).getColAttributeType()%>' nowrap><%=ValidationUtil.isValid(vObjForDisplay.getDataToDisplay())?vObjForDisplay.getDataToDisplay():""%></td>
										<%}%>
							        <%}
					        	}
					        }else{
					        	for(int colIndex=0; colIndex<multiDataArr[rowIndex].length; colIndex++){
									if(DataCondition.get(colIndex).getColDisplayType().equalsIgnoreCase("Y")){
										VcReportGenDataDisplayVb vObjForDisplay = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][colIndex];%>
										<td id ="dataBoder <%=DataCondition.get(colIndex).getColAttributeType()%>" <%if("M".equalsIgnoreCase(DataCondition.get(colIndex).getColAttributeType())){%> style="padding:0px 5px;border-right:1px solid <%=headerColor%> !important;text-align:right;<%=ValidationUtil.isValid(vObjForDisplay.getStyleForData())?vObjForDisplay.getStyleForData():""%>" <%}else{%>style="padding:0px 5px;text-align:left;<%=ValidationUtil.isValid(vObjForDisplay.getStyleForData())?vObjForDisplay.getStyleForData():""%>"<%}%> style="padding:0px 5px;<%=ValidationUtil.isValid(vObjForDisplay.getStyleForData())?vObjForDisplay.getStyleForData():""%>" <%if(vObjForDisplay.isDrillDown()){%>onClick="drillDownClick(this);"<%}%> data-drillDownFlag='<%=vObjForDisplay.isDrillDown()%>' data-drillDownProp='<%=vObjForDisplay.getDrillDownProp()%>' data-ScalingFlag='<%=vObjForDisplay.isScalingFactor()%>' data-ScalingProp='<%=vObjForDisplay.getScalingProp()%>' data-groupBy='<%=vObjForDisplay.getGroupBy()%>'  data-id='<%=DataCondition.get(colIndex).getColAttributeType()%>' nowrap><%=ValidationUtil.isValid(vObjForDisplay.getDataToDisplay())?vObjForDisplay.getDataToDisplay():""%></td>
									<%}%>
						        <%}%>
				        	<%}%>
						</tr>
					<%}%>
				<%}%>
			<tbody>
		</table>

</div>
<%}}%>
<%}%>
