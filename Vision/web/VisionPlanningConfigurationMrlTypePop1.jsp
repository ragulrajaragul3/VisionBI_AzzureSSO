<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionPlanningConfigurationVb"%>
<%@page import="com.vision.vb.PlanningLinesVb"%>
<%@page import="com.vision.vb.PlanningOucVb"%>
<%@page import="com.vision.vb.PlanningTabsVb"%>
<%@page import="com.vision.vb.BudgetForecastVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 3;
	int intDisplaySize     = 20;
	String actionType = "Clear";  
  	//String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	long intMaker = 0;
  	int pageSize = 20;
  	int vpRecordCount = 0;
  	HttpSession httpses = request.getSession();
  	ArrayList<PlanningTabsVb> planningTabsAC = null;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	VisionPlanningConfigurationVb visionPlanningConfigurationVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	//VisionPlanningConfigurationVb vObjMain = null;
	PlanningLinesVb selectPlanningLineVb = null;
	PlanningOucVb tmpPlanningOucVb = null;
	PlanningTabsVb planningTabTempVb = null;
	BudgetForecastVb tempBFVb = null;
	ArrayList budgetForecastAC = null;

	ArrayList statusArrayC1 = null;
	ArrayList recordIArrayC1 = null;
	ArrayList dataSourceArrayC = null;
	ArrayList monthArrayC = null;
	String stYear="";
	String pageData="";
	ArrayList<NumSubTabVb> templateArrayC = null;
	ArrayList statusAC = null;
	ArrayList recordAC = null;
	ArrayList oucTypeArrayC = null;
	ArrayList mrlAttrLevelArrayC = null;
	//ArrayList vpiDetailsArrayC = null;
	int intBalPopRecCount =0;
	int intOucPopRecCount =0;
	int intMrlPopRecCount =0;
	int intPopDisplaySize= 11;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	
	if(httpses.getAttribute("pageLoadValues") != null ){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
	     	oucTypeArrayC = (ArrayList) list.get(8);
			mrlAttrLevelArrayC = (ArrayList) list.get(5);
			intBalPopRecCount = oucTypeArrayC.size();
			pageData = (String) list.get(15);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		visionPlanningConfigurationVb = new VisionPlanningConfigurationVb();
		planningTabsAC = new ArrayList();
		PlanningTabsVb planningTabsVb= new PlanningTabsVb();
		planningTabsAC.add(planningTabsVb);
		visionPlanningConfigurationVb.setPlanningTabsList(planningTabsAC);
	}
	long totalRows = visionPlanningConfigurationVb.getTotalRows();
	intMaker = visionPlanningConfigurationVb.getMaker();
	int index = (visionPlanningConfigurationVb.getInternalStatus()==0 ? 1: visionPlanningConfigurationVb.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > visionPlanningConfigurationVb.getTotalRows() ? visionPlanningConfigurationVb.getTotalRows() : (index * pageSize)) + " of " + visionPlanningConfigurationVb.getTotalRows();
	
%>	
<script>		
var count2 = $("#gridtableID > #oucType > tr > td#ch > input[type='checkbox']:checked").length;	
</script>

