<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.NplIndividualCustomerVb"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.vb.NplIndividualCustomerVb"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	NplIndividualCustomerVb nplIndividualCustomerVb = new NplIndividualCustomerVb();
	ExceptionCode exceptionCode = null;
	int Ctr = 0;
	int Ctr1 = 0;
	String screenLoad = "Y";
	String currentYear = "";
	int intRecCount        = 0;
	String currentMonth = "";
	int pageSize = 20;
	String msColumn3dData = "";
	String businessDate = "";
	boolean loadFirstTime = false;
	boolean flag = false;
	ArrayList<NplIndividualCustomerVb> arrlstMain = new ArrayList<NplIndividualCustomerVb>();
	HttpSession httpses = request.getSession();
	String currentDateTime = "";
	ExceptionCode excepCode = null;
	NplIndividualCustomerVb vObjMain = new NplIndividualCustomerVb();
  	String sanityCheck = (String)session.getAttribute("sanityCheck");
	if(request.getAttribute("ScreeFirstTime")!=null){
		screenLoad = (String)request.getAttribute("ScreeFirstTime");
		if("Y".equalsIgnoreCase(screenLoad)){
			loadFirstTime = true;
		}else{
			loadFirstTime = false;
		}
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
 			arrlstMain = (ArrayList)exceptionCode.getResponse();
			vObjMain = (NplIndividualCustomerVb)excepCode.getRequest();
			if(!ValidationUtil.isValid(vObjMain.getLeBook())){
				vObjMain.setLeBook("ALL");
			}
			intRecCount = arrlstMain.size();
		}
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getCurrentPage()==0 ? 1: vObjMain.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>

<!-- <script type="text/javascript" src="js/jquery.dataTables.min.js"></script> -->
<link rel="stylesheet" href="css/font-awesome.css" />
<script type="text/javascript" src="FusionCharts/FusionCharts.js"></script>
<script>
var loadFirstTime = '<%=loadFirstTime%>';
var dataIMG="";
var dataImage =[];
var isChrome = /Chrome/.test(navigator.userAgent) && /Google Inc/.test(navigator.vendor);
var isSafari = /Safari/.test(navigator.userAgent) && /Apple Computer/.test(navigator.vendor);
function GetIEVersion(){
	  var sAgent = window.navigator.userAgent;
	  var Idx = sAgent.indexOf("MSIE"); 
	  // If IE, return version number.
	  if (Idx > 0) 
	    return parseInt(sAgent.substring(Idx+ 5, sAgent.indexOf(".", Idx))); 
	  // If IE 11 then look for Updated user agent string.
	  else if (!!navigator.userAgent.match(/Trident\/7\./)) 
	    return 11; 
	  else
	    return 0; //It is not IE
 }

