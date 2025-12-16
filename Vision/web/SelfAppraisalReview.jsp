<%@page import="com.vision.util.ValidationUtil"%>
<script type="text/javascript" src="js/popBox1.3.0.js"></script>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.SelfAppraisalReviewVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int kpiRecordCount = 0;
	int appraiserRecordCount = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	SelfAppraisalReviewVb vObjReviewVb = new SelfAppraisalReviewVb();
  	HttpSession httpses       = request.getSession();
  	ArrayList<SelfAppraisalReviewVb> selfAppraisalReviewList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	SelfAppraisalReviewVb vObjMain = new SelfAppraisalReviewVb();
	ArrayList statusArrayC = null;
	ArrayList appraiserArrayC = null;
	ArrayList kpiDetailsArrayC = null;
	ArrayList<NumSubTabVb> categoryAC = null;
	ArrayList<NumSubTabVb> subCategoryAC = null;
	ExceptionCode exceptionCode = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			exceptionCode  = (ExceptionCode) list.get(1);
			vObjMain = (SelfAppraisalReviewVb)exceptionCode.getOtherInfo();
			vObjReviewVb = (SelfAppraisalReviewVb)exceptionCode.getOtherInfo();
			kpiDetailsArrayC = (ArrayList)exceptionCode.getResponse();
			appraiserArrayC = (ArrayList) list.get(2);
			categoryAC = (ArrayList) list.get(3);
			subCategoryAC = (ArrayList) list.get(4);
			if(list.size() > 5){
				kpiDetailsArrayC = (ArrayList)list.get(5);
			}
			
		}
		if(kpiDetailsArrayC!=null){
			kpiRecordCount = kpiDetailsArrayC.size();
		}
		appraiserRecordCount = appraiserArrayC.size();
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		//vObjMain = (SelfAppraisalReviewVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		selfAppraisalReviewList = (ArrayList)exceptionCode.getResponse();
		//kpiDetailsArrayC = (ArrayList)exceptionCode.getResponse();
		appraiserArrayC = (ArrayList)exceptionCode.getRequest(); 
		if(selfAppraisalReviewList!=null){
			intRecCount = selfAppraisalReviewList.size();
		}
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) + " of " + vObjMain.getTotalRows();
%>
<script>
$('#lightcontent').draggable({ handle: ".wowwindow-controlbar" });

screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isSelfAppraisalScreen = true;
window.history.forward(-1);
status = '<%=vObjMain.getProcessStatus()%>';
var ajx_req1;
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitFormLocal("clearSelfAppraisalReview.html","frmSelfAppraisalReview");
}
function createControls(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
           addControls(intIndex);
    }
}
function disableKeyFields(disableValue){}
function fnModify(){
	var kpiCount = document.frmSelfAppraisalReview.txtOffsetKpi.value;
	var appraiserCount = document.frmSelfAppraisalReview.txtOffsetAppraiser.value;
	for (intidx = 0 ; intidx < kpiCount ; intidx++){
		if(stringHasValue(document.getElementById('txtKpiId'+ intidx).value)){
			if(document.getElementById('txtReviewStatus'+ intidx).value == '0'){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertKpiStatus' javaScriptEscape='true' />", 'error', "txtReviewStatus"+ intidx);
				return false;
			}
			if(document.getElementById('txtReviewStatus'+ intidx).value == '2'){
				if(!stringHasValue(document.getElementById('txtComments'+intidx).value)){
					showAlert("<message:message code='comments' javaScriptEscape='true' />", "<message:message code='alertComments' javaScriptEscape='true' />", 'error', 'txtComments'+ intidx);
					return false;
				}		
			}
		}
	}
	for(intAppraiseridx = 0;intAppraiseridx < appraiserCount;intAppraiseridx++){
	tabskpi.setActiveTab(1);
		if(document.getElementById('txtAppriseeReviewStatus'+ intAppraiseridx ).value == '0'){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAppraiserStatus' javaScriptEscape='true' />", 'error', "txtAppriseeReviewStatus"+ intAppraiseridx);
			return false;
		}
		if(document.getElementById('txtAppriseeReviewStatus'+ intAppraiseridx ).value == '2'){
			if(!stringHasValue(document.getElementById('txtAppraiseReviewComments'+ intAppraiseridx).value)){
				showAlert("<message:message code='comments' javaScriptEscape='true' />", "<message:message code='alertComments' javaScriptEscape='true' />", 'error', 'txtAppraiseReviewComments'+ intAppraiseridx);		
				return false;
			}
		}
	}
	fnSubmitFormLocal("modifySelfAppraisalReview.html","frmSelfAppraisalReview");	
}
function fnDisplayPopUp(title,val){
	  		win = new Ext.Window({
		    closeAction: 'hide',
		    title: title,
		    contentEl:'Popupdiv1',
		    resizable: true,
		    bodyStyle: {
		        padding: '2px',
		        overflow: 'auto',
		    },
		    layout: 'fit',
		    plain: true,
		    modal:true,
		    width:500,
		    height: 300,
		    draggable:true
		});
        win.show(this);
        //$('#close_btn').on('Click'function(){win.hide(this);});
    	$('#Popupdiv1').html(val);
}
<%-- function addControls(intIndex){
    var strInnerHtml = "";
	var tableObj = document.getElementById("tabKpi");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='center';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center';

    td1.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtKpiSequence"+ intIndex + "' id='txtSequence"+ intIndex + "' value='' style='width:92%' size=150>";
    strInnerHtml = " <div id='tes'><select style='height :23px;width :100%' name='lstCategory"+ intIndex + "' id='lstCategory"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option disabled='disabled' value='-1'><message:message code="select" /></option>";
    <%for(NumSubTabVb numSubTabVb: categoryAC){
					if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
						%><%=numSubTabVb.getDescription().trim()%>
				<%}}%>
    strInnerHtml = strInnerHtml + " </select></div>";
    td2.innerHTML= strInnerHtml;
    strInnerHtml = " <div id='tes'><select style='height :23px;width :100%' name='lstSubCategory"+ intIndex + "' id='lstSubCategory"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option disabled='disabled' value='-1'><message:message code="select" /></option>";
    <%for(NumSubTabVb numSubTabVb: categoryAC){
					if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
						%><%=numSubTabVb.getDescription().trim()%>
				<%}}%>
    strInnerHtml = strInnerHtml + " </select></div>";
    td3.innerHTML= strInnerHtml;
    
    td4.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtKpiId"+ intIndex + "' id='txtKpiId"+ intIndex + "' value='' style='width:150px' size=150>";
    td5.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtKpiIdDescription"+ intIndex + "' id='txtKpiIdDescription"+ intIndex + "' value='' style='width:96%' size=150>";
    td6.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtWeightage"+ intIndex + "' id='txtWeightage"+ intIndex + "' value='' style='width:92%' size=150>";
    td7.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtDisplayTarget"+ intIndex + "' id='txtDisplayTarget"+ intIndex + "' value='' style='width:92%' size=150>";
    td8.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtComments"+ intIndex + "' id='txtComments"+ intIndex + "' value='' style='width:97%' size=150>";

    strInnerHtml = " <div id='tes'><select style='height :23px;width :98%' name='txtReviewStatus"+ intIndex + "' id='txtReviewStatus"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < statusArrayC.size(); intidx++){%>
    	<%NumSubTabVb numSubTabVb = (NumSubTabVb) statusArrayC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=numSubTabVb.getNumSubTab()%>' ><%=numSubTabVb.getDescription()%></option>";
    <%}%>
    strInnerHtml = strInnerHtml + " </select></div>";
	td9.innerHTML= strInnerHtml;

	e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
 } --%>