<div class="wowwindow-controlbar">
	<div onclick="lightclosereviewmrlpopup(count2);" title="<message:message code="clickToClose"/>" style="cursor:pointer; padding-top: 0px !important;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="mRLLines" /></span>
	</div>
	<div class="slidingDivreviewpopup" style="display: block;border-color: #34549A;border-width: 3px;border-bottom-width: 3px;width:580px;padding-bottom: 0px !important;padding-top: 0px; !important;">
		<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="padding-bottom: 10px !important;padding-left: 10px; !important;padding-right: 0px !important;padding-top: 0px; !important;">
		   <tbody>
				<tr>
					<td id="tdID" nowrap><message:message code="mrlAttributeLevel" /></td>
					<td id="tdID">
						<select  class='chosen-select' name="lstMrl<%=pageData%>" id="lstMrl<%=pageData%>" style="width:188px;" onchange="fnMRLDataPop(<%=pageData%>)">
						<% for (Ctr = 0; Ctr < mrlAttrLevelArrayC.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) mrlAttrLevelArrayC.get(Ctr);
						if (visionPlanningConfigurationVb.getStartMonth().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
						</select>
				</td>
		  </tr>
  </tbody>
  </table>
  
   <table class="display1" id="gridtableID" style="width:560px;table-layout: fixed; overflow: hidden;">
			 <colgroup>
		        <col width="30px">
		        <col width="150px">
		        <col width="380px">
	   		 </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="mrlLine" /></th>
				<th class="ui-state-default" nowrap><message:message code="description" /></th>
			  </tr>
            </thead>
	        <tbody id="mrlLines">
	        
	        </tbody>
	        </table>

<table id="btnOnlyClose" border="0" align="center" width="100%">
  <tr>
    <td >
       <a href="#" style="width: 35px !important;" class="button approve" title="<message:message code="ok" />" onclick="fnMRLClose(count2)"><message:message code="ok" /></a>
    </td>
  </tr>
</table>

<div id="pag">

</div>

</div>
<script>


function fnSelectall(chkAllName){
	var checkSelect= $("#gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked");
	 if(checkSelect == true){
		 $("#gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked", true);
    }else{
		 $("#gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked", false);

    }
		var level=$('.slidingDivreviewpopup > #btnOnlyClose > tbody > tr > td > a').attr('data-click');

		
	 var hchose=document.getElementById('htxtSelectedMrlLines'+level+'').value;
	 $('#gridtableID > tbody > tr td#ch input[type="checkbox"]').each(function() {
	        if(checkSelect ==true){
				$(this).prop("checked", true);
	        }else{
	        	$(this).prop("checked", false);
	        }
		 });
		var countchecked = $("#mrlLines input[type=checkbox]:checked").length;
		var deflevel=document.getElementById('txtMRLLinesLevel'+level+'').value;
		var temlevel=document.getElementById('lstMrl'+level+'').value;
		
		if(deflevel==temlevel){
			if(hchose=="" && countchecked=="0"){
	 	 		document.getElementById('htxtSelectedMrlLines'+level+'').value=document.getElementById('htxtSelectedMrlLinesCl'+level+'').value;
			}
		}else{
			if(hchose=="" && countchecked=="0"){
				document.getElementById('htxtSelectedMrlLines'+level+'').value="";
			}
		}

   $('#gridtableID > tbody > tr td#ch input[type="checkbox"]').each(function() {
       if(checkSelect ==true){
			var cl=$(this).parent().attr('class');
			
			var tex=$('.balchk'+cl+'').text();

		
			var selMRLLines=document.getElementById('htxtSelectedMrlLines'+level+'').value;
			var y=new Array();
			if(selMRLLines!=""){
				y.push(selMRLLines);
			}
			y.push(tex);
		     
			document.getElementById('htxtSelectedMrlLines'+level+'').value=y;
		}else{
			var selMRLLines=document.getElementById('htxtSelectedMrlLines'+level+'').value;
			
			var y=new Array();
			if(selMRLLines!=""){
				y.push(selMRLLines);
			}
			
			y=y.join(',').split(',');
			var cl=$(this).parent().attr('class');
			
			var val=$('.balchk'+cl+'').text();
					
			var removeItem = val;
			
			y = jQuery.grep(y, function(value) {
			  return value != removeItem;
			});
			document.getElementById('htxtSelectedMrlLines'+level+'').value=y;
		}

	 });
	
}

function fnCheckMRL(ID,val){

	var level=$('.slidingDivreviewpopup > #btnOnlyClose > tbody > tr > td > a').attr('data-click');
	var selMRLLines=document.getElementById('htxtSelectedMrlLines'+level+'').value;

	var deflevel=document.getElementById('txtMRLLinesLevel'+level+'').value;
	var temlevel=document.getElementById('lstMrl'+level+'').value;
	if(deflevel==temlevel){
 	 	document.getElementById('htxtSelectedMrlLines'+level+'').value=document.getElementById('htxtSelectedMrlLinesCl'+level+'').value;
	}else{
		document.getElementById('htxtSelectedMrlLines'+level+'').value="";
	}
	
		if($('#'+ID+'').prop('checked')==true){
			var y=new Array();
			if(selMRLLines!=""){
				y.push(selMRLLines);
			}
			y.push(val);
			document.getElementById('htxtSelectedMrlLines'+level+'').value=y;
		}else{
			var y=new Array();
			if(selMRLLines!=""){
				y.push(selMRLLines);
			}
			y=y.join(',').split(',');
			
			var removeItem = val;
			y = jQuery.grep(y, function(value) {
			  return value != removeItem;
			});
			document.getElementById('htxtSelectedMrlLines'+level+'').value=y;
		}
}
		
function lightclosereviewmrlpopup(level){

	document.getElementById('lightcontentreviewpopup').style.display='none';
	document.getElementById('fadecontentreviewpopup').style.display='none';

	 if(stringHasValue(document.getElementById('htxtSelectedMrlLines'+level+'').value) && stringHasValue(document.getElementById('htxtSelectedMrlLinesCl'+level+'').value) ){
		$('#txtMRLLines'+level+'').prop('checked',true);
	 }else{
		$('#txtMRLLines'+level+'').prop('checked',false);
	 }
	 if(stringHasValue(document.getElementById('htxtSelectedMrlLines'+level+'').value) && stringHasValue(document.getElementById('htxtSelectedMrlLines'+level+'').value) ){
		 document.getElementById('htxtSelectedMrlLines'+level+'').value=document.getElementById('htxtSelectedMrlLinesCl'+level+'').value;
	 }else{
		 document.getElementById('htxtSelectedMrlLines'+level+'').value="";
	 }
	$('#commonOverlay').remove();	 
}

function fnMRLDataPop(rowLevel){
		var mrl=document.getElementById('lstMrl'+rowLevel+'').value;

		var balTypeTemp=document.getElementById('htxtSelectedBalTypes'+rowLevel+'').value;
		var bal = removeNum(balTypeTemp,'NA-I');    
		var bal1 = removeNum(bal,'NA-P');    
		var balrowLevel = removeNum(bal1,'NA-S');

		
		balrowLevel= balrowLevel.replace("5", "11"); 
		balrowLevel= balrowLevel.replace("6", "12"); 


		
	 	if(mrl=="0"){
			var query = "SELECT distinct T1.MRL_LINE, T1.MRL_DESCRIPTION FROM MRL_LINES T1, MRL_BALANCE_TYPES T2 WHERE MRL_STATUS = 0 AND T1.MRL_TYPE != 9999 AND T1.MRL_LINE = T2.MRL_LINE and T2.BAL_TYPE IN("+balrowLevel+")";
			var orderBy = " order by MRL_LINE"; 
		}else{
			var query = "select distinct mrl_attribute,(select MRL_ATTRIBUTE_SHORT_DESC from mrl_attributes t2 where t2.mrl_attribute = t1.mrl_attribute and t2.mrl_attribute_level = t1.mrl_attribute_level ) mrl_attribute_desc from mrl_narrow t1 where mrl_attribute_level = "+mrl+" and T1.source_type = 0 and T1.source_bal_type IN("+balrowLevel+") ";
			var orderBy = " order by MRL_ATTRIBUTE";
		}
		var queryString='';

	 	queryString=queryString+'&query='+query;
	 	queryString=queryString+'&orderByCond='+orderBy;
	  	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryMrlLevelVisionPlanningConfiguration.html?'+queryString,
		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
      		    showProgressBar();
   	 	 	},complete: function (){
		        hideProgressBar();
			},
		 	success: function(output) {
			 	 if(output!="" && output!="0"){
			 		     var out= output.split('@-:@');
					 	     $('#mrlLines').html(out[0]);
							 $('#lightcontentreviewpopup > .slidingDivreviewpopup > #gridtableID > #mrlLines').html(out[0]);
							 $('#pag').html(out[1]);
						var deflevel=document.getElementById('txtMRLLinesLevel'+rowLevel+'').value;
						var temlevel=document.getElementById('lstMrl'+rowLevel+'').value;

						if(deflevel==temlevel){
					 	 	document.getElementById('htxtSelectedMrlLines'+rowLevel+'').value=document.getElementById('htxtSelectedMrlLinesCl'+rowLevel+'').value;
						}else{
							document.getElementById('htxtSelectedMrlLines'+rowLevel+'').value="";
						}
				 	 	
					 	 	 var mrlLineValId = new Array();
						 	 var htxtdMrlLines=document.getElementById('htxtSelectedMrlLines'+rowLevel+'').value;
							 mrlLineValId.push(htxtdMrlLines);
					 		
						     $('#mrlLines > tr > td').each(function(){
								 var mrlLineVal=$(this).text();
								 var re = new RegExp("(^|,)" + mrlLineVal + "($|,)");
	
					    	 	   	 if(re.test(mrlLineValId)== true){
						    	 	   	 var clcheck=$(this).attr('class');
						    	 	   	 $('#'+clcheck+'').prop('checked',true);
					    	 	   	 }
					    	 });
						
				    	 
			      }else{
			 		  $('#mrlLines').html('<option value="-1">-select</option>');
			      }
				}
		  });
}