var ExpoTitle='Branchwise Performance';
isNoOpsProfile = true;
function disableKeyFields(value1){}
function fnGetRetail(){
	fnSubmitForm("reloadBranchwisePerformance.html","frmFundTransfer1");
}
function changeRecord(){
	startStopRefresh('N');
	document.getElementById('txtFlagValue').value = true;
}
function changeRecordCount(){
	startStopRefresh('N');
	document.getElementById('txtFlagValue').value = true;
}
$(document).ready(function(){
	$('#txtRefresh').val('Y');
	$('input[readonly]#txtscheduleStartDate ').css('background','none');
	$('input[readonly]#txtendDate ').css('background','none');
	defaultDate();
	if(document.getElementById('txtCurrentPage').value ==1){
		document.getElementById('txtFlagValue').value = false;
	}
	/* fnAdjusMeasure(); */
	setTimeout(function(){ fnAdjusMeasure(); },100);
	
	$('#center').parent().css('overflow-y','auto');
	$('#center').parent().css('overflow-x','hidden');
	$('#btnPdf').on( "click", function(){
		document.getElementById('dialog').style.display = 'block';
		document.getElementById('dialog_overlay').style.display = 'block';
		document.getElementById('dialog_overlay').style.opacity = '0.9';					   
		setTimeout(function(){ GetPagePrintFun(); },1000);   
	});
}); 
var table;
function fnAdjusMeasure(){
	 var cenH= $('#center').parent().height();
	 var container1H = (cenH - $('#tableTopDiv').height())/2;
	 
	 $('#chartContainer').css('height',container1H+"px");
}
function startStopRefresh(value){
	$('#txtRefresh').val(""+value);
	if(value == 'N'){
		$('#txtStart').css('display','block');
		$('#txtStop').css('display','none');
	}else{
		$('#txtStart').css('display','none');
		$('#txtStop').css('display','block');
		setTimeout("doRefreshPage()",parseInt(5000));
	}
}
function createControls(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
       
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function navPage(d){
	startStopRefresh('N');
	var index = parseInt(document.getElementById("txtCurrentPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	//document.frmFundTransfer1.txtShowRecord.value = document.getElementById('txtShowRecord').value;
	//fnSubmitForm("reloadFundTransferDashboard1.html","frmFundTransfer1");
	reloadData();
}
function fnFilter(){
	startStopRefresh('N');
	$('.savePopUp').attr('onClick',  "fnSavePopUpFilter()");
	$('.closePopUp').attr('onClick', "fnClosePopUp()");
	
	document.getElementById('lightcontentFilter').style.display='block';
	$("#lightcontentFilter" ).draggable({
        containment: "body",
        cursor: "hand",
        handle:".wowwindow-controlbar"
    }); 
	$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
	return false;
}
function displayRecords(){
	startStopRefresh('N');
}
function fnSortField(){
	startStopRefresh('N');
		$('.savePopUp').attr('onClick',  "fnSavePopUpSortBy()");
		$('.closePopUp').attr('onClick', "fnClosePopUp()");
		
		document.getElementById('lightcontentSelfSort').style.display='block';
		$("#lightcontentSelfSort" ).draggable({
	        containment: "body",
	        cursor: "move",
	        handle:".wowwindow-controlbar"
	    }); 
		$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
		return false;
}
function fnSavePopUpFilter(){
	var dynamicString = "";
	var contains = "false";
	if(($('#txtFilterDropdown').val()=="=" || $('#txtFilterDropdown').val()=="!=" || $('#txtFilterDropdown').val()=="<" || $('#txtFilterDropdown').val()==">" || $('#txtFilterDropdown').val()=="<=" || $('#txtFilterDropdown').val()==">=")&& $('#txtFilterPop').val()!=""){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown').attr('data-value') +")"+" "+ $('#txtFilterDropdown').val() +" "+"upper("+ "'"+$('#txtFilterPop').val()+"'"+")";
	}
	if($('#txtFilterDropdown').val()=="like" || $('#txtFilterDropdown').val()=="not like"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown').attr('data-value') +")"+" "+ $('#txtFilterDropdown').val() +" "+"upper("+ "'%"+$('#txtFilterPop').val()+"%'"+")";
	}
	if($('#txtFilterDropdown').val()=="is null" || $('#txtFilterDropdown').val()=="is not null"){
		dynamicString=dynamicString+" AND "+ $('#txtFilterDropdown').attr('data-value') +" "+ $('#txtFilterDropdown').val();
	}
	if($('#txtFilterDropdown').val()=="in" || $('#txtFilterDropdown').val()=="not in"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown').attr('data-value') +")"+" "+ $('#txtFilterDropdown').val() +" "+"upper("+ "('"+$('#txtFilterPop').val()+"')"+")";
	}
	
	if(($('#txtFilterDropdown1').val()=="=" || $('#txtFilterDropdown1').val()=="!=" || $('#txtFilterDropdown1').val()=="<" || $('#txtFilterDropdown1').val()==">" || $('#txtFilterDropdown1').val()=="<=" || $('#txtFilterDropdown1').val()==">=")&& $('#txtFilterPop1').val()!=""){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown1').attr('data-value') +")"+" "+ $('#txtFilterDropdown1').val() +" "+"upper("+ "'"+$('#txtFilterPop1').val()+"'"+")";
	}
	if($('#txtFilterDropdown1').val()=="like" || $('#txtFilterDropdown1').val()=="not like"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown1').attr('data-value') +")"+" "+ $('#txtFilterDropdown1').val() +" "+"upper("+ "'%"+$('#txtFilterPop1').val()+"%'"+")";
	}
	if($('#txtFilterDropdown1').val()=="is null" || $('#txtFilterDropdown1').val()=="is not null"){
		dynamicString=dynamicString+" AND "+ $('#txtFilterDropdown1').attr('data-value') +" "+ $('#txtFilterDropdown1').val();
	}
	if($('#txtFilterDropdown1').val()=="in" || $('#txtFilterDropdown1').val()=="not in"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown1').attr('data-value') +")"+" "+ $('#txtFilterDropdown1').val() +" "+"upper("+ "('"+$('#txtFilterPop1').val()+"')"+")";
	}
	
	if(($('#txtFilterDropdown2').val()=="=" || $('#txtFilterDropdown2').val()=="!=" || $('#txtFilterDropdown2').val()=="<" || $('#txtFilterDropdown2').val()==">" || $('#txtFilterDropdown2').val()=="<=" || $('#txtFilterDropdown2').val()==">=")&& $('#txtFilterPop2').val()!=""){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown2').attr('data-value') +")"+" "+ $('#txtFilterDropdown2').val() +" "+"upper("+ "'"+$('#txtFilterPop2').val()+"'"+")";
	}
	if($('#txtFilterDropdown2').val()=="like" || $('#txtFilterDropdown2').val()=="not like"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown2').attr('data-value') +")"+" "+ $('#txtFilterDropdown2').val() +" "+"upper("+ "'%"+$('#txtFilterPop2').val()+"%'"+")";
	}
	if($('#txtFilterDropdown2').val()=="is null" || $('#txtFilterDropdown2').val()=="is not null"){
		dynamicString=dynamicString+" AND "+ $('#txtFilterDropdown2').attr('data-value') +" "+ $('#txtFilterDropdown2').val();
	}
	if($('#txtFilterDropdown2').val()=="in" || $('#txtFilterDropdown2').val()=="not in"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown2').attr('data-value') +")"+" "+ $('#txtFilterDropdown2').val() +" "+"upper("+ "('"+$('#txtFilterPop2').val()+"')"+")";
	}
	
	if(($('#txtFilterDropdown3').val()=="=" || $('#txtFilterDropdown3').val()=="!=" || $('#txtFilterDropdown3').val()=="<" || $('#txtFilterDropdown3').val()==">" || $('#txtFilterDropdown3').val()=="<=" || $('#txtFilterDropdown3').val()==">=")&& $('#txtFilterPop3').val()!=""){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown3').attr('data-value') +")"+" "+ $('#txtFilterDropdown3').val() +" "+ "upper("+"'"+$('#txtFilterPop3').val()+"'"+")";
	}
	if($('#txtFilterDropdown3').val()=="like" || $('#txtFilterDropdown3').val()=="not like"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown3').attr('data-value') +")"+" "+ $('#txtFilterDropdown3').val() +" "+"upper("+ "'%"+$('#txtFilterPop3').val()+"%'"+")";
	}
	if($('#txtFilterDropdown3').val()=="is null" || $('#txtFilterDropdown3').val()=="is not null"){
		dynamicString=dynamicString+" AND "+ $('#txtFilterDropdown3').attr('data-value') +" "+ $('#txtFilterDropdown3').val();
	}
	if($('#txtFilterDropdown3').val()=="in" || $('#txtFilterDropdown3').val()=="not in"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown3').attr('data-value') +")"+" "+ $('#txtFilterDropdown3').val() +" "+"upper("+ "('"+$('#txtFilterPop3').val()+"')"+")";
	}

	if(($('#txtFilterDropdown4').val()=="=" || $('#txtFilterDropdown4').val()=="!=" || $('#txtFilterDropdown4').val()=="<" || $('#txtFilterDropdown4').val()==">" || $('#txtFilterDropdown4').val()=="<=" || $('#txtFilterDropdown4').val()==">=")&& $('#txtFilterPop4').val()!=""){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown4').attr('data-value') +")"+" "+ $('#txtFilterDropdown4').val() +" "+"upper("+ "'"+$('#txtFilterPop4').val()+"'"+")";
	}
	if($('#txtFilterDropdown4').val()=="like" || $('#txtFilterDropdown4').val()=="not like"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown4').attr('data-value') +")"+" "+ $('#txtFilterDropdown4').val() +" "+"upper("+ "'%"+$('#txtFilterPop4').val()+"%'"+")";
	}
	if($('#txtFilterDropdown4').val()=="is null" || $('#txtFilterDropdown4').val()=="is not null"){
		dynamicString=dynamicString+" AND "+ $('#txtFilterDropdown4').attr('data-value') +" "+ $('#txtFilterDropdown4').val();
	}
	if($('#txtFilterDropdown4').val()=="in" || $('#txtFilterDropdown4').val()=="not in"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown4').attr('data-value') +")"+" "+ $('#txtFilterDropdown4').val() +" "+"upper("+ "('"+$('#txtFilterPop4').val()+"')"+")";
	}

	if(($('#txtFilterDropdown5').val()=="=" || $('#txtFilterDropdown5').val()=="!=" || $('#txtFilterDropdown5').val()=="<" || $('#txtFilterDropdown5').val()==">" || $('#txtFilterDropdown5').val()=="<=" || $('#txtFilterDropdown5').val()==">=")&& $('#txtFilterPop5').val()!=""){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown5').attr('data-value') +")"+" "+ $('#txtFilterDropdown5').val() +" "+"upper("+ "'"+$('#txtFilterPop5').val()+"'";
	}
	if($('#txtFilterDropdown5').val()=="like" || $('#txtFilterDropdown5').val()=="not like"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown5').attr('data-value') +")"+" "+ $('#txtFilterDropdown5').val() +" "+"upper("+ "'%"+$('#txtFilterPop5').val()+"%'"+")";
	}
	if($('#txtFilterDropdown5').val()=="is null" || $('#txtFilterDropdown5').val()=="is not null"){
		dynamicString=dynamicString+" AND "+ $('#txtFilterDropdown5').attr('data-value') +" "+ $('#txtFilterDropdown5').val();
	}
	if($('#txtFilterDropdown5').val()=="in" || $('#txtFilterDropdown5').val()=="not in"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown5').attr('data-value') +")"+" "+ $('#txtFilterDropdown5').val() +" "+"upper("+ "('"+$('#txtFilterPop5').val()+"')"+")";
	}

	if(($('#txtFilterDropdown6').val()=="=" || $('#txtFilterDropdown6').val()=="!=" || $('#txtFilterDropdown6').val()=="<" || $('#txtFilterDropdown6').val()==">" || $('#txtFilterDropdown6').val()=="<=" || $('#txtFilterDropdown6').val()==">=")&& $('#txtFilterPop6').val()!=""){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown6').attr('data-value') +")"+" "+ $('#txtFilterDropdown6').val() +" "+"upper("+ "'"+$('#txtFilterPop6').val()+"'"+")";
	}
	if($('#txtFilterDropdown6').val()=="like" || $('#txtFilterDropdown6').val()=="not like"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown6').attr('data-value') +")"+" "+ $('#txtFilterDropdown6').val() +" "+"upper("+ "'%"+$('#txtFilterPop6').val()+"%'"+")";
	}
	if($('#txtFilterDropdown6').val()=="is null" || $('#txtFilterDropdown6').val()=="is not null"){
		dynamicString=dynamicString+" AND "+ $('#txtFilterDropdown6').attr('data-value') +" "+ $('#txtFilterDropdown6').val();
	}
	if($('#txtFilterDropdown6').val()=="in" || $('#txtFilterDropdown6').val()=="not in"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown6').attr('data-value') +")"+" "+ $('#txtFilterDropdown6').val() +" "+"upper("+ "('"+$('#txtFilterPop6').val()+"')"+")";
	}

	if(($('#txtFilterDropdown7').val()=="=" || $('#txtFilterDropdown7').val()=="!=" || $('#txtFilterDropdown7').val()=="<" || $('#txtFilterDropdown7').val()==">" || $('#txtFilterDropdown7').val()=="<=" || $('#txtFilterDropdown7').val()==">=")&& $('#txtFilterPop7').val()!=""){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown7').attr('data-value') +")"+" "+ $('#txtFilterDropdown7').val() +" "+"upper("+ "'"+$('#txtFilterPop7').val()+"'"+")";
	}
	if($('#txtFilterDropdown7').val()=="like" || $('#txtFilterDropdown7').val()=="not like"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown7').attr('data-value') +")"+" "+ $('#txtFilterDropdown7').val() +" "+"upper("+ "'%"+$('#txtFilterPop7').val()+"%'"+")";
	}
	if($('#txtFilterDropdown7').val()=="is null" || $('#txtFilterDropdown7').val()=="is not null"){
		dynamicString=dynamicString+" AND "+ $('#txtFilterDropdown7').attr('data-value') +" "+ $('#txtFilterDropdown7').val();
	}
	if($('#txtFilterDropdown7').val()=="in" || $('#txtFilterDropdown7').val()=="not in"){
		dynamicString=dynamicString+" AND "+"upper("+ $('#txtFilterDropdown7').attr('data-value') +")"+" "+ $('#txtFilterDropdown7').val() +" "+"upper("+ "('"+$('#txtFilterPop7').val()+"')"+")";
	}
	alert(dynamicString);
	document.getElementById('txtFilterPopValue').value=dynamicString;
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentFilter').style.display='none';
	$('#lightcontentFilter > #commonOverlay').remove();
	reloadData();
}

function fnSavePopUpSortBy(){
	var sortByString = "";
	if($('#txtSortDropdown').val()!=-1){
		sortByString=sortByString+" , "+ $('#txtSortDropdown').attr('data-value') +" "+ $('#txtSortDropdown').val();
	}
	if($('#txtSortDropdown1').val()!=-1){
		sortByString=sortByString+" , "+ $('#txtSortDropdown1').attr('data-value') +" "+ $('#txtSortDropdown1').val();
    }
	if($('#txtSortDropdown2').val()!=-1){
		sortByString=sortByString+" , "+ $('#txtSortDropdown2').attr('data-value') +" "+ $('#txtSortDropdown2').val();
	}
	if($('#txtSortDropdown3').val()!=-1){
		sortByString=sortByString+" , "+ $('#txtSortDropdown3').attr('data-value') +" "+ $('#txtSortDropdown3').val();
	}
	if($('#txtSortDropdown4').val()!=-1){
		sortByString=sortByString+" , "+ $('#txtSortDropdown4').attr('data-value') +" "+ $('#txtSortDropdown4').val();
	}
	if($('#txtSortDropdown5').val()!=-1){
		sortByString=sortByString+" , "+ $('#txtSortDropdown5').attr('data-value') +" "+ $('#txtSortDropdown5').val();
	}
	if($('#txtSortDropdown6').val()!=-1){
		sortByString=sortByString+" , "+ $('#txtSortDropdown6').attr('data-value') +" "+ $('#txtSortDropdown6').val();
	}
	if($('#txtSortDropdown7').val()!=-1){
		sortByString=sortByString+" , "+ $('#txtSortDropdown7').attr('data-value') +" "+ $('#txtSortDropdown7').val();
	}
	alert(sortByString);
	document.getElementById('txtSortByPopValue').value=sortByString;
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentSelfSort').style.display='none';
	$('#lightcontentSelfSort > #commonOverlay').remove();
	reloadData();
}
function fnClosePopUp(){
	$('body > #commonOverlay').remove();
	/* document.getElementById('lightcontentFormat').style.display='none';
	$('#lightcontentFormat > #commonOverlay').remove(); */
	document.getElementById('lightcontentFilter').style.display='none';
	$('#lightcontentFilter > #commonOverlay').remove();
	document.getElementById('lightcontentSelfSort').style.display='none';
	$('#lightcontentSelfSort > #commonOverlay').remove();
	return false;
}
function lightDailog1PopClose(){
	$('body > #commonOverlay').remove();
	/* document.getElementById('lightcontentFormat').style.display='none';
	$('#lightcontentFormat > #commonOverlay').remove(); */
	document.getElementById('lightcontentFilter').style.display='none';
	$('#lightcontentFilter > #commonOverlay').remove();
	document.getElementById('lightcontentSelfSort').style.display='none';
	$('#lightcontentSelfSort > #commonOverlay').remove();
}

function addControls(intIndex,enableA,enableAdd){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID");
	var e1 = document.createElement('tr');
	var td8 = document.createElement('td');
	var td1 = document.createElement('td');
	var td2 = document.createElement('td');
	var td3 = document.createElement('td');
	var td4 = document.createElement('td');
	var td5 = document.createElement('td');
	var td6 = document.createElement('td');
	var td7 = document.createElement('td');
	var td8 = document.createElement('td');
	var td9 = document.createElement('td');
	var td10= document.createElement('td');
	var td11= document.createElement('td');
	var td12= document.createElement('td');
	var td13= document.createElement('td');
	var td14= document.createElement('td');
	var td15= document.createElement('td');
	var td16= document.createElement('td');
	var td17= document.createElement('td');
	var td18= document.createElement('td');
	var td19= document.createElement('td');
	var td20= document.createElement('td');
	var td21= document.createElement('td');
	var td22= document.createElement('td');
	var td23= document.createElement('td');
	var td24= document.createElement('td');
	var td25= document.createElement('td');
	var td26= document.createElement('td');
	var td27= document.createElement('td');
	var td28= document.createElement('td');
	var td29= document.createElement('td');
	var td30= document.createElement('td');
	var td31= document.createElement('td');
	var td32= document.createElement('td');
	var td33= document.createElement('td');
	var td34= document.createElement('td');
	var td35= document.createElement('td');
	var td36= document.createElement('td');
	var td37= document.createElement('td');
	var td38= document.createElement('td');
	var td39= document.createElement('td');
	var td40= document.createElement('td');
	var td41= document.createElement('td');
	var td42= document.createElement('td');
	var td43= document.createElement('td');
	var td44= document.createElement('td');
	var td45= document.createElement('td');
	var td46= document.createElement('td');
	var td47= document.createElement('td');
	var td48= document.createElement('td');
	var td49= document.createElement('td');
	var td50= document.createElement('td');
	var td51= document.createElement('td');
	var td52= document.createElement('td');
	var td53= document.createElement('td');
	var td54= document.createElement('td');
	var td55= document.createElement('td');
	var td56= document.createElement('td');
	var td57= document.createElement('td');
	var td58= document.createElement('td');
	var td59= document.createElement('td');
	var td60= document.createElement('td');
	var td61= document.createElement('td');
	var td62= document.createElement('td');
	var td63= document.createElement('td');
	var td64= document.createElement('td');
	var td65= document.createElement('td');
	var td66= document.createElement('td');
	var td67= document.createElement('td');
	var td68= document.createElement('td');
	var td69= document.createElement('td');
	var td70= document.createElement('td');
	var td71= document.createElement('td');
	var td72= document.createElement('td');
	var td73= document.createElement('td');
	var td74= document.createElement('td');
	var td75= document.createElement('td');
	var td76= document.createElement('td');
	var td77= document.createElement('td');
	var td78= document.createElement('td');
	var td79= document.createElement('td');
	var td80= document.createElement('td');
	var td81= document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.aligh='left';
    td2.aligh='left';
    td3.aligh='left';
    td4.aligh='left';
    td5.aligh='left';
    td6.aligh='left';
    td7.aligh='left';
    td8.aligh='left';
    td9.aligh='left';
    td10.aligh='left';
    td11.aligh='left';
    td12.aligh='left';
    td13.aligh='left';
    td14.aligh='left';
    td15.aligh='left';
    td16.aligh='left';
    td17.aligh='left';
    td18.aligh='left';
    td19.aligh='left';
    td20.aligh='left';
    td21.aligh='left';
    td22.aligh='left';
    td23.aligh='left';
    td24.aligh='left';
    td25.aligh='left';
    td26.aligh='left';
    td27.aligh='left';
    td28.aligh='left';
    td29.aligh='left';
    td30.aligh='left';
    td31.aligh='left';
    td32.aligh='left';
    td33.aligh='left';
    td34.aligh='left';
    td35.aligh='left';
    td36.aligh='left';
    td37.aligh='left';
    td38.aligh='left';
    td39.aligh='left';
    td40.aligh='left';
    td41.aligh='left';
    td42.aligh='left';
    td43.aligh='left';
    td44.aligh='left';
    td45.aligh='left';
    td46.aligh='left';
    td47.aligh='left';
    td48.aligh='left';
    td49.aligh='left';
    td50.aligh='left';
    td51.aligh='left';
    td52.aligh='left';
    td53.aligh='left';
    td54.aligh='left';
    td55.aligh='left';
    td56.aligh='left';
    td57.aligh='left';
    td58.aligh='left';
    td59.aligh='left';
    td60.aligh='left';
    td61.aligh='left';
    td62.aligh='left';
    td63.aligh='left';
    td64.aligh='left';
    td65.aligh='left';
    td66.aligh='left';
    td67.aligh='left';
    td68.aligh='left';
    td69.aligh='left';
    td70.aligh='left';
    td71.aligh='left';
    td72.aligh='left';
    td73.aligh='left';
    td74.aligh='left';
    td75.aligh='left';
    td76.aligh='left';
    td77.aligh='left';
    td78.aligh='left';
    td79.aligh='left';
    td80.aligh='left';
    td81.aligh='left';

    td1.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblCountry" + intIndex + "' id='lblCountry" + intIndex + "'/>";
    td2.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblLeBook" + intIndex + "' id='lblLeBook" + intIndex + "'/>";
    td3.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblBusinessDate" + intIndex + "' id='lblBusinessDate" + intIndex + "'/>";
    td4.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblGroupTemplateID" + intIndex + "' id='lblGroupTemplateID" + intIndex + "'/>";
    td5.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblSequenceNo" + intIndex + "' id='lblSequenceNo" + intIndex + "'/>";
    td6.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblFromEmailID" + intIndex + "' id='lblFromEmailID" + intIndex + "'/>";
    td7.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblToEmailID" + intIndex + "' id='lblToEmailID" + intIndex + "'/>";
    td8.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblCcEmailID" + intIndex + "' id='lblCcEmailID" + intIndex + "'/>";
    td9.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblSourceEmailSubject" + intIndex + "' id='lblSourceEmailSubject" + intIndex + "'/>";
    td10.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblSourceEmailBody" + intIndex + "' id='lblSourceEmailBody" + intIndex + "'/>";
    td11.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblTargetEMailSubject" + intIndex + "' id='lblTargetEMailSubject" + intIndex + "'/>";
    td12.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblTargetEmailBody" + intIndex + "' id='lblTargetEmailBody" + intIndex + "'/>";
    td13.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblCurrentBalanceCurrency" + intIndex + "' id='lblCurrentBalanceCurrency" + intIndex + "'/>";
    td14.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblOverdueBalanceCurrency" + intIndex + "' id='lblOverdueBalanceCurrency" + intIndex + "'/>";
    td15.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblSurname" + intIndex + "' id='lblSurname" + intIndex + "'/>";
    td16.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblForename1" + intIndex + "' id='lblForename1" + intIndex + "'/>";
    td17.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblForename2" + intIndex + "' id='lblForename2" + intIndex + "'/>";
    td18.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblForename3" + intIndex + "' id='lblForename3" + intIndex + "'/>";
    td19.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblSalutation" + intIndex + "' id='lblSalutation" + intIndex + "'/>";
    td20.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblDateOfBirth" + intIndex + "' id='lblDateOfBirth" + intIndex + "'/>";
    td21.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblClientNumber" + intIndex + "' id='lblClientNumber" + intIndex + "'/>";
    td22.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblAccountNumber" + intIndex + "' id='lblAccountNumber" + intIndex + "'/>";
    td23.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblGender" + intIndex + "' id='lblGender" + intIndex + "'/>";
    td24.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblNationality" + intIndex + "' id='lblNationality" + intIndex + "'/>";
    td25.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblMaritalStatus" + intIndex + "' id='lblMaritalStatus" + intIndex + "'/>";
    td26.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPrimaryIdentificationDocumentType" + intIndex + "' id='lblPrimaryIdentificationDocumentType" + intIndex + "'/>";
    td27.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPrimaryIdentificationDocNumber" + intIndex + "' id='lblPrimaryIdentificationDocNumber" + intIndex + "'/>";
    td28.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblSecondaryIdentificationDocumentType" + intIndex + "' id='lblSecondaryIdentificationDocumentType" + intIndex + "'/>";
    td29.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblSecondaryIdentificationDocNumber" + intIndex + "' id='lblSecondaryIdentificationDocNumber" + intIndex + "'/>";
    td30.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblOtherIdentificationDocumentType" + intIndex + "' id='lblOtherIdentificationDocumentType" + intIndex + "'/>";
    td31.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblOtherIdentificationDocNumber" + intIndex + "' id='lblOtherIdentificationDocNumber" + intIndex + "'/>";
    td32.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblMobileTelephoneNumber" + intIndex + "' id='lblMobileTelephoneNumber" + intIndex + "'/>";
    td33.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblHomeTelephoneNumber" + intIndex + "' id='lblHomeTelephoneNumber" + intIndex + "'/>";
    td34.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblWorkTelephoneNumber" + intIndex + "' id='lblWorkTelephoneNumber" + intIndex + "'/>";
    td35.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPostalAddress1" + intIndex + "' id='lblPostalAddress1" + intIndex + "'/>";
    td36.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPostalAddress2" + intIndex + "' id='lblPostalAddress2" + intIndex + "'/>";
    td37.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPostalLocationTown" + intIndex + "' id='lblPostalLocationTown" + intIndex + "'/>";
    td38.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPostalLocationCountry" + intIndex + "' id='lblPostalLocationCountry" + intIndex + "'/>";
    td39.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPostCode" + intIndex + "' id='lblPostCode" + intIndex + "'/>";
    td40.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPhysicalAddress1" + intIndex + "' id='lblPhysicalAddress1" + intIndex + "'/>";
    td41.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPhysicalAddress2" + intIndex + "' id='lblPhysicalAddress2" + intIndex + "'/>";
    td42.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPlotNumber" + intIndex + "' id='lblPlotNumber" + intIndex + "'/>";
    td43.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblLocationTown" + intIndex + "' id='lblLocationTown" + intIndex + "'/>";
    td44.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblLocationCountry" + intIndex + "' id='lblLocationCountry" + intIndex + "'/>";
    td45.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblDateAtPhysicalAddress" + intIndex + "' id='lblDateAtPhysicalAddress" + intIndex + "'/>";
    td46.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPinNumber" + intIndex + "' id='lblPinNumber" + intIndex + "'/>";
    td47.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblConsumerWorkEMail" + intIndex + "' id='lblConsumerWorkEMail" + intIndex + "'/>";
    td48.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblEmployerName" + intIndex + "' id='lblEmployerName" + intIndex + "'/>";
    td49.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblEmployerIndustryType" + intIndex + "' id='lblEmployerIndustryType" + intIndex + "'/>";
    td50.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblEmploymentDate" + intIndex + "' id='lblEmploymentDate" + intIndex + "'/>";
    td51.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblEmploymenttype" + intIndex + "' id='lblEmploymenttype" + intIndex + "'/>";
    td52.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblSalaryBand" + intIndex + "' id='lblSalaryBand" + intIndex + "'/>";
    td53.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblLendersRegisteredName" + intIndex + "' id='lblLendersRegisteredName" + intIndex + "'/>";
    td54.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblLendersTradingName" + intIndex + "' id='lblLendersTradingName" + intIndex + "'/>";
    td55.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblLendersBranchName" + intIndex + "' id='lblLendersBranchName" + intIndex + "'/>";
    td56.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblLendersBranchCode" + intIndex + "' id='lblLendersBranchCode" + intIndex + "'/>";
    td57.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblAccountJoint" + intIndex + "' id='lblAccountJoint" + intIndex + "'/>";
    td58.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblAccountProductType" + intIndex + "' id='lblAccountProductType" + intIndex + "'/>";
    td59.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblRegistrationDate" + intIndex + "' id='lblRegistrationDate" + intIndex + "'/>";
    td60.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblInstalmentDueDate" + intIndex + "' id='lblInstalmentDueDate" + intIndex + "'/>";
    td61.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblOriginalAmount" + intIndex + "' id='lblOriginalAmount" + intIndex + "'/>";
    td62.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblCurrencyofFacility" + intIndex + "' id='lblCurrencyofFacility" + intIndex + "'/>";
    td63.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblAmountInKenyaShillings" + intIndex + "' id='lblAmountInKenyaShillings" + intIndex + "'/>";
    td64.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblCurrentBalance" + intIndex + "' id='lblCurrentBalance" + intIndex + "'/>";
    td65.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblOverdueBalance" + intIndex + "' id='lblOverdueBalance" + intIndex + "'/>";
    td66.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblOverDueDate" + intIndex + "' id='lblOverDueDate" + intIndex + "'/>";
    td67.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblNrofDaysInArrears" + intIndex + "' id='lblNrofDaysInArrears" + intIndex + "'/>";
    td68.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblNrOfInstalmentsInArrears" + intIndex + "' id='lblNrOfInstalmentsInArrears" + intIndex + "'/>";
    td69.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblNplIndicator" + intIndex + "' id='lblNplIndicator" + intIndex + "'/>";
    td70.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblAccountStatus" + intIndex + "' id='lblAccountStatus" + intIndex + "'/>";
    td71.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblAccountStatusDate" + intIndex + "' id='lblAccountStatusDate" + intIndex + "'/>";
    td72.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblAccountClosureReason" + intIndex + "' id='lblAccountClosureReason" + intIndex + "'/>";
    td73.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblRepaymentPeriod" + intIndex + "' id='lblRepaymentPeriod" + intIndex + "'/>";
    td74.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblDeferredPaymentDate" + intIndex + "' id='lblDeferredPaymentDate" + intIndex + "'/>";
    td75.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblDeferredPaymentAmount" + intIndex + "' id='lblDeferredPaymentAmount" + intIndex + "'/>";
    td76.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblPaymentFrequency" + intIndex + "' id='lblPaymentFrequency" + intIndex + "'/>";
    td77.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblDisbursementDate" + intIndex + "' id='lblDisbursementDate" + intIndex + "'/>";
    td78.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblInstalmentAmount" + intIndex + "' id='lblInstalmentAmount" + intIndex + "'/>";
    td79.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblDateofLatestPayment" + intIndex + "' id='lblDateofLatestPayment" + intIndex + "'/>";
    td80.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblLastPaymentAmount" + intIndex + "' id='lblLastPaymentAmount" + intIndex + "'/>";
    td81.innerHtml= "<label type=text style='text-aligh:left; color:#000;'name='lblTypeOfSecurity" + intIndex + "' id='lblTypeOfSecurity" + intIndex + "'/>";

    e1.appendChild(td1);
    e1.appendChild(td2);
    e1.appendChild(td3);
    e1.appendChild(td4);
    e1.appendChild(td5);
    e1.appendChild(td6);
    e1.appendChild(td7);
    e1.appendChild(td8);
    e1.appendChild(td9);
    e1.appendChild(td10);
    e1.appendChild(td11);
    e1.appendChild(td12);
    e1.appendChild(td13);
    e1.appendChild(td14);
    e1.appendChild(td15);
    e1.appendChild(td16);
    e1.appendChild(td17);
    e1.appendChild(td18);
    e1.appendChild(td19);
    e1.appendChild(td20);
    e1.appendChild(td21);
    e1.appendChild(td22);
    e1.appendChild(td23);
    e1.appendChild(td24);
    e1.appendChild(td25);
    e1.appendChild(td26);
    e1.appendChild(td27);
    e1.appendChild(td28);
    e1.appendChild(td29);
    e1.appendChild(td30);
    e1.appendChild(td31);
    e1.appendChild(td32);
    e1.appendChild(td33);
    e1.appendChild(td34);
    e1.appendChild(td35);
    e1.appendChild(td36);
    e1.appendChild(td37);
    e1.appendChild(td38);
    e1.appendChild(td39);
    e1.appendChild(td40);
    e1.appendChild(td41);
    e1.appendChild(td42);
    e1.appendChild(td43);
    e1.appendChild(td44);
    e1.appendChild(td45);
    e1.appendChild(td46);
    e1.appendChild(td47);
    e1.appendChild(td48);
    e1.appendChild(td49);
    e1.appendChild(td50);
    e1.appendChild(td51);
    e1.appendChild(td52);
    e1.appendChild(td53);
    e1.appendChild(td54);
    e1.appendChild(td55);
    e1.appendChild(td56);
    e1.appendChild(td57);
    e1.appendChild(td58);
    e1.appendChild(td59);
    e1.appendChild(td60);
    e1.appendChild(td61);
    e1.appendChild(td62);
    e1.appendChild(td63);
    e1.appendChild(td64);
    e1.appendChild(td65);
    e1.appendChild(td66);
    e1.appendChild(td67);
    e1.appendChild(td68);
    e1.appendChild(td69);
    e1.appendChild(td70);
    e1.appendChild(td71);
    e1.appendChild(td72);
    e1.appendChild(td73);
    e1.appendChild(td74);
    e1.appendChild(td75);
    e1.appendChild(td76);
    e1.appendChild(td77);
    e1.appendChild(td78);
    e1.appendChild(td79);
    e1.appendChild(td80);
    e1.appendChild(td81);
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td6);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td7);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td8);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td9);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td10);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td11);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td12);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td13);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td14);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td15);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td16);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td17);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td18);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td19);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td20);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td21);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td22);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td23);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td24);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td25);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td26);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td27);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td28);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td29);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td30);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td31);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td32);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td33);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td34);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td35);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td36);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td37);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td38);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td39);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td40);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td41);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td42);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td43);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td44);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td45);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td46);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td47);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td48);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td49);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td50);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td51);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td52);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td53);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td54);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td55);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td56);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td57);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td58);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td59);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td60);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td61);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td62);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td63);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td64);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td65);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td66);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td67);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td68);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td69);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td70);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td71);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td72);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td73);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td74);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td75);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td76);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td77);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td78);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td79);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td80);
			$('#gridtableId > tbody > tr#'+intIndex+'').append(td81);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}
 }
}