function createControls1(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
           addControls1(intIndex);
    }
    
    for(intIndex = 0; intIndex < intVal; intIndex++){
       
        if(intIndex==0){
        	 addControls1(intIndex);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#tabAppraiser > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
    
    
}
function fnOpenComments(commentIndex,kpi){
	document.getElementById('lightcontent').style.display='block';
	if(kpi == true){
		$('#lightcontent > #btnSaveClose > table > tbody > tr > td > div#imgSave1 > a').attr('onClick', 'fnCloseComments('+commentIndex+',true)');
		document.getElementById('txtCommentsPop').value = document.getElementById('txtComments'+commentIndex+'').value;
	}else{
		$('#lightcontent > #btnSaveClose > table > tbody > tr > td > div#imgSave1 > a').attr('onClick', 'fnCloseComments('+commentIndex+',false)');
		document.getElementById('txtCommentsPop').value = document.getElementById('txtAppraiseReviewComments'+commentIndex+'').value;
	}
	 
}
function fnCloseComments(commentIndex,kpi){
	document.getElementById('lightcontent').style.display='none';
	if(kpi == true){
		document.getElementById('txtComments'+commentIndex+'').value=document.getElementById('txtCommentsPop').value;
	}else{
		document.getElementById('txtAppraiseReviewComments'+commentIndex+'').value=document.getElementById('txtCommentsPop').value;
	}
	document.getElementById('txtCommentsPop').value="";
}
function lightDailog1PopClose(){
	document.getElementById('lightcontent').style.display='none';
}
function addControls1(intIndex){
    var strInnerHtml = "";
	var tableObj = document.getElementById("tabAppraiser");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='left';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='left';

    td1.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtRoutingSequence"+ intIndex + "' id='txtRoutingSequence"+ intIndex + "' value='' style='width:91%' size=150>";
    td2.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtAppraiserId"+ intIndex + "' id='txtAppraiserId"+ intIndex + "' value='' style='width:96%' size=150>";
    td3.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtAppraiserName"+ intIndex + "' id='txtAppraiserName"+ intIndex + "' value='' style='width:97.5%' size=150>";
    td4.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtAppraiserDesgn"+ intIndex + "' id='txtAppraiserDesgn"+ intIndex + "' value='' style='width:98%' size=150>";
    td5.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtAppraiserWeightage"+ intIndex + "' id='txtAppraiserWeightage"+ intIndex + "' value='' style='width:96%' size=150>";
    td6.innerHTML= "<input class='x-form-text x-form-field' readonly='readonly' type='text' name='txtAppraiseReviewComments"+ intIndex + "' ondblclick='fnOpenComments("+intIndex+",false);fnPopDrag();' id='txtAppraiseReviewComments"+ intIndex + "' value='' style='width:96.5%' size=150>";

    strInnerHtml = "<select class='chosen-select' style='width : 100%' name='txtAppriseeReviewStatus"+ intIndex + "' id='txtAppriseeReviewStatus"+ intIndex + "' size=1>";
    /* strInnerHtml = strInnerHtml + " <option value=''></option>"; */
    
    <%if(statusArrayC != null){ 
    for (int intidx = 0; intidx < statusArrayC.size(); intidx++){%>
    	<%NumSubTabVb numSubTabVb = (NumSubTabVb) statusArrayC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=numSubTabVb.getNumSubTab()%>' ><%=numSubTabVb.getDescription()%></option>";
    <%}}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtMakerAppraiser" + intIndex + "' id = 'txtMakerAppraiser" + intIndex + "'> ";
	td7.innerHTML= strInnerHtml;

	e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#tabAppraiser > tbody > tr#'+intIndex+'').length > 0){
			$('#tabAppraiser > tbody > tr#'+intIndex+'').html(td1);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td2);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td3);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td4);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td5);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td6);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td7);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}
 }
}
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	document.frmSelfAppraisalReview.action="selfAppraisalReview.html";
	document.frmSelfAppraisalReview.submit();
}
var tabskpi;
$(document).ready(function() {
	if(document.getElementById('txtDefinitionId').value!=''){
		/* setReadonlyProfile('','QueryModify','','','','',''); */
	}
	if(document.getElementById('txtDefinitionId').value==''){
		/* setReadonlyProfile('','QueryResults','','','','',''); */
	}
	if($('#txtActionType').val()== 'Modify'){
		/* setReadonlyProfile('','QueryResults','','','','',''); */
	}
	if($('#txtProcessStatus').val() != 1){
		$('#process1Div').attr('hidden','hidden');
		$('#process1Div').css('display','none');
		/* setReadonlyProfile('','QueryResults','','','','',''); */
	}
	tabskpi = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'kpiTab', title: '<message:message code="kpi" />',id:'tab1'},
            {contentEl:'appraiserTab', title: '<message:message code="appraiser" />',id:'tab2'}
        ]
    });
	var tabs;
	document.getElementById('tabs1').style.display='block';
	if($('#txtProcessStatus').val() != 1){
		if($('#txtProcessStatus').val() == 6){
			 tabs = new Ext.TabPanel({
		        renderTo: 'tabs2',
		        width:'100%',
		        activeTab: 0,
		        margin:'10 0 0 10',
		        frame:true,
		        defaults:{autoHeight: true},
		        items:[
		            {contentEl:'kpiRating', title: '<message:message code="kpi" />',id:'tab1'},
		            {contentEl:'recommendations', title: '<message:message code="recommendations" />',id:'tab2'},
		        ]
		    });
		    /* activeGridComplete("3"); */
	    }else{
	    	 tabs = new Ext.TabPanel({
		        renderTo: 'tabs2',
		        width:'100%',
		        activeTab: 0,
		        margin:'10 0 0 10',
		        frame:true,
		        defaults:{autoHeight: true},
		        items:[
		            {contentEl:'kpiRatingFinal', title: '<message:message code="kpi" />',id:'tab4'},
		            {contentEl:'appraiserRatingTab', title: '<message:message code="appraiser" />',id:'tab3'},
		        ]
		    });
		    /* activeGridComplete("2"); */
	    }
		document.getElementById('tabs2').style.display='block';
	}
		/* tabs.getItem('tab3').on('activate', function(){
		    activeGridComplete("2");
		 }); */
	 
 	if(!stringHasValue($('#txtStaffId').val())){
		$('#process2Div').css('display','none');
		$('#process2Div').attr('hidden','hidden');
	}
	
 	if($('#txtActionType').val()== 'Modify'){
 		tabskpi.getItem('tab1').disable();
 		tabskpi.getItem('tab2').disable();
	}
});
function activeGridComplete(gridID){

	var cenH=$('#center').parent().height();

	if(gridID=="2"){
		gridID="gridtableID";
		
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
	if($('#tableID').length>0){
		tabH=$('#tableID').height()+22;
	}
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	if($('#divMakerVerifier')){
		pagH=$('#divMakerVerifier').height();
	}
	if($('.display > thead > tr').length>0){
		disTabH=$('.display > thead > tr').height();
	}
	
		var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
		var maxH=(dataH/cenH)*100;
		var maxDataH=(maxH/100)*cenH;
		table= $('#process2Div > #kpiRatingFinal > #'+gridID+'').dataTable( {
			"scrollY":""+dataH+"px",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "100%",
			"sScrollXInner": "100%",
	        "columns": [
	              { width: "4%" },
	              { width: "12%" },
	              { width: "12%" },
	              { width: "8%" },
	              { width: "20%" },
	              { width: "8%" },
	              { width: "8%" }
	              ]
		}); 
		/* table= $('#appraiserRatingTab > #'+gridID+'').dataTable( {
			"scrollY":""+dataH+"px",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "100%",
			"sScrollXInner": "100%",
	        "columns": [
	              { width: "4%" },
	              { width: "12%" },
	              { width: "18%" },
	              { width: "10%" },
	              { width: "10%" }
	              ]
		}); */
		  if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
		  }
		  		 table.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	
	}else if(gridID=="3"){
		gridID="gridtableIDFinal";
			
		var mvH=0;
		var pagH=0;
		var disTabH=0;
		var tabH=0;
		var actH=0;
		
		if($('#tableID').length>0){
			tabH=$('#tableID').height()+22;
		}
		if($('#divMakerVerifierInner').length>0){
			mvH=$('#divMakerVerifierInner').height();
		}
		if($('#divMakerVerifier')){
			pagH=$('#divMakerVerifier').height();
		}
		if($('.display > thead > tr').length>0){
			disTabH=$('.display > thead > tr').height();
		}
		
			var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
			var maxH=(dataH/cenH)*100;
			var maxDataH=(maxH/100)*cenH;
			
			table= $('#kpiRating > #'+gridID+'').dataTable( {
				"scrollY":""+dataH+"px",
				"scrollCollapse": true,
				"paging": false,
				"searching": false,
				"info": false,
				"ordering": false,
				"destroy": false,
				"sScrollX": "100%",
				"sScrollXInner": "150%",
		        "columns": [
		              { width: "4%" },
		              { width: "12%" },
		              { width: "12%" },
		              { width: "8%" },
		              { width: "20%" },
		              { width: "8%" },
		              { width: "8%" }
		              ]
			});
			  if($('.dataTables_scrollBody').length>0){
			    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
			  }
			  		 table.fnAdjustColumnSizing(false);
				 var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	}
}
function enableFormItems(booleanValue){
	var limit = document.frmSelfAppraisalReview.elements.length;
	for (i=0;i<limit;i++) {
		document.frmSelfAppraisalReview.elements[i].disabled = booleanValue;
	}
}
function fnSubmitFormLocal(action, formId){
	disableKeyFields(false);
	var queryString='';
	queryString = $("#"+formId).serialize();
	if(ajx_req1){
		ajx_req1.abort();
	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
	 		if(!Ext.getCmp('west-panel').collapsed){
	 			Ext.getCmp('west-panel').toggleCollapse();
	 		}
	 		if(document.getElementById('txtDefinitionId').value!=''){
				/* setReadonlyProfile('','QueryModify','','','','',''); */
			}
			if(document.getElementById('txtDefinitionId').value==''){
				/* setReadonlyProfile('','QueryResults','','','','',''); */
			}
			if($('#txtActionType').val()== 'Modify'){
				/* setReadonlyProfile('','QueryResults','','','','',''); */
			}
			if($('#txtProcessStatus').val() != 1){
				$('#process1Div').attr('hidden','hidden');
				$('#process1Div').css('display','none');
				/* setReadonlyProfile('','QueryResults','','','','',''); */
			}
      		hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		      }
			} 
	  });
}
</script>
<form method="POST" name="frmSelfAppraisalReview" id="frmSelfAppraisalReview">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" id="txtActionType" value="<%=actionType%>"/>
	<input type="hidden" name="txtKpiRecordCount" value="<%=kpiRecordCount%>"/>
	<input type="hidden" name="txtAppraiserRecordCount" value="<%=appraiserRecordCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="txtOffsetKpi" value="<%=kpiDetailsArrayC!=null?kpiDetailsArrayC.size():""%>">
	<input type= "hidden" name="txtOffsetAppraiser" value="<%=appraiserArrayC!=null?appraiserArrayC.size():""%>">
	<input type= "hidden" name="txtProcessStatus" id="txtProcessStatus" value="<%=vObjMain.getProcessStatus()%>">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>	
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" /></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 140px; text-transform: uppercase" 
				maxlength="2" readonly="readonly" id="txtCountry" value="<%=vObjMain.getCountry()!=null?vObjMain.getCountry():""%>">
			</td>
			<td><message:message code="leBook" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 300px;"
				readonly="readonly" id="txtLeBook" value="<%=vObjMain.getLeBook()!=null?vObjMain.getLeBook():""%>">
			</td>
			<td><message:message code="definitionId" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="definitionId" style="width: 140px;text-align: left;"
				id="txtDefinitionId" readonly="readonly" value="<%=vObjMain.getDefinitionId()!=null?vObjMain.getDefinitionId():""%>">
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="staffId" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="staffId" style="width: 140px;text-align: left;"
				id="txtStaffId" readonly="readonly" value="<%=vObjMain.getStaffId()!=null?vObjMain.getStaffId():""%>">
			</td>
			<td id="tdID"><message:message code="staffName" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="staffName" style="width: 300px;text-align: left;"
				id="txtStaffName" readonly="readonly" value="<%=vObjMain.getStaffName()!=null?vObjMain.getStaffName():""%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID"><message:message code="versionId" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="versionId" style="width: 140px;text-align: left;"
				id="txtVersionId" readonly="readonly" value="<%=vObjMain.getVersionId()!=null?vObjMain.getVersionId():""%>">
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="versionName" style="width: 300px;text-align: left;"
				id="txtVersionName" readonly="readonly" value="<%=vObjMain.getVersionName()!=null?vObjMain.getVersionName():""%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID"><message:message code="assessmentPeriodFrom" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="periodStart" style="width: 140px;text-align: left;"
				id="txtPeriodStart" readonly="readonly" value="<%=vObjMain.getPeriodStart()!=null?vObjMain.getPeriodStart():""%>">
			</td>
			<td id="tdID"><message:message code="to" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="periodEnd" style="width: 300px;text-align: left;"
				id="txtPeriodEnd" readonly="readonly" value="<%=vObjMain.getPeriodEnd()!=null?vObjMain.getPeriodEnd():""%>">
			</td>			
		</tr>	
	</table>
	<br>
	<br>
	<div id="process1Div">      
	<div id="tabs1" style="display:none;">
	<div id="kpiTab" class="x-hide-display" style="width: 100%">
	<table class="display" id="gridtableID" border=0 width="100%;" style="overflow: hidden;border-left:2px solid #dfe8f6 !important;border: 1px solid #CCCCCC;margin-right: 10px;">
	  <thead>
	  <tr>
       	<th style="width: 3%;" class="ui-state-default" nowrap><message:message code="siNo"/></th>
       	<th style="width: 18%;" class="ui-state-default" nowrap><message:message code="category"/></th>
		<th style="width: 18%;" class="ui-state-default" nowrap><message:message code="subCategory"/></th>
		<th style="width: 7%;" class="ui-state-default" nowrap><message:message code="kpiId"/></th>
		<th style="width: 20%;" class="ui-state-default" nowrap><message:message code="kpiDescription"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="weightage"/></th>
		<th style="width: 9%;" class="ui-state-default" nowrap><message:message code="Target/Range"/></th>
		<th class="ui-state-default" nowrap><message:message code="comments"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="status"/></th>
 	 </tr>
 	 </thead>
 	 <tbody>
 	 <%if(kpiDetailsArrayC!=null){
 	 	int	 size=kpiDetailsArrayC.size();
 	 	 for(Ctr = 0; Ctr < size; Ctr++){
 	 	 vObjMain = (SelfAppraisalReviewVb)kpiDetailsArrayC.get(Ctr);%>
 	 	 <tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
 	 	 <td id="t"  style="padding-left: 5px;">
			<%=vObjMain.getSequence()!=null?vObjMain.getSequence():""%>
		 </td>
		 <%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
		<td id="t" style="padding-left: 5px">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<%}else{%>
		<td id="t" style="font-weight: bold !important;padding-left: 5px">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<%} %>
		<td id="t" style="padding-left: 5px">
			<%for(NumSubTabVb numSubTabVb: subCategoryAC){
				if (vObjMain.getSubCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<td id="t" style="padding-left: 5px">
			<%=vObjMain.getKpiId()!=null?vObjMain.getKpiId():""%>
		 </td>
		 <td id="t" style="padding-left: 5px">
			<%=vObjMain.getKpiIdDescription()!=null?vObjMain.getKpiIdDescription():""%>
		 </td>
		 <%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<td id="t" style="text-align: right">
				<a id="aID" style="text-align: right"><%=vObjMain.getWeightage()!=null?vObjMain.getWeightage():""%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right">
				<a id="aID" style="text-align: right;font-weight: bold !important;"><%=(vObjMain.getWeightage()!=null) && (!vObjMain.getWeightage().equalsIgnoreCase("0.00"))?vObjMain.getWeightage():""%></a>
			</td>
		<%} %>
		<td id="t" style="text-align: right;">
			<a id="aID" style="text-align: right"><%=(vObjMain.getDisplayTarget())!=null?vObjMain.getDisplayTarget():""%></a>
		</td>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){%>
			<td id="t" style="text-align: right;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="txtComments<%=Ctr%>" style="width: 140px;text-align: left;"
					id="txtComments<%=Ctr%>" ondblclick="fnOpenComments(<%=Ctr%>,true);fnPopDrag();" readonly="readonly" value="<%=vObjMain.getComments()!=null?vObjMain.getComments():""%>"> 
			</td>
		<%}else{%>
			<td id="t" style="text-align: right;">
			</td>
		<%}%>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){%>
			<td id="t" style="text-align: right;">
			<select class='chosen-select' name="txtReviewStatus<%=Ctr%>" id="txtReviewStatus<%=Ctr%>" style="width:100%;">
	       		<% for (int bal = 0; bal < statusArrayC.size(); bal++){
				vObjNumTab = (NumSubTabVb) statusArrayC.get(bal);
				if (vObjMain.getReviewStatus()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right;">
			</td>
		<%}%>
		<%-- <input name="txtReviewStatus<%=Ctr%>" type="hidden" value="<%=vObjMain.getReviewStatus()%>"> --%>
		<input name="txtKpiId<%=Ctr%>" id="txtKpiId<%=Ctr%>" type="hidden" value="<%=vObjMain.getKpiId()%>">
		<input name="txtMakerName<%=Ctr%>" id="txtMakerName<%=Ctr%>" type="hidden" value="<%=vObjMain.getMakerName()%>">
		</tr>
		<%}}
		if(kpiRecordCount < 21){
	  Ctr = Ctr+2;
	  for(; Ctr<=intDisplaySize; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	  	<td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %> 
 	 </tbody>
 	 </table>
</div>
<%-- <script>
<%if (actionType.equalsIgnoreCase("Clear") == true && kpiDetailsArrayC.size() > 0 ){%>
	document.frmSelfAppraisalReview.txtOffsetKpi.value = <%=kpiDetailsArrayC.size()%>
	<%int intidx = 0;
	if(vObjMain.getComments()==null){
		vObjMain.setComments("");
	}
	for(int i=0;i<kpiDetailsArrayC.size();i++){
	vObjMain = (SelfAppraisalReviewVb)kpiDetailsArrayC.get(i);%>
	
	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		addControls(<%=intidx%>);
         document.getElementById("txtSequence"+<%=intidx%>).value="<%=vObjMain.getSequence()!=null?vObjMain.getSequence():""%>";
         document.getElementById("lstCategory"+<%=intidx%>).value="<%=vObjMain.getCategory()%>";
         document.getElementById("lstSubCategory"+<%=intidx%>).value="<%=vObjMain.getSubCategory()%>";
         document.getElementById("txtKpiId"+<%=intidx%>).value="<%=vObjMain.getKpiId()!=null?vObjMain.getKpiId():""%>";
         document.getElementById("txtKpiIdDescription"+<%=intidx%>).value="<%=vObjMain.getKpiIdDescription()!=null?vObjMain.getKpiIdDescription():""%>";
         document.getElementById("txtWeightage"+<%=intidx%>).value="<%=vObjMain.getWeightage()!=null?vObjMain.getWeightage():""%>";
         document.getElementById("txtDisplayTarget"+<%=intidx%>).value="<%=vObjMain.getDisplayTarget()!=null?vObjMain.getDisplayTarget():""%>";
         document.getElementById("txtComments"+<%=intidx%>).value="<%=vObjMain.getComments()!=null?vObjMain.getComments():""%>";
         document.getElementById("txtReviewStatus"+<%=intidx%>).value="<%=vObjMain.getReviewStatus()%>";
	<%intidx++;
	}
}else {%>
	createControls(1);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
$(function() {
	//var intCount = document.frmSelfAppraisalReview.htxtoffset.value;
});
</script> --%>
	<div id="appraiserTab" class="x-hide-display" style="width: 100%">
	<table id="tabAppraiser" class="display" border=0 width="100%">
	  <thead>
	  <tr>
       	<th style="width: 5%;" class="ui-state-default" nowrap><message:message code="siNo"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="appraiserId"/></th>
		<th style="width: 18%;" class="ui-state-default" nowrap><message:message code="appraiserName"/></th>
		<th style="width: 18%;" class="ui-state-default" nowrap><message:message code="designation"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="weightagePercnt"/></th>
		<th style="width: 12%;" class="ui-state-default" nowrap><message:message code="comments"/></th>
		<th style="width: 12%;" class="ui-state-default" nowrap><message:message code="status"/></th>
 	 </tr>
 	 </thead>
 	 <tbody></tbody> 
 	</table>
</div>
</div>
<script>
<%if (appraiserArrayC != null){
	if(appraiserArrayC.size() > 0){%>
	document.frmSelfAppraisalReview.txtOffsetAppraiser.value = <%=appraiserArrayC.size()%>
	<%int intAppraiseridx = 0;
	for(int i =0;i<appraiserArrayC.size();i++){
	vObjMain = (SelfAppraisalReviewVb)appraiserArrayC.get(i);%>
		addControls1(<%=intAppraiseridx%>);
         document.getElementById("txtRoutingSequence"+<%=intAppraiseridx%>).value="<%=vObjMain.getRoutingSequence()%>";
         document.getElementById("txtAppraiserId"+<%=intAppraiseridx%>).value="<%=vObjMain.getAppraiserId()%>";
         document.getElementById("txtAppraiserName"+<%=intAppraiseridx%>).value="<%=vObjMain.getAppraiserName()%>";
         document.getElementById("txtAppraiserDesgn"+<%=intAppraiseridx%>).value="<%=vObjMain.getAppraiserDesgn()%>";
         document.getElementById("txtAppraiserWeightage"+<%=intAppraiseridx%>).value="<%=vObjMain.getAppraiserWeightage()%>";
         document.getElementById("txtAppraiseReviewComments"+<%=intAppraiseridx%>).value="<%=vObjMain.getAppraiseReviewComments()!=null?vObjMain.getAppraiseReviewComments():""%>";
         document.getElementById("txtAppriseeReviewStatus"+<%=intAppraiseridx%>).value="<%=vObjMain.getAppriseeReviewStatus()%>";
         document.getElementById("txtMakerAppraiser"+<%=intAppraiseridx%>).value="<%=vObjMain.getMakerName()%>";
	<%intAppraiseridx++;
	}
	if(appraiserArrayC.size() < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#tabAppraiser > tbody').append('<tr id="<%=intRecCount-1%>" <%if((intRecCount+1)%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}}else {%>
	createControls1(10);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
</script>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmSelfAppraisalReview.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			var limit = document.frmSelfAppraisalReview.elements.length;
				for (i=0;i<limit;i++) {
					document.frmSelfAppraisalReview.elements[i].disabled = true;
				}
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
</script>
<%}%>
</div>
<div id="process2Div">
	<div id="tabs2" style="margin-top:20px;margin-left:10px;">
	<div id="kpiRating" class="x-hide-display">
		 <table class="display" id="gridtableIDFinal">
            <thead>
                <tr>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="category"/></th>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="subCategory"/></th>
				<th style="width:18%" class="ui-state-default" nowrap><message:message code="kpiDescription" /></th>
		        <th style="width:5%" class="ui-state-default" nowrap><message:message code="weightage" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="Target/Range" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="actualScore" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="computedWeightage" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="achievements" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="remarks" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="selfAppraisal" /></th>
                </tr>
            </thead>
	        <tbody>
	        <%if (kpiRecordCount > 0){
				for(Ctr=0; Ctr < kpiDetailsArrayC.size(); Ctr++){%>
				<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (SelfAppraisalReviewVb) kpiDetailsArrayC.get(Ctr);%>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
		<td id="t">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<%}else{%>
		<td id="t" style="font-weight: bold !important;">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<%} %>
		<td id="t">
			<%for(NumSubTabVb numSubTabVb: subCategoryAC){
				if (vObjMain.getSubCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getKpiIdDescription()!=null?vObjMain.getKpiIdDescription():""%></a>
		</td>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<td id="t" style="text-align: right">
				<a id="aID" style="text-align: right"><%=vObjMain.getWeightage()!=null?vObjMain.getWeightage():""%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right">
				<a id="aID" style="text-align: right;font-weight: bold !important;"><%=(vObjMain.getWeightage()!=null) && (!vObjMain.getWeightage().equalsIgnoreCase("0.00"))?vObjMain.getWeightage():""%></a>
			</td>
		<%} %>
		<td id="t" style="text-align: right;">
			<a id="aID" style="text-align: right"><%=(vObjMain.getDisplayTarget())!=null?vObjMain.getDisplayTarget():""%></a>
		</td>
		<td id="t" style="text-align: right">
			<a id="aID" style="text-align: right"><%=(vObjMain.getScore())!=null?vObjMain.getScore():""%></a>
		</td>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<td id="t" style="text-align: right">
				<a id="aID" style="text-align: right"><%=(vObjMain.getComputedWeightage())!=null?vObjMain.getComputedWeightage():""%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right">
					<a id="aID" style="text-align: right;font-weight: bold !important;"><%=(vObjMain.getComputedWeightage())!=null && (!vObjMain.getComputedWeightage().equalsIgnoreCase("0.00"))?vObjMain.getComputedWeightage():""%></a>
			</td>
		<%}%>
		<td id="t" title="<message:message code="doubleClick"/>">
			<a style="cursor: pointer;" id="aID" ondblclick="fnDisplayPopUp('<message:message code="achievements"/>','<%=(vObjMain.getAchievements())!=null?vObjMain.getAchievements():""%>');"><%=(vObjMain.getAchievements())!=null?vObjMain.getAchievements():""%></a>
		</td>
		<td id="t" title="<message:message code="doubleClick"/>">
			<a style="cursor: pointer;" id="aID" ondblclick="fnDisplayPopUp('<message:message code="remarks"/>','<%=(vObjMain.getRemarks())!=null?vObjMain.getRemarks():""%>');"><%=(vObjMain.getRemarks())!=null?vObjMain.getRemarks():""%></a>
		</td>
		<td id="t" title="<message:message code="doubleClick"/>">
			<a style="cursor: pointer;" id="aID" ondblclick="fnDisplayPopUp('<message:message code="selfAppraisal"/>','<%=(vObjMain.getSelfAppraisalComments())!=null?vObjMain.getSelfAppraisalComments():""%>')"><%=(vObjMain.getSelfAppraisalComments())!=null?vObjMain.getSelfAppraisalComments():""%></a>
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=11 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}
	 
	if(kpiRecordCount < 21){
	  Ctr = Ctr+2;
	  for(; Ctr<=intDisplaySize; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	  	<td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %> 
	</tbody>
	</table>
	</div>
	<div id="kpiRatingFinal" class="x-hide-display">
		 <table class="display" id="gridtableID">
            <thead>
                <tr>
                <th style="width:4%" class="ui-state-default" nowrap><message:message code="siNo"/></th>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="category"/></th>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="subCategory"/></th>
				<th style="width:8%" class="ui-state-default" nowrap><message:message code="kpiId" /></th>     
				<th style="width:20%" class="ui-state-default" nowrap><message:message code="kpiDescription" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="weightage" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="Target/Range" /></th>
                </tr>
            </thead>
	        <tbody>
	<%if (kpiDetailsArrayC != null){
		for(Ctr=0; Ctr < kpiDetailsArrayC.size(); Ctr++){%>
			<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
			<%vObjMain = (SelfAppraisalReviewVb) kpiDetailsArrayC.get(Ctr);%>
			<td id="t">
					<a id="aID"><%=vObjMain.getSequence()!=null?vObjMain.getSequence():""%></a>
			</td>
			<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<td id="t">
				<%for(NumSubTabVb numSubTabVb: categoryAC){
					if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
						%><%=numSubTabVb.getDescription().trim()%>
				<%}}%>
			</td>
			<%}else{%>
			<td id="t" style="font-weight: bold !important;">
				<%for(NumSubTabVb numSubTabVb: categoryAC){
					if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
						%><%=numSubTabVb.getDescription().trim()%>
				<%}}%>
			</td>
			<%} %>
			<td id="t">
				<%for(NumSubTabVb numSubTabVb: subCategoryAC){
					if (vObjMain.getSubCategory() == numSubTabVb.getNumSubTab()){
						%><%=numSubTabVb.getDescription().trim()%>
				<%}}%>
			</td>
			<td id="t">
					<a id="aID"><%=vObjMain.getKpiId()!=null?vObjMain.getKpiId():""%></a>
			</td>
			<td id="t">
				<a id="aID"><%=vObjMain.getKpiIdDescription()!=null?vObjMain.getKpiIdDescription():""%></a>
			</td>
			<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
				<td id="t" style="text-align: right">
					<a id="aID" style="text-align: right"><%=vObjMain.getWeightage()!=null?vObjMain.getWeightage():""%></a>
				</td>
			<%}else{%>
				<td id="t" style="text-align: right">
					<a id="aID" style="text-align: right;font-weight: bold !important;"><%=vObjMain.getWeightage()!=null?vObjMain.getWeightage():""%></a>
				</td>
			<%}%>
			<td id="t" style="text-align: right;">
				<a id="aID" style="text-align: right"><%=(vObjMain.getDisplayTarget())!=null?vObjMain.getDisplayTarget():""%></a>
			</td>
			</tr>
		<%}}
	 
	if(kpiRecordCount < 21){
	  Ctr = Ctr+2;
	  for(; Ctr<=intDisplaySize; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	  	<td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %> 
	</tbody>
	</table>
	</div>
	<div id="appraiserRatingTab" class="x-hide-display">
		 <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th style="width: 4%;" class="ui-state-default" nowrap><message:message code="siNo"/></th>
				<th style="width: 12%;" class="ui-state-default" nowrap><message:message code="appraiserId"/></th>
				<th style="width: 18%;" class="ui-state-default" nowrap><message:message code="appraiserName"/></th>
				<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="designation"/></th>
				<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="weightagePercnt"/></th>
                </tr>
            </thead>
            <tbody>
            <%
            if(appraiserArrayC!=null){
            for(Ctr=0;Ctr < appraiserArrayC.size();Ctr++){%>
       <tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
           <%SelfAppraisalReviewVb appraisalReviewVb = new SelfAppraisalReviewVb();
            appraisalReviewVb = (SelfAppraisalReviewVb)appraiserArrayC.get(Ctr);%>
		<td id="t">
			<a id="aID"><%=appraisalReviewVb.getRoutingSequence()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=appraisalReviewVb.getAppraiserId()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=appraisalReviewVb.getAppraiserName()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=appraisalReviewVb.getAppraiserDesgn()%></a>
		</td>
		<td id="t" style="text-align: right;">
			<a id="aID"><%=appraisalReviewVb.getAppraiserWeightage()%></a>
		</td>
		</tr>
		<%}}%>
	 
	<%
	int recCount = 0;
	if(appraiserArrayC!=null){
		recCount = appraiserArrayC.size();
	}
	if(recCount<20){
  //Ctr = Ctr+2;
  for(; Ctr<=20; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>
	</tbody>
	</table>
	</div>
	<div id="recommendations" class="x-hide-display">
	<div id="" style="width: 100%;height: 100%;overflow: auto;">
		<table border="0"  id="tableID" style="padding-bottom:10px" width="85%" cellpadding="0" cellspacing="1">
		<tr>
		<td nowrap="" id="tdID"></td>
		<td nowrap="" id="tdID"  style="color: #29ABE1"><message:message code="productLevel01" /></td>
		<td nowrap="" id="tdID" style="color: #29ABE1"><message:message code="productLevel02" /></td>
		</tr>
			<tr>
				<td nowrap="" id="tdID"><message:message code="feedBack" /></td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getFeedBackLevel1()!=null?vObjReviewVb.getFeedBackLevel1():""%></textarea>
				</td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getFeedBack()!=null?vObjReviewVb.getFeedBack():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap="" id="tdID"><message:message code="actionPlan" /></td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getActionPlanLevel1()!=null?vObjReviewVb.getActionPlanLevel1():""%></textarea>
				</td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getActionPlan()!=null?vObjReviewVb.getActionPlan():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap="" id="tdID"><message:message code="trainingNeeds" /></td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getTrainingNeedsLevel1()!=null?vObjReviewVb.getTrainingNeedsLevel1():""%></textarea>
				</td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getTrainingNeeds()!=null?vObjReviewVb.getTrainingNeeds():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap="" id="tdID"><message:message code="comments" /></td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getGeneralCommentsLevel1()!=null?vObjReviewVb.getGeneralCommentsLevel1():""%></textarea>
				</td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getGeneralComments()!=null?vObjReviewVb.getGeneralComments():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap="" id="tdID"><message:message code="appraiseeComments" /></td>
				<td id="tdID" >
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="5"><%=vObjReviewVb.getAppraiseeComments()!=null?vObjReviewVb.getAppraiseeComments():""%></textarea>
				</td>
			</tr> 
		</table>
		</div>
	</div>
	</div>
</div>
<%if(!ValidationUtil.isValid(vObjReviewVb.getStaffId())){%>
			<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "Staff Id Not Mapped to the User Account", "error", '');			
			</script>	
<%}
if(vObjReviewVb.getProcessStatus() == 6){%>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
	<td nowrap="" id="tdID" style="width: 12%"><message:message code="overallScore" /></td>
		<td id="tdID">
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjReviewVb.getOverAllScore())!=null?vObjReviewVb.getOverAllScore():""%>" readonly="readonly" id="txtOverAllScore" name="overAllScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	<td nowrap="" id="tdID" style="width: 18%"><message:message code="commendationScore" /></td>
		<td id="tdID">
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjReviewVb.getCommendationScore())!=null?vObjReviewVb.getCommendationScore():""%>" readonly="readonly" id="txtCommendationScore" name="commendationScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	<td nowrap="" id="tdID" style="width: 15%"><message:message code="disciplinaryScore" /></td>
		<td id="tdID">
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjReviewVb.getDisciplinaryScore())!=null?vObjReviewVb.getDisciplinaryScore():""%>" readonly="readonly" id="txtDisciplinaryScore" name="disciplinaryScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	<td nowrap="" id="tdID" style="width: 11%"><message:message code="finalScore" /></td>
		<td id="tdID">
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjReviewVb.getFinalScore())!=null?vObjReviewVb.getFinalScore():""%>" readonly="readonly" id="txtTotalScore" name="totalScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	</tr>
</table>
<%}%>
</form>
<style>
#header li {
	display: inline;
	border: solid;
	border-width: 1px 1px 0 1px;
	margin: 0 0.5em 0 0;
}
</style>
<div id="lightcontentSelection" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="comments" /></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentreview"></div>
<div id="Popupdiv1" style="background-color: white;height: 100%"></div>

<div id="lightcontent" class="white_overlaycontentApp" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="comments" /></div>
  </div>
  <table border="0" width="100%" cellspacing=0 id="tableID">
   <tr style="padding-top: 0px">
    <textarea name="txtCommentsPop" id="txtCommentsPop" class="txt" style="font-color= black;overflow: auto;border: none" id="txtQuery1" cols="60" rows="12"></textarea>
   </tr>
 </table>
 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;">
  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
    <tr>
      <td id="tdApproverec" width="70">
        <div align="center" id="imgSave1">
         <a href="#" style="width: 30px" class="button approve" onclick="fnCloseComments()" id="buttonSave" title="<message:message code="ok"/>"><message:message code="ok" /></a>
        </div>
      </td>
  </tr>
  </table>
 </div> 
  </div>
  <div id="fadecontent" class="black_overlaycontent"></div>
<style type="text/css">
input:disabled {
color:#CCC !important
}
ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
border-bottom:0px solid #8db2e3;
}

.white_overlaycontentApp{
    z-index: 25 !important;
	background-color: #FFFFFF;
    border-top:none;
    display: none;
    left:30%; 
    max-width: 856px;
    min-width: 33%;
    position: absolute;
    right: 0;
    top: 5%;
    width: 185px; 
}
.x-tab-panel-header{
border:none !important;
}
#tab3{
	width:100% !important;
}
#tab3 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab3 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#appraiserRatingTab > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab4 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab4{
	width:100% !important;
}
#tab4 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
.ext-el-mask{
	background-color:transparent;
}
</style>
<script type="text/javascript">
    var config = {
      '.chosen-select'           : {},
      '.chosen-select-deselect'  : {allow_single_deselect:true},
      '.chosen-select-no-single' : {disable_search_threshold:10},
      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
      '.chosen-select-width'     : {width:"95%"}
    }
    for (var selector in config) {
      $(selector).chosen(config[selector]);
    }
    
  </script>