function fnMRLClose(level){
	
	var mrl=document.getElementById('lstMrl'+level+'').value;
	var selMRL=document.getElementById('htxtSelectedMrlLines'+level+'').value;
	
	var count = $("#gridtableID > #mrlLines > tr > td#ch > input[type='checkbox']:checked").length;
	if(count=="0" && selMRL==""){
	 showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectatleastonemrlTypes' javaScriptEscape='true' />", "error", '');
		return false;
	}
	  
	  document.getElementById("txtMRLLinesLevel"+level).value=mrl;

	  if(stringHasValue(document.getElementById('txtMRLLinesLevel'+level+'').value)){
			$('#txtMRLLines'+level+'').prop('checked',true);
		}
	  document.getElementById('htxtSelectedMrlLinesCl'+level+'').value=document.getElementById('htxtSelectedMrlLines'+level+'').value
		
  	 document.getElementById('lightcontentreviewpopup').style.display='none';
	 document.getElementById('fadecontentreviewpopup').style.display='none'; 
	 $('#commonOverlay').remove();   
}


function navPagePop1(d){
		var index = parseInt(document.getElementById("txtPopUpInternalStatus").value);
		if(index == 0)
			index = index + 1;
		index +=d;
		refreshDataProvider(index);	
	}
function refreshDataProvider(start){
		document.getElementById("txtCurrentPopPage").value = start;
		document.getElementById("txtPopUpInternalStatus").value = start;
	    if(ajx_req1){
		  	ajx_req1.abort(); 
	   	}
	   	var queryString = '';
	   	queryString=queryString+'currentPage='+start;
	   	queryString=queryString+'&totalRows='+document.getElementById("txtPopUpTotalrows").value;
	   	queryString=queryString+'&internalStatus='+start;

		var level=document.getElementById("mrlPopLevel").value;


		var balTypeTemp=$('#htxtSelectedBalTypes'+level+'').val();
		var str = removeNum(balTypeTemp,'NA-I');    
		var str1 = removeNum(str,'NA-P');    
		var balType = removeNum(str1,'NA-S');    
	   	var mrlrowLevel=document.getElementById('lstMrl'+level+'').value;


		document.getElementById('txtMRLLinesLevel'+level+'').value=mrlrowLevel;
		var balrowLevel=document.getElementById('htxtSelectedBalTypes'+level+'').value;
		var balrowLevelTemp=$('#htxtSelectedBalTypes'+level+'').val();
		var bal = removeNum(balTypeTemp,'NA-I');    
		var bal1 = removeNum(bal,'NA-P');    
		var balrowLevel = removeNum(bal1,'NA-S');

			balrowLevel= balrowLevel.replace("5", "11"); 
			balrowLevel= balrowLevel.replace("6", "12"); 
	 	if(mrlrowLevel=="0"){
			var query = "SELECT distinct T1.MRL_LINE, T1.MRL_DESCRIPTION FROM MRL_LINES T1, MRL_BALANCE_TYPES T2 WHERE MRL_STATUS = 0 AND T1.MRL_TYPE != 9999 AND T1.MRL_LINE = T2.MRL_LINE and T2.BAL_TYPE IN("+balrowLevel+") ";
			var orderBy=" order by MRL_LINE";
		}else{
			var query = "select distinct mrl_attribute,(select MRL_ATTRIBUTE_SHORT_DESC from mrl_attributes t2 where t2.mrl_attribute = t1.mrl_attribute and t2.mrl_attribute_level = t1.mrl_attribute_level ) mrl_attribute_desc from mrl_narrow t1 where mrl_attribute_level = "+mrlrowLevel+" and T1.source_type = 0 and T1.source_bal_type IN("+balType+") ";
			var orderBy=" order by MRL_ATTRIBUTE";
		}
	 	 
	queryString=queryString+'&query='+query;
	queryString=queryString+'&orderByCond='+orderBy;
	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryMrlLevelVisionPlanningConfiguration.html?'+queryString,
		  //  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryMrlVisionPlanningConfiguration.html?'+queryString,
			 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 	  success: function(output) {
				 	 if(output!=""){
					 	  var out= output.split('@-:@');
						  var v=$('#lightcontentreviewpopup > .slidingDivreviewpopup > #gridtableID > thead > tr > th:eq(0)').html();
					 	  $('#lightcontentreviewpopup > .slidingDivreviewpopup > #gridtableID > thead > tr > th:eq(0)').html(v);
					 	
					 	 $('#lightcontentreviewpopup > .slidingDivreviewpopup > #gridtableID > #mrlLines').html(out[0]);
					 	 $('#pag').html(out[1]);

					 	 var mrlLineValId = new Array();
					 	 var htxtdMrlLines=document.getElementById('htxtSelectedMrlLines'+level+'').value;
						 mrlLineValId.push(htxtdMrlLines);
				 		
					 	 
					     $('#mrlLines > tr > td').each(function(){
							 var mrlLineVal=$(this).text();

							 var re = new RegExp("(^|,)" + mrlLineVal + "($|,)");

				    	 	   	 if(re.test(mrlLineValId)== true){
					    	 	   	 var clcheck=$(this).attr('class');
					    	 	   	 $('#'+clcheck+'').prop('checked',true);
					    			 $("#gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked", true);
					    	 	   	 
				    	 	   	 }
				    	 });

					 	 
				      }else{
				 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
		 			}
			  });
	}
</script>	