</script>
<form  name="frmFundTransfer1" id="frmFundTransfer1">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="ScreeLoadFirstTime" name="ScreeLoadFirstTime" value="<%=screenLoad%>"/>
	<input type="hidden" name="htxtoffset" value="<%=arrlstMain.size()%>">
	<input type="hidden" name="totalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" id="txtRecodCount" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	
	<input type="hidden" name="txtRefresh" id="txtRefresh" value=""/>
	<input type="hidden" name="txtCategoryTmp" id="txtCategoryTmp" value=""/>
	<input type="hidden" name="txtLeBookTmp" id="txtLeBookTmp" value=""/>
	
	<input type="hidden" name="txtFilterPopValue" id="txtFilterPopValue" value=""/>
	<input type="hidden" name="txtSortByPopValue" id="txtSortByPopValue" value=""/>
	<input type="hidden" name="txtFormatPopValue" id="txtFormatPopValue" value=""/>
	<input type="hidden" name="filterCount" id="txtFilterCount" value=""/>
	
	<%-- <input type="hidden" name="value1" id="txtFilterDropdown" value="<%=vObjMain.getValue1() %>"/>
	<input type="hidden" name="value2" id="txtFilterPop" value="<%=vObjMain.getValue2() %>"/> --%>

	<%-- <div id="tableTopDiv" style="width:94%;float:left;">
		<table id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="text-align:left">
		<tbody>
		<tr>
			<td nowrap  width="5%" style="padding-bottom: 10px"><img src="resources/themes/images/vision.png"></td>
			<td nowrap  width="25%" style="padding-left: 15px;"><label style="font-size: 20px; font-weight: bold; color: #18B8E9; ">Fund Transfer Dashboard 1</label></td>
			<td nowrap ><message:message code="category"/></td>
			 	<td id="tdID" style="font-size: 12px;padding-top: 5px;padding-bottom: 5px;padding-left:5px">
				<input type="text" onchange="fnClearNode();" onblur="fnEnterAlphaNumber(event, this);" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="14" style="width: 90px;" 
					value="<%=vObjMain.getCategory()%>" id="txtCategory" name="category" class=" x-form-text x-form-field">
					<img src="resources/themes/images/nav_screen_23.png" id="imgCategory" class="magimg" onclick="fnCategory()"/>
			</td>
			<td nowrap ><message:message code="leBook"/></td>
			 	<td id="tdID" style="font-size: 12px;padding-top: 5px;padding-bottom: 5px;padding-left:5px">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="14" style="width: 90px;" 
					value="<%=vObjMain.getLeBook() %>" id="txtLegalVehicle" name="leBook" class=" x-form-text x-form-field">
					<img src="resources/themes/images/nav_screen_23.png" id="imgLegalVehicle" class="magimg" onclick="fnMultiSelectLeBook()"/>
			</td>
			<td nowrap>Period From</td>
			<td>				
			 	<input readonly maxlength="16" class="x-form-text x-form-field" type="text"  autocomplete="off" id="txtscheduleStartDate" value="<%=vObjMain.getStartDate()%>" onclick="testValidate()" name="startDate" style="width:100px;">		
			  	<input  id="txtsStartDatehid" name="txtsStartDatehid" value="" type="hidden"  autocomplete="off">  
			  	<div style="width:96.8%; height:20px; display:none;" id="divSatrtdateHid" name="divSatrtdateHid"></div>  
			  	<div style="width:96.8%; height:20px; display:none;" id="divStrLessDateCompare" name="divStrLessDateCompare"></div>			
			</td>
			<td nowrap="nowrap" style="width: 2%">To</td>
			<td> 
		       	<input readonly maxlength="16" class="x-form-text x-form-field" type="text" autocomplete="off" id="txtendDate"  value="<%=ValidationUtil.isValid(vObjMain.getEndDate())?vObjMain.getEndDate():""%>" onclick="testValidateEndDate()" style="width:100px;" name="endDate" >			
			    <input id="txtsEndDatehid" name="txtsEndDatehid" type="hidden" value="" autocomplete="off">  
			    <div style="width:96.8%; height:20px; display:none;" id="divEnddateHid" name="divEnddateHid"></div>	
			</td>
			<td nowrap>Auto Refresh</td>
			<td>
				<img title="click to Resume Auto Refresh" style="width: 15px !important;height: 14px !important;display: none;" onclick="startStopRefresh('Y')" src="images/inComplete.gif" id="txtStart" class="magimg"/>
				<img title="click to Pause Auto Refresh" style="width: 15px !important;height: 14px !important;" onclick="startStopRefresh('N')" src="images/subforApproval.png" id="txtStop" class="magimg"/>
			</td>
			</tr>
			</tbody>
		</table>
</div> --%>
<div align="center" style="float: right;width: 6%;margin-top:2px;height:10px" >	
	<input type="button" class="msgButton" value="Reload" name="Reload" style="text-align: center;margin:12px; cursor: pointer;" onclick="reloadData();">
</div>
 
 <div id="tableTopDiv2" style="width:20%;float:right;">
		<table id="tableID2"  width="100%" cellpadding="0" cellspacing="1" style="text-align:left">
		<tbody>
		<tr>
			<!-- <td nowrap="nowrap" width="36%" style="font-size: 10px;padding-top: 5px;padding-bottom: 5px;padding-left:5px;color: darkred">Conditional Formatting <img src="resources/themes/images/nav_screen_23.png" id="imgLegalVehicle" class="magimg" onClick="fnFormat()"/></td> -->
			
			<td nowrap="nowrap" width="24%"  style="font-size: 10px;padding-top: 5px;padding-bottom: 5px;padding-left:5px;color: darkred">Filter <img src="images/Filter_int.png" id="imgFilter" class="filterimg" onClick="fnFilter()"/></td>
			
			<td nowrap="nowrap" width="30%"  style="font-size: 10px;padding-top: 5px;padding-bottom: 5px;padding-left:5px;color: darkred">Sort By <img src="images/Sortby.png" id="imgFormat" class="sortByimg" onClick="fnSortField()"/></td>
			
			<td nowrap="nowrap" style="font-size: 10px;padding-top: 5px;padding-bottom: 5px;padding-left:5px;color: darkred">Show Records 
			<input class="x-form-text x-form-field" type="text" onkeypress="blockNonNumbers(this, event, false, false);changeRecordCount();" onkeyup="blockNonNumbers(this, event, false, false);" 
		    maxlength="3" id="txtShowRecord" value="<%=vObjMain.getMaxRecords()%>" onClick="changeRecord();" style="width:22px; text-align: right;"  >
			</tr>
			</tbody>
		</table>
</div>
 		<table class="display" id="gridtableID">
            <thead>
                <tr>
					<th style="width: 15%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="registeredName" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="tradingName" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="registrationDate" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="registrationNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="previousRegistrationNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="nationality" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="clientNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="accountNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="companyType" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="industryCode" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="annualTurnoverBand" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="pINNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="vATNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="numberofShareholders" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="tradingStatus" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="tradeStatusDate" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="mainTelephoneNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="otherTelephoneNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="postalAddress1" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="postalAddress2" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="town" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="country" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="postCode" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="physicalAddress1" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="physicalAddress2" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="plotNumber" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="physicalLocationTown" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="physicalLocationCountry" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="lendersRegisteredName" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="lendersTradingName" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="lendersBranchName" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="lendersBranchCode" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="accountJoint" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="accountHolderType" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="accountProductType" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="dateAccountOpened" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="instalmentDueDate" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="nPLIndicator" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="originalAmount" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="currencyOfFacility" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="amountInKenyaShillings" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="currentBalance" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="overdueBalance" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="overDueDate" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="nrofDaysInArrears" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="nrOfInstalmentsInArrears" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="accountStatus" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="accountStatusDate" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="accountClosureReason" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="repaymentPeriod" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="deferedPaymentDate" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="deferedPaymentAmount" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="paymentFrequency" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="disbursementDate" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="instalmentAmount" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="dateofLatestPayment" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="lastPaymentAmount" /></th>
					<th style="widht: 10%" class="ui-state-default fundDashboardHeader" nowrap><message:message code="typeOfSecurity" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (arrlstMain.size() > 0 ){%>
	document.frmFundTransfer1.htxtoffset.value = <%=arrlstMain.size()%>
	<%int intidx = 0;
	for(NplIndividualCustomerVb fundTransferDashboard1Vb : arrlstMain){
		if(intidx >0){ %> 
			 
		<%}%>
		<%if(fundTransferDashboard1Vb.getRecordIndicator() == 1){
			if(!"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}%>
		document.getElementById("lblCountry" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getCountry()%>";
		document.getElementById("lblLeBook" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getLeBook()%>";
		document.getElementById("lblBusinessDate" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getBusinessDate()%>";
		document.getElementById("lblGroupTemplateID" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getGroupTemplateID()%>";
		document.getElementById("lblSequenceNo" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getSequenceNo()%>";
		document.getElementById("lblFromEmailID" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getFromEmailID()%>";
		document.getElementById("lblToEmailID" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getToEmailID()%>";
		document.getElementById("lblCcEmailID" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getCcEmailID()%>";
		document.getElementById("lblSourceEmailSubject" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getSourceEmailSubject()%>";
		document.getElementById("lblSourceEmailBody" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getSourceEmailBody()%>";
		document.getElementById("lblTargetEMailSubject" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getTargetEMailSubject()%>";
		document.getElementById("lblTargetEmailBody" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getTargetEmailBody()%>";
		document.getElementById("lblCurrentBalanceCurrency" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getCurrentBalanceCurrency()%>";
		document.getElementById("lblOverdueBalanceCurrency" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getOverdueBalanceCurrency()%>";
		document.getElementById("lblSurname" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getSurname()%>";
		document.getElementById("lblForename1" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getForename1()%>";
		document.getElementById("lblForename2" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getForename2()%>";
		document.getElementById("lblForename3" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getForename3()%>";
		document.getElementById("lblSalutation" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getSalutation()%>";
		document.getElementById("lblDateOfBirth" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getDateOfBirth()%>";
		document.getElementById("lblClientNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getClientNumber()%>";
		document.getElementById("lblAccountNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getAccountNumber()%>";
		document.getElementById("lblGender" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getGender()%>";
		document.getElementById("lblNationality" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getNationality()%>";
		document.getElementById("lblMaritalStatus" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getMaritalStatus()%>";
		document.getElementById("lblPrimaryIdentificationDocumentType" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPrimaryIdentificationDocumentType()%>";
		document.getElementById("lblPrimaryIdentificationDocNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPrimaryIdentificationDocNumber()%>";
		document.getElementById("lblSecondaryIdentificationDocumentType" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getSecondaryIdentificationDocumentType()%>";
		document.getElementById("lblSecondaryIdentificationDocNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getSecondaryIdentificationDocNumber()%>";
		document.getElementById("lblOtherIdentificationDocumentType" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getOtherIdentificationDocumentType()%>";
		document.getElementById("lblOtherIdentificationDocNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getOtherIdentificationDocNumber()%>";
		document.getElementById("lblMobileTelephoneNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getMobileTelephoneNumber()%>";
		document.getElementById("lblHomeTelephoneNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getHomeTelephoneNumber()%>";
		document.getElementById("lblWorkTelephoneNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getWorkTelephoneNumber()%>";
		document.getElementById("lblPostalAddress1" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPostalAddress1()%>";
		document.getElementById("lblPostalAddress2" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPostalAddress2()%>";
		document.getElementById("lblPostalLocationTown" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPostalLocationTown()%>";
		document.getElementById("lblPostalLocationCountry" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPostalLocationCountry()%>";
		document.getElementById("lblPostCode" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPostCode()%>";
		document.getElementById("lblPhysicalAddress1" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPhysicalAddress1()%>";
		document.getElementById("lblPhysicalAddress2" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPhysicalAddress2()%>";
		document.getElementById("lblPlotNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPlotNumber()%>";
		document.getElementById("lblLocationTown" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getLocationTown()%>";
		document.getElementById("lblLocationCountry" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getLocationCountry()%>";
		document.getElementById("lblDateAtPhysicalAddress" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getDateAtPhysicalAddress()%>";
		document.getElementById("lblPinNumber" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPinNumber()%>";
		document.getElementById("lblConsumerWorkEMail" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getConsumerWorkEMail()%>";
		document.getElementById("lblEmployerName" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getEmployerName()%>";
		document.getElementById("lblEmployerIndustryType" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getEmployerIndustryType()%>";
		document.getElementById("lblEmploymentDate" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getEmploymentDate()%>";
		document.getElementById("lblEmploymenttype" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getEmploymenttype()%>";
		document.getElementById("lblSalaryBand" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getSalaryBand()%>";
		document.getElementById("lblLendersRegisteredName" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getLendersRegisteredName()%>";
		document.getElementById("lblLendersTradingName" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getLendersTradingName()%>";
		document.getElementById("lblLendersBranchName" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getLendersBranchName()%>";
		document.getElementById("lblLendersBranchCode" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getLendersBranchCode()%>";
		document.getElementById("lblAccountJoint" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getAccountJoint()%>";
		document.getElementById("lblAccountProductType" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getAccountProductType()%>";
		document.getElementById("lblRegistrationDate" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getRegistrationDate()%>";
		document.getElementById("lblInstalmentDueDate" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getInstalmentDueDate()%>";
		document.getElementById("lblOriginalAmount" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getOriginalAmount()%>";
		document.getElementById("lblCurrencyofFacility" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getCurrencyofFacility()%>";
		document.getElementById("lblAmountInKenyaShillings" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getAmountInKenyaShillings()%>";
		document.getElementById("lblCurrentBalance" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getCurrentBalance()%>";
		document.getElementById("lblOverdueBalance" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getOverdueBalance()%>";
		document.getElementById("lblOverDueDate" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getOverDueDate()%>";
		document.getElementById("lblNrofDaysInArrears" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getNrofDaysInArrears()%>";
		document.getElementById("lblNrOfInstalmentsInArrears" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getNrOfInstalmentsInArrears()%>";
		document.getElementById("lblNplIndicator" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getNplIndicator()%>";
		document.getElementById("lblAccountStatus" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getAccountStatus()%>";
		document.getElementById("lblAccountStatusDate" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getAccountStatusDate()%>";
		document.getElementById("lblAccountClosureReason" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getAccountClosureReason()%>";
		document.getElementById("lblRepaymentPeriod" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getRepaymentPeriod()%>";
		document.getElementById("lblDeferredPaymentDate" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getDeferredPaymentDate()%>";
		document.getElementById("lblDeferredPaymentAmount" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getDeferredPaymentAmount()%>";
		document.getElementById("lblPaymentFrequency" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getPaymentFrequency()%>";
		document.getElementById("lblDisbursementDate" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getDisbursementDate()%>";
		document.getElementById("lblInstalmentAmount" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getInstalmentAmount()%>";
		document.getElementById("lblDateofLatestPayment" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getDateofLatestPayment()%>";
		document.getElementById("lblLastPaymentAmount" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getLastPaymentAmount()%>";
		document.getElementById("lblTypeOfSecurity" + <%=intidx%>).innerHTML = "<%=fundTransferDashboard1Vb.getTypeOfSecurity()%>";
	<%intidx++;
	}
	if(intRecCount < 20){
		System.out.println("intRecCount :"+intRecCount);
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
</script>		
		
		
	 <div id="lightcontentFilter" class=""
		style="display: none; top: 5%; border: 3px solid #005a89; border-top: none; z-index: 25">
		<div class="wowwindow-controlbar">
			<div onclick="lightDailog1PopClose();"
				style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
				class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div class="wowwindow-title">Filter</div>
		</div>
		<table border="0" width="100%" cellspacing=0 id="tableID">
		   <tr>
			   <td nowrap ><message:message code="leBook"/></td>
				<td><select  name="value1" id="txtFilterDropdown" style="width: 220px;" class='chosen-select' data-value="le_book">
					    <option value="-1"><message:message code="select" /></option>
						<option value="-1"></option>
						<option value="=">=</option>
						<option value=">">&gt;</option>
						<option value="<=">&lt;=</option>
						<option value="<">&lt;</option>
						<option value=">=">&gt;=</option>
						<option value="!=">!=</option>
						<option value="like">like</option>
						<option value="not like">not like</option>
						<option value="in">in</option>
						<option value="not in">not in</option>
						<!-- <option value="between">between</option> -->
						<option value="is not null">is not null</option>
						<option value="is null">is null</option>
						<!-- <option value="SUM">SUM</option>
						<option value="AVG">AVG</option>
						<option value="MIN">MIN</option>
						<option value="MAX">MAX</option>
						<option value="COUNT">COUNT</option> -->
				    </select>
		        </td>
			    <td><input type="text" style="width: 90%;" autocomplete="off" size="25" maxlength="80" value="" id="txtFilterPop" name="value2" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
			   <td nowrap ><message:message code="dateTime"/></td>
				<td><select  name="txtFilterDropdown1" id="txtFilterDropdown1" style="width: 220px;" class='chosen-select' data-value="datetime">
					    <option value="-1"><message:message code="select" /></option>
						<option value="-1"></option>
						<option value="=">=</option>
						<option value=">">&gt;</option>
						<option value="<=">&lt;=</option>
						<option value="<">&lt;</option>
						<option value=">=">&gt;=</option>
						<option value="!=">!=</option>
						<option value="like">like</option>
						<option value="not like">not like</option>
						<option value="in">in</option>
						<option value="not in">not in</option>
						<!-- <option value="between">between</option> -->
						<option value="is not null">is not null</option>
						<option value="is null">is null</option>
						<!-- <option value="SUM">SUM</option>
						<option value="AVG">AVG</option>
						<option value="MIN">MIN</option>
						<option value="MAX">MAX</option>
						<option value="COUNT">COUNT</option> -->
				    </select>
		        </td>
			    <td id="tdID"><input type="text" style="width: 90%;" autocomplete="off" size="25" maxlength="80" value="" id="txtFilterPop1" name="txtFilterPop1" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
				<td nowrap ><message:message code="fromName"/></td>
				<td><select  name="txtFilterDropdown2" id="txtFilterDropdown2" style="width: 220px;" class='chosen-select' data-value="from_names">
					    <option value="-1"><message:message code="select" /></option>
						<option value="-1"></option>
						<option value="=">=</option>
						<option value=">">&gt;</option>
						<option value="<=">&lt;=</option>
						<option value="<">&lt;</option>
						<option value=">=">&gt;=</option>
						<option value="!=">!=</option>
						<option value="like">like</option>
						<option value="not like">not like</option>
						<option value="in">in</option>
						<option value="not in">not in</option>
						<!-- <option value="between">between</option> -->
						<option value="is not null">is not null</option>
						<option value="is null">is null</option>
						<!-- <option value="SUM">SUM</option>
						<option value="AVG">AVG</option>
						<option value="MIN">MIN</option>
						<option value="MAX">MAX</option>
						<option value="COUNT">COUNT</option> -->
				    </select>
		        </td>
				<td id="tdID"><input type="text" style="width: 90%;" autocomplete="off" size="25" maxlength="80" value="" id="txtFilterPop2" name="txtFilterPop2" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
			    <td nowrap ><message:message code="toName"/></td>
			    <td><select  name="txtFilterDropdown3" id="txtFilterDropdown3" style="width: 220px;" class='chosen-select' data-value="to_names">
					    <option value="-1"><message:message code="select" /></option>
						<option value="-1"></option>
						<option value="=">=</option>
						<option value=">">&gt;</option>
						<option value="<=">&lt;=</option>
						<option value="<">&lt;</option>
						<option value=">=">&gt;=</option>
						<option value="!=">!=</option>
						<option value="like">like</option>
						<option value="not like">not like</option>
						<option value="in">in</option>
						<option value="not in">not in</option>
						<!-- <option value="between">between</option> -->
						<option value="is not null">is not null</option>
						<option value="is null">is null</option>
						<!-- <option value="SUM">SUM</option>
						<option value="AVG">AVG</option>
						<option value="MIN">MIN</option>
						<option value="MAX">MAX</option>
						<option value="COUNT">COUNT</option> -->
				    </select>
		        </td>
				<td id="tdID"><input type="text" style="width: 90%;" autocomplete="off" size="25" maxlength="80" value="" id="txtFilterPop3" name="txtFilterPop3" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
			    <td nowrap ><message:message code="transactionType"/></td>
			    <td><select  name="txtFilterDropdown4" id="txtFilterDropdown4" style="width: 220px;" class='chosen-select' data-value="TRANSACTION_TYPE">
					<option value="-1"><message:message code="select" /></option>
					<option value="-1"></option>
					<option value="=">=</option>
					<option value=">">&gt;</option>
					<option value="<=">&lt;=</option>
					<option value="<">&lt;</option>
					<option value=">=">&gt;=</option>
					<option value="!=">!=</option>
					<option value="like">like</option>
					<option value="not like">not like</option>
					<option value="in">in</option>
					<option value="not in">not in</option>
					<!-- <option value="between">between</option> -->
					<option value="is not null">is not null</option>
					<option value="is null">is null</option>
					<!-- <option value="SUM">SUM</option>
					<option value="AVG">AVG</option>
					<option value="MIN">MIN</option>
					<option value="MAX">MAX</option>
					<option value="COUNT">COUNT</option> -->
				    </select>
		        </td>
				<td id="tdID"><input type="text" style="width: 90%;" autocomplete="off" size="25" maxlength="80" value="" id="txtFilterPop4" name="txtFilterPop4" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
			    <td nowrap ><message:message code="currency"/></td>
			    <td><select  name="txtFilterDropdown5" id="txtFilterDropdown5" style="width: 220px;" class='chosen-select' data-value="currency">
					    <option value="-1"><message:message code="select" /></option>
						<option value="-1"></option>
						<option value="=">=</option>
						<option value=">">&gt;</option>
						<option value="<=">&lt;=</option>
						<option value="<">&lt;</option>
						<option value=">=">&gt;=</option>
						<option value="!=">!=</option>
						<option value="like">like</option>
						<option value="not like">not like</option>
						<option value="in">in</option>
						<option value="not in">not in</option>
						<!-- <option value="between">between</option> -->
						<option value="is not null">is not null</option>
						<option value="is null">is null</option>
						<!-- <option value="SUM">SUM</option>
						<option value="AVG">AVG</option>
						<option value="MIN">MIN</option>
						<option value="MAX">MAX</option>
						<option value="COUNT">COUNT</option> -->
				    </select>
		        </td>
				<td id="tdID"><input type="text" style="width: 90%;" autocomplete="off" size="25" maxlength="80" value="" id="txtFilterPop5" name="txtFilterPop5" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
			    <td nowrap ><message:message code="amountLcy"/></td>
			    <td><select  name="txtFilterDropdown6" id="txtFilterDropdown6" style="width: 220px;" class='chosen-select' data-value="amount">
					    <option value="-1"><message:message code="select" /></option>
						<option value="-1"></option>
						<option value="=">=</option>
						<option value=">">&gt;</option>
						<option value="<=">&lt;=</option>
						<option value="<">&lt;</option>
						<option value=">=">&gt;=</option>
						<option value="!=">!=</option>
						<option value="like">like</option>
						<option value="not like">not like</option>
						<option value="in">in</option>
						<option value="not in">not in</option>
						<!-- <option value="between">between</option> -->
						<option value="is not null">is not null</option>
						<option value="is null">is null</option>
						<!-- <option value="SUM">SUM</option>
						<option value="AVG">AVG</option>
						<option value="MIN">MIN</option>
						<option value="MAX">MAX</option>
						<option value="COUNT">COUNT</option> -->
				    </select>
		        </td>
				<td id="tdID"><input type="text" style="width: 90%;" autocomplete="off" size="25" maxlength="80" value="" id="txtFilterPop6" name="txtFilterPop6" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
			    <td nowrap >Transaction Status</td>
			    <td><select  name="txtFilterDropdown7" id="txtFilterDropdown7" style="width: 220px;" class='chosen-select' data-value="transaction_status">
				    <option value="-1"><message:message code="select" /></option>
					    <option value="-1"><message:message code="select" /></option>
						<option value="-1"></option>
						<option value="=">=</option>
						<option value=">">&gt;</option>
						<option value="<=">&lt;=</option>
						<option value="<">&lt;</option>
						<option value=">=">&gt;=</option>
						<option value="!=">!=</option>
						<option value="like">like</option>
						<option value="not like">not like</option>
						<option value="in">in</option>
						<option value="not in">not in</option>
						<!-- <option value="between">between</option> -->
						<option value="is not null">is not null</option>
						<option value="is null">is null</option>
						<!-- <option value="SUM">SUM</option>
						<option value="AVG">AVG</option>
						<option value="MIN">MIN</option>
						<option value="MAX">MAX</option>
						<option value="COUNT">COUNT</option> -->
				    </select>
		        </td>
				<td id="tdID"><input type="text" style="width: 90%;" autocomplete="off" size="25" maxlength="80" value="" id="txtFilterPop7" name="txtFilterPop7" class=" x-form-text x-form-field"></td>
			</tr>
		</table>
		<div id="btnSaveCloseFilter"
			style="background-color: #D4EEF9 !important; margin-top: 18px;">
			<table border="0" width="200" align="center"
				style="background-color: #D4EEF9 !important">
				<tr>
					<td id="tdApproverecFilter" width="70">
						<div align="center" id="imgSave1">
							<a href="#" style="width: 30px" class="button save savePopUp For Filter"
							onclick="fnSavePopUpFilter()" id="buttonSaveFilter"
							title="Apply">Apply</a>
						</div>
					</td>
					<td id="tdApproverecFilter" width="70">
						<div align="center" id="imgSave1">
							<a href="#" style="width: 30px" class="button reject closePopUp"
							onclick="fnClosePopUp()" id="buttonSaveClose"
							title="<message:message code="close"/>"><message:message
							code="close" /></a>
						</div>
					</td>
				</tr>
			</table>
		</div>
	</div>
<div id="lightcontentSelfSort" class=""
		style="display: none; top: 5%; border: 3px solid #005a89; border-top: none; z-index: 25">
		<div class="wowwindow-controlbar">
			<div onclick="lightDailog1PopClose();"
				style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
				class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div class="wowwindow-title">Sort By</div>
		</div>
		<table border="0" width="100%" cellspacing=0 id="tableID">
			<tr>
				<td nowrap ><message:message code="leBook"/></td>
				<td><select  name="txtSortDropdown" id="txtSortDropdown" style="width: 220px;" class='chosen-select' data-value="le_book">
				        <option value="-1"><message:message code="select" /></option>
					    <option value="ASC">Ascending</option>
						<option value="DESC">Descending</option>
				    </select>
		        </td>
			</tr>
			<tr>
				<td nowrap ><message:message code="dateTime"/></td>
				<td id="tdID"><select  name="txtSortDropdown1" id="txtSortDropdown1" style="width: 220px;" class='chosen-select' data-value="datetime">
					        <option value="-1"><message:message code="select" /></option>
						    <option value="ASC">Ascending</option>
							<option value="DESC">Descending</option>
				    </select>
		        </td>
			</tr>
			<tr>
				<td nowrap ><message:message code="fromName"/></td>
				<td id="tdID"><select  name="txtSortDropdown2" id="txtSortDropdown2" style="width: 220px;" class='chosen-select' data-value="from_names">
				    <option value="-1"><message:message code="select" /></option>
				   	        <option value="-1"><message:message code="select" /></option>
						    <option value="ASC">Ascending</option>
							<option value="DESC">Descending</option>
				    </select>
		        </td>
			</tr>
			<tr>
			    <td nowrap ><message:message code="toName"/></td>
			    <td id="tdID"><select  name="txtSortDropdown3" id="txtSortDropdown3" style="width: 220px;" class='chosen-select' data-value="to_names">
				    <option value="-1"><message:message code="select" /></option>
				    	    <option value="-1"><message:message code="select" /></option>
						    <option value="ASC">Ascending</option>
							<option value="DESC">Descending</option>
				    </select>
		        </td>
			</tr>
			<tr>
			    <td nowrap ><message:message code="transactionType"/></td>
			    <td id="tdID"><select  name="txtSortDropdown4" id="txtSortDropdown4" style="width: 220px;" class='chosen-select' data-value="TRANSACTION_TYPE">
				    <option value="-1"><message:message code="select" /></option>
				       	    <option value="-1"><message:message code="select" /></option>
						    <option value="ASC">Ascending</option>
							<option value="DESC">Descending</option>
				    </select>
		        </td>
			</tr>
			<tr>
			   <td nowrap ><message:message code="currency"/></td>
			    <td id="tdID"><select  name="txtSortDropdown5" id="txtSortDropdown5" style="width: 220px;" class='chosen-select' data-value="currency">
				    <option value="-1"><message:message code="select" /></option>
					    	<option value="-1"><message:message code="select" /></option>
						    <option value="ASC">Ascending</option>
							<option value="DESC">Descending</option>
				    </select>
		        </td>
			</tr>
			<tr>
			    <td nowrap ><message:message code="amountLcy"/></td>
			    <td id="tdID"><select  name="txtSortDropdown6" id="txtSortDropdown6" style="width: 220px;" class='chosen-select' data-value="amount">
				    <option value="-1"><message:message code="select" /></option>
					    	<option value="-1"><message:message code="select" /></option>
						    <option value="ASC">Ascending</option>
							<option value="DESC">Descending</option>
				    </select>
		        </td>
			</tr>
			<tr>
			    <td nowrap >Transaction Status</td>
			    <td id="tdID"><select  name="txtSortDropdown7" id="txtSortDropdown7" style="width: 220px;" class='chosen-select' data-value="transaction_status">
				    <option value="-1"><message:message code="select" /></option>
					    	<option value="-1"><message:message code="select" /></option>
						    <option value="ASC">Ascending</option>
							<option value="DESC">Descending</option>
				    </select>
		        </td>
			</tr>
		</table>
		<div id="btnSaveCloseSortBy"
			style="background-color: #D4EEF9 !important; margin-top: 18px;">
			<table border="0" width="200" align="center"
				style="background-color: #D4EEF9 !important">
				<tr>
					<td id="tdApproverecsortBy" width="70">
						<div align="center" id="imgSave1">
							<a href="#" style="width: 30px" class="button save savePopUp For Sort By"
								onclick="fnSavePopUpSortBy()" id="buttonSaveSortBy"
								title="Apply">Apply</a>
						</div>
					</td>
					<td id="tdApproverec" width="70">
						<div align="center" id="imgSave1">
							<a href="#" style="width: 30px" class="button reject closePopUp"
								onclick="fnClosePopUp()" id="buttonSaveClose"
								title="<message:message code="close"/>"><message:message
								code="close" /></a>
						</div>
					</td>
				</tr>
			</table>
		</div>
	</div>	
<div width="100%" id="divMakerVerifier">
<%if (intRecCount >= 1  ){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
</form>

<div id="lightcontent" class="white_overlaycontent" style="z-index:999 !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;margin-right:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title">&nbsp;</span>
	</div>
	<div class="slidingDiv" style="display: block;height:500px;"></div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>


<script type="text/javascript">


hideProgressBar();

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
function lightclosereview(){
	document.getElementById('lightcontentselect').style.display='none';
	document.getElementById('fadecontentselect').style.display='none';
	sessionStorage.setItem("popup",'');
	$('body > #commonOverlay').remove();
}  
function fnExcelReportGrid() {
	var queryString='ScreenLoadFirstTime='+loadFirstTime;
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "excelExportRetailGrid.html",
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    cache: false,
	    beforeSend: function (){
	     showProgressBar();
	      },
	    complete: function (){
	     hideProgressBar();
	    },
	data:queryString,
    success: function (data, textStatus ){
        var fileName = "Branchwise Performance.xlsx";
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
function lightclosereviewpopup(){
	document.getElementById('lightcontentreviewpopup').style.display='none';
	document.getElementById('fadecontentreviewpopup').style.display='none';
	$('body > #commonOverlay').remove();
}
function doRefreshPage(){
	if($('#txtRefresh').val() == 'Y'){
		$('body > #commonOverlay').remove();
		reloadData();
		//fnSubmitForm("FundTransferDashboard1.htm","frmFundTransfer1");
	}
}
setTimeout("doRefreshPage()",parseInt(10000));
</script>
<div id="lightcontentselect" class="white_overlaycontentselect" style="position: absolute;z-index:25">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title">Stakeholders</span>
	</div>
	<div class="slidingDivselect" style="display: block;background-color:#FFF;width:560px;border:2px solid #34549A">
	</div>
</div>
<div id="fadecontentselect" class="black_overlaycontentselect"></div>
<div id="lightcontentreviewpopup" class="white_overlaycontentreviewpopup" style="z-index: 25">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereviewpopup();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"></span>
		</div>
		<div class="slidingDivreviewpopup" style="display: block;background-color:#FFF;">
		</div>
	</div>
	<div id="fadecontentreviewpopup" class="black_overlaycontentreviewpopup"></div>
<style type="text/css">
.GaugeChart{
    width: 99%;
    height: 99%;
    text-align: center;
    vertical-align: middle;
    margin: 0 auto;
}
.gridtdID{
	padding-left:4px;
	font-size: 10px !important;
	cursor:pointer;
	text-align: right;
}
.gridtdIDCaption{
	padding-left:4px;
	font-size: 10px !important;
	cursor:pointer;
	text-align: left;
}
.gridAtdID{
	padding-right:4px;
	text-align: right;
}
.white_overlaycontentselect{
    background-color: #FFFFFF;
    border-top:none;
    display: none;
    left: 25%;
    position: absolute;
    top: 5%;
}
.black_overlaycontentselect {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
#chartTop1Heading{
	font-weight: bold;
	font-size: 12px;
	padding-top: 3px;
	padding-bottom: 3px;
	text-align:left;
	color: darkorange !important;
}
#tableTopDiv{
	width: 100%;
    padding: 0px;
    margin: 0px;
    min-height: 35px;
    height: auto;
}
#tableTopDiv2{
	width: 100%;
    padding: 0px;
    margin: 0px;
    min-height: 35px;
    height: auto;
}
#chartTopContainer{
	width:100%;
	padding:0px;
	margin:0px; 
	float:left;
}
#divPDF{
	/* width:20px; */
	padding:0px;
	margin: 14px 10px 0px 0px;
	float:right;
}
#HtmlContainerID #center{ 
  min-height:400px;
  height:auto; 
  margin:0px auto;
}
#HtmlContainerID #tableTopDiv{ 
  min-height:50px;
}
#HtmlContainerID #SVGimgID{ 
    margin: 0px auto;
} 
#frmFundTransfer1{
	height:auto;
	padding:0px;
	margin:0px;
	float:left;
}   
#center{
	position:relative;
	float:left;
	background:#fff;
	width:100%;
	height:auto;
}  
#HtmlContainerID{
    left: 0px;
    top: 0px;
    position: absolute;
    z-index: 9993;
    width: 99% !important;
    margin: 0px; 
    height: 93%;
	background:#fff;
	padding:5px;
	border:2px solid #fff !important;
} 

.display thead tr th{
	background:-o-linear-gradient(bottom, #639EBD 5%, #bf5f00 100%);	
	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #639EBD), color-stop(1, #004E78) );
	background:-moz-linear-gradient( center top, #639EBD 5%, #004E78 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr="#639EBD", endColorstr="#004E78");	
	background: -o-linear-gradient(top,#639EBD,004E78);
	background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	background-color:#004E78;
	border-bottom:1px solid #3D5C71;
	border-right:1px solid #3D5C71;
	border-top:1px solid #3D5C71;
	text-align:center; 
	font-family:Arial;
	font-weight:bold;
	color:#ffffff;
	padding:3px 5px;
}
.display tbody tr:nth-child(odd) th{
	background:-o-linear-gradient(bottom, #D8E4F4 5%, #D8E4F4 100%);	
	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #D8E4F4), color-stop(1, #D8E4F4) );
	background:-moz-linear-gradient( center top, #D8E4F4 5%, #D8E4F4 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr="#D8E4F4", endColorstr="#D8E4F4");	
	background: -o-linear-gradient(top,#D8E4F4,D8E4F4);
	background:linear-gradient(#D8E4F4, #D8E4F4) repeat scroll 0% 0% transparent;
	background-color:#D8E4F4;
	border-bottom:1px solid #3D5C71;
	border-right:1px solid #3D5C71; 
	font-family:Arial; 
	color:#000;
	padding:3px 5px;
	white-space:nowrap;
}
.display tbody tr:nth-child(even) th{
	background:-o-linear-gradient(bottom, #ffffff 5%, #ffffff 100%);	
	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #ffffff), color-stop(1, #ffffff) );
	background:-moz-linear-gradient( center top, #ffffff 5%, #ffffff 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr="#ffffff", endColorstr="#ffffff");	
	background: -o-linear-gradient(top,#ffffff,ffffff);
	background:linear-gradient(#ffffff, #ffffff) repeat scroll 0% 0% transparent;
	background-color:#ffffff;
	border-bottom:1px solid #3D5C71;
	border-right:1px solid #3D5C71;  
	font-family:Arial; 
	color:#000;
	padding:3px 5px; 
	white-space:nowrap;
}
#tableID{
 padding-top:10px;
}
.dataTables_scrollHeadInner{
	padding-left:0px !important;
}
#HtmlContainerID .display thead{
  	background:-o-linear-gradient(bottom, #639EBD 5%, #bf5f00 100%);	
	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #bd6394), color-stop(1, #9a9011));
	background:-moz-linear-gradient( center top, #639EBD 5%, #004E78 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr="#639EBD", endColorstr="#004E78");	
	background: -o-linear-gradient(top,#639EBD,004E78);
	background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	background-color:#004E78;
	border-bottom:1px solid #3D5C71;
	border-right:1px solid #3D5C71;
	border-top:1px solid #3D5C71;
}  
#HtmlContainerID form{ 
	background:#ffffff; 
	border:none !important;
}  
#HtmlContainerID table{ 
	background:#ffffff; 
	border-bottom:none !important;
}  
@media screen and (-webkit-min-device-pixel-ratio:0) { 
	#HtmlContainerID .display th{ 
	  	background:none !important;
	}
}
#chartContainer{
	/* height: 250px; */
}
#chartContainer1{
	width: 100%;
	float: left;
	position: relative;
	/* border:1px solid #18B8E9 !important; */
	height: 99%;
	margin-top:2px;
}
#chartContainer2{
	width: 100%;
	float: left;
	position: relative;
	/* border:1px solid #18B8E9 !important; */
	height: 99%;
	margin-top:2px;
}
#columns{
	height:10px;
	padding-left: 10px;
}
#filters{
	color: blue;
	font-size: 12px;
}
#chartTop1{
	height: 98% !important;
	padding-top:1px;
}
#tableDiv1{
	float: left;
	width: 100%;
	border-bottom:1px solid #18B8E9 !important;
	margin-bottom: 1px;
	margin-top: 10px;
	display: none;
}
#title2{
	display: none;
	color:blue;
	font-size:14px;
	font-weight:bold;
}
/* #lightcontentFormat {
	z-index: 25 !important;
	background-color: #FFFFFF;
	border-top: none;
	display: none;
	left: 0;
	position: absolute;
	right: 0;
	top: 0;
	width: 40%;
	margin: auto;
} */
#lightcontentFilter {
	z-index: 25 !important;
	background-color: #FFFFFF;
	border-top: none;
	display: none;
	left: 0;
	position: absolute;
	right: 0;
	top: 0;
	width: 40%;
	margin: auto;
}
#lightcontentSelfSort {
	z-index: 25 !important;
	background-color: #FFFFFF;
	border-top: none;
	display: none;
	left: 0;
	position: absolute;
	right: 0;
	top: 0;
	width: 30%;
	margin: auto;
}
.filterimg{
	cursor: pointer;
	vertical-align:middle;
	width:15px !important;
	height:15px !important;
}
.sortByimg{
	cursor: pointer;
	vertical-align:middle;
	width:15px !important;
	height:15px !important;
}
</style> 
